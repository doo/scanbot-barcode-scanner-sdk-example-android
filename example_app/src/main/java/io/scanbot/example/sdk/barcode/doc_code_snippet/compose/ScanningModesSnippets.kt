package io.scanbot.example.sdk.barcode.doc_code_snippet.compose

import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import io.scanbot.common.onSuccess
import io.scanbot.sdk.barcode.BarcodeItem
import io.scanbot.sdk.geometry.AspectRatio
import io.scanbot.sdk.ui_v2.barcode.BarcodeScannerCustomUI
import io.scanbot.sdk.ui_v2.common.components.FinderConfiguration

// @Tag("Scanning a single barcode")
@Composable
fun SingleBarcodeSnippet() {
    // Becomes true with the first barcode, which stops scanning:
    val scanned = remember { mutableStateOf(false) }
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        // Stop scanning after the first barcode here:
        barcodeScanningEnabled = !scanned.value,
        onBarcodeScanningResult = { result ->
            result.onSuccess { data ->
                val barcode = data.barcodes.firstOrNull()
                if (barcode != null && !scanned.value) {
                    scanned.value = true
                    // Handle the barcode here, for example by opening a result screen:
                    Log.d("BarcodeScanner", "Scanned: ${barcode.text}")
                }
            }
        },
    )
}
// @EndTag("Scanning a single barcode")

// @Tag("Scanning multiple barcodes")
@Composable
fun MultipleBarcodesSnippet() {
    // The barcodes scanned so far:
    val scannedBarcodes = remember { mutableStateListOf<BarcodeItem>() }
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        // Remove the viewfinder here, so that every barcode in the camera image is read:
        finderConfiguration = null,
        onBarcodeScanningResult = { result ->
            result.onSuccess { data ->
                data.barcodes.forEach { barcode ->
                    // Add each new barcode to the list here:
                    if (scannedBarcodes.none { it.text == barcode.text && it.format == barcode.format }) {
                        scannedBarcodes.add(barcode)
                        Log.d("BarcodeScanner", "Scanned: ${barcode.text}")
                    }
                }
            }
        },
    )
}
// @EndTag("Scanning multiple barcodes")

// @Tag("Batch scanning")
@Composable
fun BatchScanningSnippet() {
    // The barcodes scanned so far:
    val scannedBarcodes = remember { mutableStateListOf<BarcodeItem>() }
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        // Read only the barcodes inside a wide viewfinder here:
        finderConfiguration = FinderConfiguration(aspectRatio = AspectRatio(2.0, 1.0)),
        onBarcodeScanningResult = { result ->
            result.onSuccess { data ->
                data.barcodes.forEach { barcode ->
                    // Add each new barcode to the list here:
                    if (scannedBarcodes.none { it.text == barcode.text && it.format == barcode.format }) {
                        scannedBarcodes.add(barcode)
                        Log.d("BarcodeScanner", "Scanned: ${barcode.text}")
                    }
                }
            }
        },
    )
}
// @EndTag("Batch scanning")

// @Tag("Scanning tiny barcodes")
@Composable
fun TinyBarcodesSnippet() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        // Lock the focus at the shortest distance that the camera supports here:
        minFocusDistanceLock = true,
    )
}
// @EndTag("Scanning tiny barcodes")

// @Tag("Scanning distant barcodes")
@Composable
fun DistantBarcodesSnippet() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        // Zoom in here. A value above the maximum zoom of the camera results in the maximum:
        zoomLevel = 20.0f,
    )
}
// @EndTag("Scanning distant barcodes")
