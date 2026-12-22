package io.scanbot.example.sdk.barcode.doc_code_snippet.usecases

import android.content.Context
import io.scanbot.sdk.barcode.BarcodeItem
import io.scanbot.sdk.barcode.ui.BarcodePolygonsStaticView
import io.scanbot.sdk.barcode.ui.BarcodeScanAndCountView
import io.scanbot.sdk.barcode.ui.IBarcodeScanCountViewCallback
import io.scanbot.sdk.barcode_scanner.ScanbotBarcodeScannerSDK

fun scanAndCountClassicUiSnippet(barcodeScanAndCountView: BarcodeScanAndCountView, context: Context) {
    // @Tag("Scan And Count Classic UI")
    barcodeScanAndCountView.initCamera()
    val scanbotSDK = ScanbotBarcodeScannerSDK(context)
    val barcodeScanner = scanbotSDK.createBarcodeScanner().getOrThrow()

    barcodeScanAndCountView.initScanningBehavior(
        barcodeScanner,
        callback = object : IBarcodeScanCountViewCallback {
            override fun onScanAndCountStarted() {
                // Show a progress indicator here.
            }

            override fun onLicenseError() {
                // Hide the progress indicator and handle the invalid license here.
            }

            override fun onScanAndCountFinished(barcodes: List<BarcodeItem>) {
                // Hide the progress indicator here.
                // `barcodes` contains the barcodes of this scan.
            }

            override fun onCameraOpen() {
                // The camera image is visible now.
            }
        }
    )
    // @EndTag("Scan And Count Classic UI")
}

fun getCountedBarcodesSnippet(barcodeScanAndCountView: BarcodeScanAndCountView) {
    // @Tag("Get all scanned barcodes and their count")
    val scannedBarcodes = barcodeScanAndCountView.countedBarcodes
    // @EndTag("Get all scanned barcodes and their count")
}

fun appearanceConfigurationSnippet(
    barcodeScanAndCountView: BarcodeScanAndCountView,
    drawPolygon: Boolean,
    strokeWidth: Float,
    strokeColor: Int,
    fillColor: Int,
    cornerRadius: Float
) {
    // @Tag("Set appearance configuration")
    barcodeScanAndCountView.counterOverlayController.setBarcodeAppearanceDelegate(object :
        BarcodePolygonsStaticView.BarcodeAppearanceDelegate {
        override fun getPolygonStyle(
            defaultStyle: BarcodePolygonsStaticView.BarcodePolygonStyle,
            barcodeItem: BarcodeItem
        ): BarcodePolygonsStaticView.BarcodePolygonStyle {
            return defaultStyle.copy(
                drawPolygon = drawPolygon,
                strokeWidth = strokeWidth,
                strokeColor = strokeColor,
                fillColor = fillColor,
                cornerRadius = cornerRadius,
            )
        }
    })
    // @EndTag("Set appearance configuration")
}