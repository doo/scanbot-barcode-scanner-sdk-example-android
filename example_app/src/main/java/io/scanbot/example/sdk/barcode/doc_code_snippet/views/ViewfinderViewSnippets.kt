package io.scanbot.example.sdk.barcode.doc_code_snippet.views

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup.LayoutParams.WRAP_CONTENT
import android.widget.Button
import android.widget.FrameLayout
import android.widget.TextView
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import io.scanbot.example.sdk.barcode.R
import io.scanbot.sdk.barcode.BarcodeFormat
import io.scanbot.sdk.barcode.BarcodeFormats
import io.scanbot.sdk.barcode.BarcodeScanner
import io.scanbot.sdk.barcode.setBarcodeFormats
import io.scanbot.sdk.barcode.ui.BarcodeScannerView
import io.scanbot.sdk.barcode_scanner.ScanbotBarcodeScannerSDK
import io.scanbot.sdk.geometry.AspectRatio

// @Tag("Viewfinder settings in views")
class ViewfinderSettingsSnippetActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Draw the camera view under the system bars, with light icons on the camera image:
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
        )
        setContentView(R.layout.doc_snippet_views_full_screen)
        val barcodeScannerView = findViewById<BarcodeScannerView>(R.id.barcode_scanner_view)
        val barcodeScanner = ScanbotBarcodeScannerSDK(this).createBarcodeScanner().getOrThrow()

        barcodeScannerView.initCamera()
        // The viewfinder takes sizes in pixels, so convert dp values with the screen density:
        val density = resources.displayMetrics.density
        val finder = barcodeScannerView.finderViewController
        // Modify the aspect ratio of the viewfinder here:
        finder.setRequiredAspectRatios(listOf(AspectRatio(3.0, 1.0)))
        // Keep at least 48 dp between the top of the safe area and the viewfinder here:
        finder.setFinderInset(top = (48 * density).toInt())
        // Keep the viewfinder out of the area under the system bars here:
        ViewCompat.setOnApplyWindowInsetsListener(barcodeScannerView) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            finder.setSafeAreaInset(top = systemBars.top, bottom = systemBars.bottom)
            insets
        }
        // Change the viewfinder overlay color here, for example to black with an alpha of 0.6:
        finder.setOverlayColor(Color.argb(153, 0, 0, 0))
        // Change the viewfinder stroke color and width here:
        finder.setStrokeColor(Color.YELLOW)
        finder.setStrokeWidth((4 * density).toInt())
        barcodeScannerView.initScanningBehavior(barcodeScanner, resultHandler = null, callback = null)
    }
}
// @EndTag("Viewfinder settings in views")

// @Tag("Viewfinder content in views")
class ViewfinderContentSnippetActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.doc_snippet_views_barcode_scanner)
        val barcodeScannerView = findViewById<BarcodeScannerView>(R.id.barcode_scanner_view)
        val barcodeScanner = ScanbotBarcodeScannerSDK(this).createBarcodeScanner().getOrThrow()

        barcodeScannerView.initCamera()
        val density = resources.displayMetrics.density
        val finder = barcodeScannerView.finderViewController
        finder.setRequiredAspectRatios(listOf(AspectRatio(2.0, 1.0)))
        // Content between the top edge of the camera view and the viewfinder:
        finder.addTopPlaceholder(
            TextView(this).apply {
                text = "Point the camera at a barcode"
                setTextColor(Color.WHITE)
                gravity = Gravity.CENTER
            },
        )
        // Content inside the viewfinder:
        finder.addFinderPlaceholder(
            View(this).apply {
                background = GradientDrawable().apply { setStroke((2 * density).toInt(), Color.CYAN) }
            },
        )
        // Content between the viewfinder and the bottom edge. A container keeps the button clickable:
        val manualEntryButton = Button(this).apply {
            text = "Enter code manually"
            setOnClickListener { /* Handle the click here */ }
        }
        finder.addBottomPlaceholder(
            FrameLayout(this).apply {
                addView(manualEntryButton, FrameLayout.LayoutParams(WRAP_CONTENT, WRAP_CONTENT, Gravity.CENTER))
            },
        )
        barcodeScannerView.initScanningBehavior(barcodeScanner, resultHandler = null, callback = null)
    }
}
// @EndTag("Viewfinder content in views")

// @Tag("Viewfinder for the barcode type in views")
class ViewfinderForBarcodeTypeSnippetActivity : AppCompatActivity() {

    private lateinit var barcodeScannerView: BarcodeScannerView
    private lateinit var barcodeScanner: BarcodeScanner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.doc_snippet_views_barcode_scanner)
        barcodeScannerView = findViewById(R.id.barcode_scanner_view)
        barcodeScanner = ScanbotBarcodeScannerSDK(this).createBarcodeScanner().getOrThrow()

        barcodeScannerView.initCamera()
        barcodeScannerView.initScanningBehavior(barcodeScanner, resultHandler = null, callback = null)
        setBarcodeType(scanQrCodes = true)
    }

    // Call this function again when the user switches the barcode type:
    private fun setBarcodeType(scanQrCodes: Boolean) {
        // Accept only QR codes or only 1D barcodes here:
        barcodeScanner.setConfiguration(
            barcodeScanner.copyCurrentConfiguration().apply {
                setBarcodeFormats(if (scanQrCodes) listOf(BarcodeFormat.QR_CODE) else BarcodeFormats.oned)
            },
        )
        // Use a square viewfinder for QR codes and a wide one for 1D barcodes here:
        barcodeScannerView.finderViewController.setRequiredAspectRatios(
            listOf(if (scanQrCodes) AspectRatio(1.0, 1.0) else AspectRatio(3.0, 1.0)),
        )
    }
}
// @EndTag("Viewfinder for the barcode type in views")
