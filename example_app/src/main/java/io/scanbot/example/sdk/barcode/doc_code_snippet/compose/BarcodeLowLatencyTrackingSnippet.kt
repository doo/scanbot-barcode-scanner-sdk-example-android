package io.scanbot.example.sdk.barcode.doc_code_snippet.compose

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.scanbot.example.sdk.barcode.ui.compose.CustomBarcodesArView
import io.scanbot.sdk.barcode.BarcodeScannerConfiguration
import io.scanbot.sdk.ui_v2.barcode.BarcodeScannerCustomUI

// @Tag("Enable low latency tracking in Compose")
@Composable
fun BarcodeLowLatencyTrackingSnippet() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        barcodeScannerConfiguration = BarcodeScannerConfiguration(
            // Makes the AR overlay follow barcodes with minimal delay:
            lowLatencyTracking = true,
            // Optional: refines barcode outlines, which gives a steadier AR overlay:
            optimizedForOverlays = true,
        ),
        arPolygonView = {
            CustomBarcodesArView({ barcode ->
                // handle click on barcode in AR
            })
        },
    )
}
// @EndTag("Enable low latency tracking in Compose")
