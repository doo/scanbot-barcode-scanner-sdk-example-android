package io.scanbot.example.sdk.barcode.doc_code_snippet.views

import android.util.Log
import io.scanbot.sdk.barcode.BarcodeFormat
import io.scanbot.sdk.barcode.BarcodeItem
import io.scanbot.sdk.barcode.BarcodeScanner
import io.scanbot.sdk.barcode.textWithExtension
import io.scanbot.sdk.barcode.ui.BarcodePolygonsView
import io.scanbot.sdk.barcode.ui.BarcodeScannerView
import io.scanbot.sdk.barcode.ui.IBarcodeScannerViewCallback
import io.scanbot.sdk.camera.CaptureInfo
import io.scanbot.sdk.image.ImageRef

fun arOverlayTapsViewSnippet(barcodeScannerView: BarcodeScannerView, barcodeScanner: BarcodeScanner) {
    barcodeScannerView.selectionOverlayController.setEnabled(true)
    // @Tag("AR Overlay taps in views")
    barcodeScannerView.initScanningBehavior(
        barcodeScanner,
        resultHandler = null,
        callback = object : IBarcodeScannerViewCallback {
            override fun onSelectionOverlayBarcodeClicked(barcodeItem: BarcodeItem) {
                // Handle the barcode that the user tapped here:
                Log.d("BarcodeScanner", "Tapped: ${barcodeItem.text}")
            }

            override fun onCameraOpen() = Unit

            override fun onPictureTaken(image: ImageRef, captureInfo: CaptureInfo) = Unit
        },
    )
    // @EndTag("AR Overlay taps in views")
}

fun arOverlayHighlightViewSnippet(barcodeScannerView: BarcodeScannerView) {
    // @Tag("AR Overlay highlighting in views")
    barcodeScannerView.selectionOverlayController.setBarcodeHighlightedDelegate(
        object : BarcodePolygonsView.BarcodeHighlightDelegate {
            override fun shouldHighlight(barcodeItem: BarcodeItem): Boolean {
                // Return true to highlight a barcode, for example every QR code:
                return barcodeItem.format == BarcodeFormat.QR_CODE
            }
        },
    )
    // @EndTag("AR Overlay highlighting in views")
}

fun arOverlayLabelTextViewSnippet(barcodeScannerView: BarcodeScannerView) {
    // @Tag("AR Overlay label text in views")
    barcodeScannerView.selectionOverlayController.setBarcodeStringDelegate(
        object : BarcodePolygonsView.BarcodeStringDelegate {
            override fun overrideString(string: String, barcodeItem: BarcodeItem): String {
                // Return the text of the label here, for example the barcode value or a product name:
                return barcodeItem.textWithExtension
            }
        },
    )
    // @EndTag("AR Overlay label text in views")
}
