package io.scanbot.example.sdk.barcode.doc_code_snippet.views

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import io.scanbot.common.onSuccess
import io.scanbot.example.sdk.barcode.R
import io.scanbot.sdk.barcode.BarcodeItem
import io.scanbot.sdk.barcode.ui.BarcodeScannerView
import io.scanbot.sdk.barcode.ui.IBarcodeScannerViewCallback
import io.scanbot.sdk.barcode_scanner.ScanbotBarcodeScannerSDK
import io.scanbot.sdk.camera.CaptureInfo
import io.scanbot.sdk.geometry.AspectRatio
import io.scanbot.sdk.image.ImageRef

// @Tag("Scanning a single barcode in views")
class SingleBarcodeSnippetActivity : AppCompatActivity() {

    // Becomes true with the first barcode, so that scanning stays off when the camera reopens:
    private var scanned = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.doc_snippet_views_barcode_scanner)
        val barcodeScannerView = findViewById<BarcodeScannerView>(R.id.barcode_scanner_view)
        val barcodeScanner = ScanbotBarcodeScannerSDK(this).createBarcodeScanner().getOrThrow()

        barcodeScannerView.initCamera()
        barcodeScannerView.initScanningBehavior(
            barcodeScanner,
            resultHandler = { result, _ ->
                result.onSuccess { data ->
                    data.barcodes.firstOrNull()?.let { barcode ->
                        // Stop scanning after the first barcode here:
                        barcodeScannerView.viewController.isFrameProcessingEnabled = false
                        runOnUiThread {
                            scanned = true
                            // Handle the barcode here, for example by opening a result screen:
                            Log.d("BarcodeScanner", "Scanned: ${barcode.text}")
                        }
                    }
                }
                false
            },
            callback = object : IBarcodeScannerViewCallback {
                override fun onCameraOpen() {
                    // Opening the camera turns scanning on, so keep it off after the first barcode:
                    barcodeScannerView.viewController.isFrameProcessingEnabled = !scanned
                }

                override fun onPictureTaken(image: ImageRef, captureInfo: CaptureInfo) = Unit

                override fun onSelectionOverlayBarcodeClicked(barcodeItem: BarcodeItem) = Unit
            },
        )
    }
}
// @EndTag("Scanning a single barcode in views")

// @Tag("Scanning multiple barcodes in views")
class MultipleBarcodesSnippetActivity : AppCompatActivity() {

    // The barcodes scanned so far:
    private val scannedBarcodes = mutableListOf<BarcodeItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.doc_snippet_views_barcode_scanner)
        val barcodeScannerView = findViewById<BarcodeScannerView>(R.id.barcode_scanner_view)
        val barcodeScanner = ScanbotBarcodeScannerSDK(this).createBarcodeScanner().getOrThrow()

        barcodeScannerView.initCamera()
        // Remove the viewfinder here, so that every barcode in the camera image is read:
        barcodeScannerView.finderViewController.setFinderEnabled(false)
        // Pass on the barcodes of every camera image, not only one result per second:
        barcodeScannerView.viewController.barcodeScanningInterval = 0
        barcodeScannerView.initScanningBehavior(
            barcodeScanner,
            resultHandler = { result, _ ->
                result.onSuccess { data ->
                    runOnUiThread {
                        data.barcodes.forEach { barcode ->
                            // Add each new barcode to the list here:
                            if (scannedBarcodes.none { it.text == barcode.text && it.format == barcode.format }) {
                                scannedBarcodes.add(barcode)
                                Log.d("BarcodeScanner", "Scanned: ${barcode.text}")
                            }
                        }
                    }
                }
                false
            },
            callback = null,
        )
    }
}
// @EndTag("Scanning multiple barcodes in views")

// @Tag("Batch scanning in views")
class BatchScanningSnippetActivity : AppCompatActivity() {

    // The barcodes scanned so far:
    private val scannedBarcodes = mutableListOf<BarcodeItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.doc_snippet_views_barcode_scanner)
        val barcodeScannerView = findViewById<BarcodeScannerView>(R.id.barcode_scanner_view)
        val barcodeScanner = ScanbotBarcodeScannerSDK(this).createBarcodeScanner().getOrThrow()

        barcodeScannerView.initCamera()
        // Read only the barcodes inside a wide viewfinder here:
        barcodeScannerView.finderViewController.setRequiredAspectRatios(listOf(AspectRatio(2.0, 1.0)))
        // Pass on the barcodes of every camera image, not only one result per second:
        barcodeScannerView.viewController.barcodeScanningInterval = 0
        barcodeScannerView.initScanningBehavior(
            barcodeScanner,
            resultHandler = { result, _ ->
                result.onSuccess { data ->
                    runOnUiThread {
                        data.barcodes.forEach { barcode ->
                            // Add each new barcode to the list here:
                            if (scannedBarcodes.none { it.text == barcode.text && it.format == barcode.format }) {
                                scannedBarcodes.add(barcode)
                                Log.d("BarcodeScanner", "Scanned: ${barcode.text}")
                            }
                        }
                    }
                }
                false
            },
            callback = null,
        )
    }
}
// @EndTag("Batch scanning in views")

// @Tag("Scanning tiny barcodes in views")
class TinyBarcodesSnippetActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.doc_snippet_views_barcode_scanner)
        val barcodeScannerView = findViewById<BarcodeScannerView>(R.id.barcode_scanner_view)
        val barcodeScanner = ScanbotBarcodeScannerSDK(this).createBarcodeScanner().getOrThrow()

        barcodeScannerView.initCamera()
        // Before the camera opens, lock the focus at the shortest distance that the camera supports:
        barcodeScannerView.cameraConfiguration.lockMinFocusDistance(true)
        barcodeScannerView.initScanningBehavior(barcodeScanner, resultHandler = null, callback = null)
    }
}
// @EndTag("Scanning tiny barcodes in views")

// @Tag("Scanning distant barcodes in views")
class DistantBarcodesSnippetActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.doc_snippet_views_barcode_scanner)
        val barcodeScannerView = findViewById<BarcodeScannerView>(R.id.barcode_scanner_view)
        val barcodeScanner = ScanbotBarcodeScannerSDK(this).createBarcodeScanner().getOrThrow()

        barcodeScannerView.initCamera()
        barcodeScannerView.initScanningBehavior(
            barcodeScanner,
            resultHandler = null,
            callback = object : IBarcodeScannerViewCallback {
                override fun onCameraOpen() {
                    // Zoom in here. A value above the maximum zoom of the camera results in the maximum:
                    barcodeScannerView.cameraConfiguration.setPhysicalZoomRatio(20.0f)
                }

                override fun onPictureTaken(image: ImageRef, captureInfo: CaptureInfo) = Unit

                override fun onSelectionOverlayBarcodeClicked(barcodeItem: BarcodeItem) = Unit
            },
        )
    }
}
// @EndTag("Scanning distant barcodes in views")
