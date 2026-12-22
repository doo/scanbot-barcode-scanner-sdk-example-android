package io.scanbot.example.sdk.barcode.doc_code_snippet.views

import android.graphics.Color
import android.view.View
import io.scanbot.sdk.barcode.BarcodeFormat
import io.scanbot.sdk.barcode.BarcodeItem
import io.scanbot.sdk.barcode.BarcodeScanner
import io.scanbot.sdk.barcode.setBarcodeFormats
import io.scanbot.sdk.barcode.ui.BarcodePolygonsStaticView
import io.scanbot.sdk.barcode.ui.BarcodeScanAndCountView
import io.scanbot.sdk.barcode.ui.IBarcodeScanCountViewCallback

fun scanAndCountBarcodeTypesViewSnippet(
    barcodeScanAndCountView: BarcodeScanAndCountView,
    barcodeScanner: BarcodeScanner,
    callback: IBarcodeScanCountViewCallback,
) {
    // @Tag("Barcode types for counting in views")
    // Set the barcode types before initScanningBehavior(), which copies the scanner configuration:
    barcodeScanner.setConfiguration(
        barcodeScanner.copyCurrentConfiguration().apply {
            setBarcodeFormats(listOf(BarcodeFormat.EAN_13))
        },
    )
    barcodeScanAndCountView.initScanningBehavior(barcodeScanner, callback)
    // @EndTag("Barcode types for counting in views")
}

fun scanAndCountExpectedBarcodesViewSnippet(barcodeScanAndCountView: BarcodeScanAndCountView) {
    // @Tag("Barcodes on a list in views")
    // The barcode values that you expect, for example from your stock list:
    val expectedValues = setOf("3611234567893", "3618888888886")

    // Call these setters after initScanningBehavior(), which resets the acceptance delegate:
    barcodeScanAndCountView.counterOverlayController.setBarcodeAcceptedDelegate(
        object : BarcodePolygonsStaticView.BarcodeAcceptanceDelegate {
            override fun shouldAccept(barcodeItem: BarcodeItem): Boolean {
                return barcodeItem.text in expectedValues
            }
        },
    )
    barcodeScanAndCountView.counterOverlayController.setBarcodeAppearanceDelegate(
        object : BarcodePolygonsStaticView.BarcodeAppearanceDelegate {
            override fun getPolygonStyle(
                defaultStyle: BarcodePolygonsStaticView.BarcodePolygonStyle,
                barcodeItem: BarcodeItem,
            ): BarcodePolygonsStaticView.BarcodePolygonStyle {
                // Outline the barcodes that aren't on the list in red:
                return defaultStyle.copy(strokeDeclinedColor = Color.RED)
            }
        },
    )
    barcodeScanAndCountView.counterOverlayController.setBarcodeItemViewBinder(
        object : BarcodePolygonsStaticView.BarcodeItemViewBinder {
            override fun bindView(view: View, barcodeItem: BarcodeItem, isBarcodeAccepted: Boolean) {
                // Show the checkmark only on the barcodes on the list:
                view.visibility = if (isBarcodeAccepted) View.VISIBLE else View.INVISIBLE
            }
        },
    )
    // @EndTag("Barcodes on a list in views")
}

fun scanAndCountOutlineStyleViewSnippet(barcodeScanAndCountView: BarcodeScanAndCountView) {
    // @Tag("Outline style for counting in views")
    barcodeScanAndCountView.counterOverlayController.setBarcodeAppearanceDelegate(
        object : BarcodePolygonsStaticView.BarcodeAppearanceDelegate {
            override fun getPolygonStyle(
                defaultStyle: BarcodePolygonsStaticView.BarcodePolygonStyle,
                barcodeItem: BarcodeItem,
            ): BarcodePolygonsStaticView.BarcodePolygonStyle {
                // Magenta outlines with a light magenta fill:
                return defaultStyle.copy(
                    strokeColor = Color.MAGENTA,
                    fillColor = Color.argb(80, 255, 0, 255),
                    useFill = true,
                )
            }
        },
    )
    // @EndTag("Outline style for counting in views")
}
