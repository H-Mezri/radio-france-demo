package com.mezri.radiofrance.core.player

import com.mezri.radiofrance.core.player.kvo.KVOObserverProtocol
import kotlinx.cinterop.COpaquePointer
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import platform.AVFAudio.AVAudioSession
import platform.AVFAudio.AVAudioSessionCategoryPlayback
import platform.AVFAudio.setActive
import platform.AVFoundation.AVPlayer
import platform.AVFoundation.AVPlayerItemStatusFailed
import platform.AVFoundation.AVPlayerTimeControlStatusPlaying
import platform.AVFoundation.AVPlayerTimeControlStatusWaitingToPlayAtSpecifiedRate
import platform.AVFoundation.currentItem
import platform.AVFoundation.pause
import platform.AVFoundation.play
import platform.AVFoundation.timeControlStatus
import platform.Foundation.NSKeyValueObservingOptionNew
import platform.Foundation.NSURL
import platform.Foundation.addObserver
import platform.Foundation.removeObserver
import platform.MediaPlayer.MPMediaItemPropertyTitle
import platform.MediaPlayer.MPNowPlayingInfoCenter
import platform.MediaPlayer.MPNowPlayingInfoPropertyIsLiveStream
import platform.MediaPlayer.MPNowPlayingInfoPropertyPlaybackRate
import platform.MediaPlayer.MPRemoteCommandCenter
import platform.MediaPlayer.MPRemoteCommandHandlerStatusSuccess
import platform.darwin.NSObject

private val OBSERVED_KEY_PATHS = listOf("timeControlStatus", "currentItem.status")

@OptIn(ExperimentalForeignApi::class)
internal class AvPlayerController : PlayerController {

    private val _state = MutableStateFlow<PlayerState>(PlayerState.Idle)
    override val state: StateFlow<PlayerState> = _state.asStateFlow()

    private var player: AVPlayer? = null
    private var currentMedia: PlayableMedia? = null
    private val observer = PlayerObserver(onChange = ::updateState)

    init {
        configureRemoteCommands()
    }

    override fun play(media: PlayableMedia) {
        val url = NSURL.URLWithString(media.streamUrl) ?: run {
            _state.value = PlayerState.Error(media)
            return
        }
        releasePlayer()
        configureAudioSession()
        currentMedia = media
        player = AVPlayer(uRL = url).also { newPlayer ->
            OBSERVED_KEY_PATHS.forEach { keyPath ->
                newPlayer.addObserver(
                    observer,
                    forKeyPath = keyPath,
                    options = NSKeyValueObservingOptionNew,
                    context = null
                )
            }
            newPlayer.play()
        }
        updateState()
    }

    override fun pause() {
        player?.pause()
    }

    override fun resume() {
        player?.play()
    }

    override fun stop() {
        releasePlayer()
        currentMedia = null
        updateState()
    }

    private fun releasePlayer() {
        player?.let { oldPlayer ->
            oldPlayer.pause()
            OBSERVED_KEY_PATHS.forEach { keyPath ->
                oldPlayer.removeObserver(
                    observer,
                    forKeyPath = keyPath
                )
            }
        }
        player = null
    }

    private fun configureAudioSession() {
        val session = AVAudioSession.sharedInstance()
        session.setCategory(AVAudioSessionCategoryPlayback, error = null)
        session.setActive(true, error = null)
    }

    private fun updateState() {
        val player = player
        val media = currentMedia
        _state.value = when {
            player == null || media == null -> PlayerState.Idle
            player.currentItem?.status == AVPlayerItemStatusFailed -> PlayerState.Error(media)
            player.timeControlStatus == AVPlayerTimeControlStatusPlaying -> PlayerState.Playing(
                media
            )

            player.timeControlStatus == AVPlayerTimeControlStatusWaitingToPlayAtSpecifiedRate -> PlayerState.Buffering(
                media
            )

            else -> PlayerState.Paused(media)
        }
        updateNowPlayingInfo(_state.value)
    }

    private fun configureRemoteCommands() {
        val commandCenter = MPRemoteCommandCenter.sharedCommandCenter()
        commandCenter.playCommand.addTargetWithHandler { _ ->
            resume()
            MPRemoteCommandHandlerStatusSuccess
        }
        commandCenter.pauseCommand.addTargetWithHandler { _ ->
            pause()
            MPRemoteCommandHandlerStatusSuccess
        }
        commandCenter.togglePlayPauseCommand.addTargetWithHandler { _ ->
            if (player?.timeControlStatus == AVPlayerTimeControlStatusPlaying) pause() else resume()
            MPRemoteCommandHandlerStatusSuccess
        }
        listOf(
            commandCenter.nextTrackCommand,
            commandCenter.previousTrackCommand,
            commandCenter.skipForwardCommand,
            commandCenter.skipBackwardCommand,
            commandCenter.seekForwardCommand,
            commandCenter.seekBackwardCommand,
            commandCenter.changePlaybackPositionCommand,
        ).forEach { command -> command.enabled = false }
    }

    private fun updateNowPlayingInfo(state: PlayerState) {
        val infoCenter = MPNowPlayingInfoCenter.defaultCenter()
        val media = when (state) {
            PlayerState.Idle -> null
            is PlayerState.Buffering -> state.media
            is PlayerState.Playing -> state.media
            is PlayerState.Paused -> state.media
            is PlayerState.Error -> state.media
        }
        infoCenter.nowPlayingInfo = media?.let {
            mapOf<Any?, Any?>(
                MPMediaItemPropertyTitle to it.title,
                MPNowPlayingInfoPropertyIsLiveStream to true,
                MPNowPlayingInfoPropertyPlaybackRate to if (state is PlayerState.Playing) 1.0 else 0.0,
            )
        }
    }
}

@OptIn(ExperimentalForeignApi::class)
private class PlayerObserver(private val onChange: () -> Unit) : NSObject(), KVOObserverProtocol {
    override fun observeValueForKeyPath(
        keyPath: String?,
        ofObject: Any?,
        change: Map<Any?, *>?,
        context: COpaquePointer?,
    ) = onChange()
}