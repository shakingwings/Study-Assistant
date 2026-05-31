package com.example.studyassistant.service

import android.content.Context
import android.media.MediaPlayer
import android.net.Uri
import com.example.studyassistant.R
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

enum class WhiteNoiseType(val fileName: String, val displayName: String, val resId: Int) {
    RAIN("rain.mp3", "雨声", R.raw.rain),
    OCEAN("ocean.mp3", "海浪", R.raw.ocean),
    CAFE("cafe.mp3", "咖啡厅", R.raw.cafe),
    LIBRARY("library.mp3", "图书馆", R.raw.library),
    CAMPFIRE("campfire.mp3", "篝火", R.raw.campfire),
    BIRDS("birds.mp3", "鸟鸣", R.raw.birds),
    WIND("wind.mp3", "微风", R.raw.wind),
    THUNDER("thunder.mp3", "雷雨", R.raw.thunder);

    companion object {
        fun fromFileName(fileName: String): WhiteNoiseType? {
            return values().find { it.fileName == fileName }
        }
    }
}

@Singleton
class WhiteNoisePlayer @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private var mediaPlayer: MediaPlayer? = null
    private var currentVolume: Float = 0.5f
    private var currentType: WhiteNoiseType? = null
    private var isPlaying: Boolean = false

    fun play(type: WhiteNoiseType, loop: Boolean = true) {
        stop()
        try {
            mediaPlayer = MediaPlayer.create(context, type.resId)?.apply {
                isLooping = loop
                setVolume(currentVolume, currentVolume)
                setOnCompletionListener {
                    if (!loop) {
                        this@WhiteNoisePlayer.isPlaying = false
                    }
                }
                start()
            }
            currentType = type
            isPlaying = true
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun playFromUri(uri: Uri, loop: Boolean = true) {
        stop()
        try {
            mediaPlayer = MediaPlayer.create(context, uri)?.apply {
                isLooping = loop
                setVolume(currentVolume, currentVolume)
                start()
            }
            isPlaying = true
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun playFromFile(file: File, loop: Boolean = true) {
        stop()
        try {
            mediaPlayer = MediaPlayer().apply {
                setDataSource(file.absolutePath)
                prepare()
                isLooping = loop
                setVolume(currentVolume, currentVolume)
                start()
            }
            isPlaying = true
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun setVolume(volume: Float) {
        currentVolume = volume.coerceIn(0f, 1f)
        mediaPlayer?.setVolume(currentVolume, currentVolume)
    }

    fun getVolume(): Float = currentVolume

    fun pause() {
        mediaPlayer?.pause()
        isPlaying = false
    }

    fun resume() {
        mediaPlayer?.start()
        isPlaying = true
    }

    fun stop() {
        mediaPlayer?.apply {
            if (isPlaying) {
                stop()
            }
            release()
        }
        mediaPlayer = null
        currentType = null
        isPlaying = false
    }

    fun isPlaying(): Boolean = isPlaying

    fun getCurrentType(): WhiteNoiseType? = currentType

    fun toggle() {
        if (isPlaying) {
            pause()
        } else {
            resume()
        }
    }
}
