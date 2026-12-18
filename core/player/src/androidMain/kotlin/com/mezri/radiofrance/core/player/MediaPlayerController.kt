package com.mezri.radiofrance.core.player

import android.content.ComponentName
import android.content.Context
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.google.common.util.concurrent.ListenableFuture
import com.google.common.util.concurrent.MoreExecutors
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

internal class MediaPlayerController(private val context: Context) : PlayerController {

    private val _state = MutableStateFlow<PlayerState>(PlayerState.Idle)
    override val state = _state.asStateFlow()

    private var currentMedia: PlayableMedia? = null
    private var mediaControllerFuture: ListenableFuture<MediaController>? = null
    private var mediaController: MediaController? = null
    private val playerListener = object : Player.Listener {
        override fun onEvents(player: Player, events: Player.Events) {
            updateState()
        }
    }
    private val controllerListener = object : MediaController.Listener {
        override fun onDisconnected(controller: MediaController) {
            stop()
        }
    }

    override fun play(media: PlayableMedia) {
        currentMedia = media
        mediaController?.let {
            playMedia(media)
        } ?: run {
            _state.value = PlayerState.Buffering(media)
            initMediaController(media)
        }
    }

    private fun playMedia(media: PlayableMedia) {
        mediaController?.setMediaItem(mapMediaItem(media))
        mediaController?.prepare()
        mediaController?.play()
    }

    override fun pause() {
        mediaController?.pause()
    }

    override fun resume() {
        mediaController?.play()
    }

    override fun stop() {
        mediaController?.stop()
        mediaController?.clearMediaItems()
        mediaControllerFuture?.let { MediaController.releaseFuture(it) }
        mediaControllerFuture = null
        mediaController = null
        currentMedia = null
        updateState()
    }

    private fun updateState() {
        val media = currentMedia
        _state.value = when {
            media == null || mediaController == null -> PlayerState.Idle
            mediaController?.playerError != null -> PlayerState.Error(media)
            mediaController?.playbackState == Player.STATE_BUFFERING -> PlayerState.Buffering(media)
            mediaController?.isPlaying == true -> PlayerState.Playing(media)
            else -> PlayerState.Paused(media)
        }
    }

    private fun initMediaController(media: PlayableMedia) {
        val mediaControllerFuture = mediaControllerFuture ?: initMediaControllerFuture()
        mediaControllerFuture.addListener({
            val connectedMediaController =
                runCatching { mediaControllerFuture.get() }.getOrNull() ?: run {
                    _state.value = PlayerState.Error(media)
                    return@addListener
                }
            if (mediaController == null) {
                connectedMediaController.addListener(playerListener)
                mediaController = connectedMediaController
            }
            playMedia(media)
        }, MoreExecutors.directExecutor())
    }

    private fun initMediaControllerFuture(): ListenableFuture<MediaController> {
        val sessionToken =
            SessionToken(context, ComponentName(context, PlaybackService::class.java))
        return MediaController
            .Builder(context, sessionToken)
            .setListener(controllerListener)
            .buildAsync()
            .also { mediaControllerFuture = it }
    }

    private fun mapMediaItem(media: PlayableMedia): MediaItem {
        return MediaItem.Builder()
            .setMediaId(media.id)
            .setUri(media.streamUrl)
            .setMediaMetadata(MediaMetadata.Builder().setTitle(media.title).build())
            .build()
    }
}
