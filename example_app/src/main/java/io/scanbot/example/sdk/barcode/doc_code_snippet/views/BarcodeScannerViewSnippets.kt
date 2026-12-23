package io.scanbot.example.sdk.barcode.doc_code_snippet.views

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import io.scanbot.common.onSuccess
import io.scanbot.example.sdk.barcode.R
import io.scanbot.sdk.barcode.BarcodeItem
import io.scanbot.sdk.barcode.BarcodeScannerFrameHandler
import io.scanbot.sdk.barcode.ui.BarcodeScannerView
import io.scanbot.sdk.barcode.ui.IBarcodeScannerViewCallback
import io.scanbot.sdk.barcode_scanner.ScanbotBarcodeScannerSDK
import io.scanbot.sdk.camera.CameraModule
import io.scanbot.sdk.camera.CameraPreviewMode
import io.scanbot.sdk.camera.CaptureInfo
import io.scanbot.sdk.image.ImageRef

// @Tag("Minimal barcode scanner in views")
class MinimalBarcodeScannerSnippetActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.doc_snippet_views_barcode_scanner)
        val barcodeScannerView = findViewById<BarcodeScannerView>(R.id.barcode_scanner_view)
        val resultText = findViewById<TextView>(R.id.result_text)
        val barcodeScanner = ScanbotBarcodeScannerSDK(this).createBarcodeScanner().getOrThrow()

        // Handle scanned barcodes here. This code runs on a background thread:
        val resultHandler = BarcodeScannerFrameHandler.ResultHandler { result, _ ->
            result.onSuccess { data ->
                data.barcodes.forEach { Log.d("BarcodeScanner", "Scanned: ${it.text}") }
                // Switch to the main thread before you change a view:
                data.barcodes.firstOrNull()?.let { barcode ->
                    runOnUiThread { resultText.text = barcode.text }
                }
            }
            false
        }
        barcodeScannerView.initCamera()
        barcodeScannerView.initScanningBehavior(barcodeScanner, resultHandler, callback = null)
    }
}
// @EndTag("Minimal barcode scanner in views")

// @Tag("Camera permission in views")
class CameraPermissionSnippetActivity : AppCompatActivity() {

    // Register the permission request before the activity starts:
    private val cameraPermissionRequest =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) {
                showBarcodeScanner()
            } else {
                // Show your own view that explains why the app needs the camera here
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Show the camera view only when the app has the camera permission:
        val permission = ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
        if (permission == PackageManager.PERMISSION_GRANTED) {
            showBarcodeScanner()
        } else {
            cameraPermissionRequest.launch(Manifest.permission.CAMERA)
        }
    }

    private fun showBarcodeScanner() {
        setContentView(R.layout.doc_snippet_views_barcode_scanner)
        val barcodeScannerView = findViewById<BarcodeScannerView>(R.id.barcode_scanner_view)
        val barcodeScanner = ScanbotBarcodeScannerSDK(this).createBarcodeScanner().getOrThrow()
        barcodeScannerView.initCamera()
        barcodeScannerView.initScanningBehavior(barcodeScanner, resultHandler = null, callback = null)
    }
}
// @EndTag("Camera permission in views")

// @Tag("Camera view settings in views")
class CameraViewSettingsSnippetActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // The layout sets the size of the camera view:
        setContentView(R.layout.doc_snippet_views_camera_view_size)
        val barcodeScannerView = findViewById<BarcodeScannerView>(R.id.barcode_scanner_view)
        val barcodeScanner = ScanbotBarcodeScannerSDK(this).createBarcodeScanner().getOrThrow()

        barcodeScannerView.initCamera()
        // Select the camera here. Possible values: BACK, FRONT
        barcodeScannerView.cameraConfiguration.setCameraModule(CameraModule.BACK)
        // Set the camera preview mode here. Possible values: FILL_IN, FIT_IN
        barcodeScannerView.cameraConfiguration.setCameraPreviewMode(CameraPreviewMode.FILL_IN)
        // Let the user tap the camera view to focus:
        barcodeScannerView.cameraConfiguration.setAutoFocusOnTouch(true)
        barcodeScannerView.initScanningBehavior(barcodeScanner, resultHandler = null, callback = null)
    }
}
// @EndTag("Camera view settings in views")

// @Tag("Flashlight and zoom buttons in views")
class FlashlightAndZoomSnippetActivity : AppCompatActivity() {

    // The camera view doesn't keep the flashlight and the zoom, so the activity does:
    private var flashEnabled = false
    private var zoomLevel = 1.0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.doc_snippet_views_flashlight_and_zoom)
        val barcodeScannerView = findViewById<BarcodeScannerView>(R.id.barcode_scanner_view)
        val barcodeScanner = ScanbotBarcodeScannerSDK(this).createBarcodeScanner().getOrThrow()

        barcodeScannerView.initCamera()
        barcodeScannerView.initScanningBehavior(
            barcodeScanner,
            resultHandler = null,
            callback = object : IBarcodeScannerViewCallback {
                override fun onCameraOpen() {
                    // Apply the flashlight and the zoom each time the camera opens:
                    barcodeScannerView.viewController.useFlash(flashEnabled)
                    barcodeScannerView.cameraConfiguration.setPhysicalZoomRatio(zoomLevel)
                }

                override fun onPictureTaken(image: ImageRef, captureInfo: CaptureInfo) = Unit

                override fun onSelectionOverlayBarcodeClicked(barcodeItem: BarcodeItem) = Unit
            },
        )

        findViewById<Button>(R.id.flash_button).setOnClickListener {
            flashEnabled = !flashEnabled
            barcodeScannerView.viewController.useFlash(flashEnabled)
        }
        findViewById<Button>(R.id.zoom_button).setOnClickListener {
            // Switch between no zoom (1.0) and a zoom level of 2.0 here:
            zoomLevel = if (zoomLevel == 1.0f) 2.0f else 1.0f
            barcodeScannerView.cameraConfiguration.setPhysicalZoomRatio(zoomLevel)
        }
    }
}
// @EndTag("Flashlight and zoom buttons in views")

// @Tag("Pause scanning in views")
class PauseScanningSnippetActivity : AppCompatActivity() {

    // Scanning pauses after each barcode until the user taps the button:
    private var scanningPaused = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.doc_snippet_views_pause_scanning)
        val barcodeScannerView = findViewById<BarcodeScannerView>(R.id.barcode_scanner_view)
        val resumeButton = findViewById<Button>(R.id.resume_button)
        val barcodeScanner = ScanbotBarcodeScannerSDK(this).createBarcodeScanner().getOrThrow()

        barcodeScannerView.initCamera()
        barcodeScannerView.initScanningBehavior(
            barcodeScanner,
            resultHandler = { result, _ ->
                result.onSuccess { data ->
                    data.barcodes.firstOrNull()?.let { barcode ->
                        // Pause scanning here. The camera keeps running:
                        barcodeScannerView.viewController.isFrameProcessingEnabled = false
                        runOnUiThread {
                            scanningPaused = true
                            resumeButton.text = "Scanned: ${barcode.text}. Scan next"
                            resumeButton.visibility = View.VISIBLE
                        }
                    }
                }
                false
            },
            callback = object : IBarcodeScannerViewCallback {
                override fun onCameraOpen() {
                    // Opening the camera turns scanning on, so keep the pause:
                    barcodeScannerView.viewController.isFrameProcessingEnabled = !scanningPaused
                }

                override fun onPictureTaken(image: ImageRef, captureInfo: CaptureInfo) = Unit

                override fun onSelectionOverlayBarcodeClicked(barcodeItem: BarcodeItem) = Unit
            },
        )

        // Resume scanning when the user taps the button:
        resumeButton.setOnClickListener {
            scanningPaused = false
            resumeButton.visibility = View.GONE
            barcodeScannerView.viewController.isFrameProcessingEnabled = true
        }
    }
}
// @EndTag("Pause scanning in views")

fun cameraOffAndOnViewSnippet(barcodeScannerView: BarcodeScannerView, cameraEnabled: Boolean) {
    // @Tag("Turning the camera off and on in views")
    if (cameraEnabled) {
        // Turn the camera on again here:
        barcodeScannerView.viewController.startPreview()
    } else {
        // Turn off the camera image and scanning here:
        barcodeScannerView.viewController.stopPreview()
    }
    // @EndTag("Turning the camera off and on in views")
}
