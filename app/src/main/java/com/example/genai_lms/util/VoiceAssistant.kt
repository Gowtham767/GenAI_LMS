package com.example.genai_lms.util

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import java.util.*

/**
 * Comprehensive Voice Assistant combining Speech-to-Text and Text-to-Speech
 * Designed for accessible learning platform
 */
class VoiceAssistant(private val context: Context) {
    
    private var tts: TextToSpeech? = null
    private var speechRecognizer: SpeechRecognizer? = null
    private var isTTSInitialized = false
    private var isListening = false
    
    // Callbacks
    var onSpeechResult: ((String) -> Unit)? = null
    var onSpeechError: ((Int, String?) -> Unit)? = null
    var onListeningStateChanged: ((Boolean) -> Unit)? = null
    var onTTSStart: (() -> Unit)? = null
    var onTTSDone: (() -> Unit)? = null
    var onTTSError: (() -> Unit)? = null
    
    // Settings
    var speechRate: Float = 1.0f
        set(value) {
            field = value
            tts?.setSpeechRate(value)
        }
    
    var pitch: Float = 1.0f
        set(value) {
            field = value
            tts?.setPitch(value)
        }
    
    var language: Locale = Locale.getDefault()
        set(value) {
            field = value
            tts?.language = value
        }
    
    /**
     * Initialize Text-to-Speech engine
     */
    fun initializeTTS(onInit: (Boolean) -> Unit = {}) {
        if (tts != null) {
            onInit(isTTSInitialized)
            return
        }
        
        tts = TextToSpeech(context) { status ->
            isTTSInitialized = status == TextToSpeech.SUCCESS
            if (isTTSInitialized) {
                tts?.language = language
                tts?.setSpeechRate(speechRate)
                tts?.setPitch(pitch)
                
                // Set up utterance progress listener
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        onTTSStart?.invoke()
                    }
                    
                    override fun onDone(utteranceId: String?) {
                        onTTSDone?.invoke()
                    }
                    
                    override fun onError(utteranceId: String?) {
                        onTTSError?.invoke()
                    }
                })
            }
            onInit(isTTSInitialized)
        }
    }
    
    /**
     * Initialize Speech Recognizer
     */
    fun initializeSTT(): Boolean {
        if (!SpeechRecognizer.isRecognitionAvailable(context)) {
            return false
        }
        
        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(context)
        return speechRecognizer != null
    }
    
    /**
     * Speak text using TTS
     */
    fun speak(text: String, queueMode: Int = TextToSpeech.QUEUE_FLUSH, utteranceId: String = "tts_utterance") {
        if (isTTSInitialized && tts != null) {
            val params = Bundle().apply {
                putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, utteranceId)
            }
            tts?.speak(text, queueMode, params, utteranceId)
        }
    }
    
    /**
     * Stop speaking
     */
    fun stopSpeaking() {
        tts?.stop()
    }
    
    /**
     * Check if TTS is speaking
     */
    fun isSpeaking(): Boolean {
        return tts?.isSpeaking ?: false
    }
    
    /**
     * Start listening for voice input using Intent-based recognition
     * This is more reliable than SpeechRecognizer for most use cases
     */
    fun startListening(activity: Activity) {
        if (isListening) {
            return
        }
        
        if (!hasRecordAudioPermission(activity)) {
            requestRecordAudioPermission(activity)
            return
        }
        
        if (!isSpeechRecognitionAvailable()) {
            onSpeechError?.invoke(SpeechRecognizer.ERROR_CLIENT, "Speech recognition not available")
            return
        }
        
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, language.toString())
            putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak now...")
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
        }
        
        try {
            activity.startActivityForResult(intent, SPEECH_REQUEST_CODE)
            isListening = true
            onListeningStateChanged?.invoke(true)
        } catch (e: Exception) {
            isListening = false
            onListeningStateChanged?.invoke(false)
            onSpeechError?.invoke(SpeechRecognizer.ERROR_CLIENT, e.message)
        }
    }
    
    /**
     * Start continuous listening using SpeechRecognizer
     */
    fun startContinuousListening(activity: Activity) {
        if (isListening) {
            return
        }
        
        if (!hasRecordAudioPermission(activity)) {
            requestRecordAudioPermission(activity)
            return
        }
        
        if (speechRecognizer == null) {
            if (!initializeSTT()) {
                onSpeechError?.invoke(SpeechRecognizer.ERROR_CLIENT, "Speech recognizer initialization failed")
                return
            }
        }
        
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, language.toString())
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
        }
        
        speechRecognizer?.startListening(intent)
        isListening = true
        onListeningStateChanged?.invoke(true)
    }
    
    /**
     * Stop listening
     */
    fun stopListening() {
        speechRecognizer?.stopListening()
        isListening = false
        onListeningStateChanged?.invoke(false)
    }
    
    /**
     * Process speech recognition result
     */
    fun processSpeechResult(resultCode: Int, data: Intent?) {
        isListening = false
        onListeningStateChanged?.invoke(false)
        
        if (resultCode == Activity.RESULT_OK && data != null) {
            val results = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            val spokenText = results?.firstOrNull()
            if (spokenText != null && spokenText.isNotBlank()) {
                onSpeechResult?.invoke(spokenText)
            } else {
                onSpeechError?.invoke(SpeechRecognizer.ERROR_NO_MATCH, "No speech detected")
            }
        } else {
            val errorMessage = when (resultCode) {
                RecognizerIntent.RESULT_AUDIO_ERROR -> "Audio error"
                RecognizerIntent.RESULT_CLIENT_ERROR -> "Client error"
                RecognizerIntent.RESULT_NETWORK_ERROR -> "Network error"
                RecognizerIntent.RESULT_NO_MATCH -> "No match found"
                RecognizerIntent.RESULT_SERVER_ERROR -> "Server error"
                else -> "Unknown error"
            }
            onSpeechError?.invoke(SpeechRecognizer.ERROR_NO_MATCH, errorMessage)
        }
    }
    
    /**
     * Check if RECORD_AUDIO permission is granted
     */
    fun hasRecordAudioPermission(activity: Activity): Boolean {
        return ContextCompat.checkSelfPermission(
            activity,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
    }
    
    /**
     * Request RECORD_AUDIO permission
     */
    fun requestRecordAudioPermission(activity: Activity) {
        ActivityCompat.requestPermissions(
            activity,
            arrayOf(Manifest.permission.RECORD_AUDIO),
            RECORD_AUDIO_PERMISSION_CODE
        )
    }
    
    /**
     * Check if speech recognition is available
     */
    fun isSpeechRecognitionAvailable(): Boolean {
        return SpeechRecognizer.isRecognitionAvailable(context) ||
               context.packageManager.queryIntentActivities(
                   Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH),
                   PackageManager.MATCH_DEFAULT_ONLY
               ).isNotEmpty()
    }
    
    /**
     * Check if TTS is available
     */
    fun isTTSAvailable(): Boolean {
        return isTTSInitialized
    }
    
    /**
     * Speak with queue (add to queue instead of replacing)
     */
    fun speakQueued(text: String) {
        speak(text, TextToSpeech.QUEUE_ADD)
    }
    
    /**
     * Clean up resources
     */
    fun shutdown() {
        stopSpeaking()
        stopListening()
        tts?.stop()
        tts?.shutdown()
        tts = null
        speechRecognizer?.destroy()
        speechRecognizer = null
        isTTSInitialized = false
        isListening = false
    }
    
    companion object {
        const val SPEECH_REQUEST_CODE = 100
        const val RECORD_AUDIO_PERMISSION_CODE = 101
    }
}
