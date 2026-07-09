package com.example.cameraflip

import android.content.Context
import androidx.camera.core.CameraSelector
import androidx.core.content.ContextCompat
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import java.util.concurrent.Executor

class CameraViewModel : ViewModel() {

    private val _isFlipped = MutableLiveData(false)
    val isFlipped: LiveData<Boolean> = _isFlipped

    private var cameraProvider: ProcessCameraProvider? = null
    private var preview: Preview? = null

    fun toggleFlip() {
        _isFlipped.value = (_isFlipped.value == false)
    }

    fun startCamera(context: Context, previewView: androidx.camera.view.PreviewView) {
        viewModelScope.launch {
            val cameraProviderFuture = ProcessCameraProvider.getInstance(context)

            cameraProviderFuture.addListener({
                cameraProvider = cameraProviderFuture.get()

                // Build Preview
                preview = Preview.Builder()
                    .build()
                    .also {
                        it.setSurfaceProvider(previewView.surfaceProvider)
                    }

                // Select back camera
                val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA

                try {
                    // Unbind use cases before rebinding
                    cameraProvider?.unbindAll()

                    // Bind use cases to camera
                    cameraProvider?.bindToLifecycle(
                        (context as androidx.lifecycle.LifecycleOwner),
                        cameraSelector,
                        preview
                    )

                } catch (exc: Exception) {
                    exc.printStackTrace()
                }

            }, getExecutor(context))
        }
    }

    private fun getExecutor(context: Context): Executor {
        return ContextCompat.getMainExecutor(context)
    }
}
