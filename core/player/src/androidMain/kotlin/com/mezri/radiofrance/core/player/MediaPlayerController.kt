package com.mezri.radiofrance.core.player

import android.content.Context
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

internal class MediaPlayerController(private val context: Context) : PlayerController {

    private val _state = MutableStateFlow<PlayerState>(PlayerState.Idle)
    override val state = _state.asStateFlow()

    private var currentMedia: PlayableMedia? = null
    private var player: ExoPlayer? = null

    override fun play(media: PlayableMedia) {
        val player = player ?: createPlayer().also { player = it }   // créé à la demande
        currentMedia = media
        player.setMediaItem(MediaItem.fromUri(media.streamUrl))
        player.prepare()
        player.play()
    }

    override fun pause() {
        player?.pause()
    }

    override fun resume() {
        player?.play()
    }

    override fun stop() {
        player?.stop()
        player?.clearMediaItems()
        currentMedia = null
        player?.release()
        player = null
        updateState()
    }

    private fun updateState() {
        val media = currentMedia
        _state.value = when {
            media == null -> PlayerState.Idle
            player?.playerError != null -> PlayerState.Error(media)
            player?.playbackState == Player.STATE_BUFFERING -> PlayerState.Buffering(media)
            player?.isPlaying == true -> PlayerState.Playing(media)
            else -> PlayerState.Paused(media)
        }
    }

    private fun createPlayer(): ExoPlayer {
        val audioAttributes = AudioAttributes.Builder()
            .setUsage(C.USAGE_MEDIA)
            .setContentType(C.AUDIO_CONTENT_TYPE_MUSIC)
            .build()

        return ExoPlayer.Builder(context)
            .setAudioAttributes(audioAttributes, true)
            .setHandleAudioBecomingNoisy(true)
            .build()
            .apply {
                addListener(object : Player.Listener {
                    override fun onEvents(player: Player, events: Player.Events) = updateState()
                })
            }
    }
}
