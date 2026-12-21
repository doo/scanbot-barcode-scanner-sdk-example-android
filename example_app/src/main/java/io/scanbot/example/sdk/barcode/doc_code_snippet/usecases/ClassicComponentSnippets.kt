package io.scanbot.example.sdk.barcode.doc_code_snippet.usecases

import io.scanbot.sdk.barcode.BarcodeScanner
import io.scanbot.sdk.barcode.ui.BarcodeOverlayTextFormat
import io.scanbot.sdk.barcode.ui.BarcodeScannerView

fun enableBarcodeSelectionOverlaySnippet(barcodeScannerView: BarcodeScannerView) {
    // @Tag("Enable Barcode Selection Overlay")
    barcodeScannerView.selectionOverlayController.setEnabled(true)
    barcodeScannerView.viewController.apply {
        // This is important for Selection Overlay to work properly
        barcodeScanningInterval = 0
    }
    // @EndTag("Enable Barcode Selection Overlay")
}

fun selectionOverlayAppearanceConfigSnippet(
    barcodeScannerView: BarcodeScannerView,
    overlayStrokeWidth: Float,
    overlayPolygonColor: Int,
    overlayHighlightedPolygonColor: Int,
    overlayTextColor: Int,
    overlayTextHighlightedColor: Int,
    overlayTextContainerColor: Int,
    overlayTextContainerHighlightedColor: Int,
    overlayTextFormat: BarcodeOverlayTextFormat
) {
    // @Tag("Set appearance configuration")
    barcodeScannerView.selectionOverlayController.setBarcodeAppearanceDelegate { barcodeItem, proposedAppearance ->
        proposedAppearance.copy(
            polygonStyle = proposedAppearance.polygonStyle.copy(
                strokeWidth = overlayStrokeWidth,
                fillColor = overlayPolygonColor,
                fillHighlightedColor = overlayHighlightedPolygonColor,
                strokeColor = overlayPolygonColor,
                strokeHighlightedColor = overlayHighlightedPolygonColor,
            ),
            textStyle = proposedAppearance.textStyle.copy(
                textColor = overlayTextColor,
                textHighlightedColor = overlayTextHighlightedColor,
                textContainerColor = overlayTextContainerColor,
                textContainerHighlightedColor = overlayTextContainerHighlightedColor,
                textFormat = overlayTextFormat,
            ),
        )
    }
    // @EndTag("Set appearance configuration")
}

fun enableLowLatencyTrackingSnippet(
    barcodeScannerView: BarcodeScannerView,
    barcodeScanner: BarcodeScanner,
) {
    // @Tag("Enable low latency tracking")
    // Apply the configuration BEFORE enabling the selection overlay:
    // the overlay reads `lowLatencyTracking` from the scanner configuration.
    barcodeScanner.setConfiguration(
        barcodeScanner.copyCurrentConfiguration().apply {
            // Makes the AR overlay follow barcodes with minimal delay
            lowLatencyTracking = true
            // Optional: refines barcode outlines, which gives a steadier AR overlay
            optimizedForOverlays = true
        }
    )
    barcodeScannerView.selectionOverlayController.setEnabled(true)
    // @EndTag("Enable low latency tracking")
}
