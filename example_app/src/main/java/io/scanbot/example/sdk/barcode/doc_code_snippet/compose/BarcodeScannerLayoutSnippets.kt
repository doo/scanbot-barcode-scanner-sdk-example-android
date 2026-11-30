package io.scanbot.example.sdk.barcode.doc_code_snippet.compose

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.scanbot.common.onSuccess
import io.scanbot.sdk.ui_v2.barcode.BarcodeScannerCustomUI


// @Tag("Buttons over the camera preview")
@Composable
fun ButtonsOverPreview() {
    var torchEnabled by remember { mutableStateOf(false) }
    var scanningEnabled by remember { mutableStateOf(true) }
    // A Box draws its children in order: the buttons come after the scanner, so they're on top.
    Box(Modifier.fillMaxSize()) {
        BarcodeScannerCustomUI(
            modifier = Modifier.fillMaxSize(),
            torchEnabled = torchEnabled,
            barcodeScanningEnabled = scanningEnabled,
            onBarcodeScanningResult = { result ->
                result.onSuccess { data -> data.barcodes.forEach { Log.d("BarcodeScanner", "Scanned: ${it.text}") } }
            },
        )
        Button(
            onClick = { Log.d("BarcodeScanner", "Close tapped") },
            modifier = Modifier.align(Alignment.TopEnd).statusBarsPadding().padding(16.dp),
        ) { Text("Close") }
        Row(
            Modifier.align(Alignment.BottomCenter).navigationBarsPadding().padding(24.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Button(onClick = { torchEnabled = !torchEnabled }) { Text(if (torchEnabled) "Flash off" else "Flash on") }
            Button(onClick = { scanningEnabled = !scanningEnabled }) { Text(if (scanningEnabled) "Pause" else "Resume") }
        }
    }
}
// @EndTag("Buttons over the camera preview")

// @Tag("Background behind the camera preview")
@Composable
fun BackgroundBehindPreview() {
    Box(Modifier.fillMaxSize().background(Color.Black)) {
        // The scanner is transparent until the camera delivers its first image, so this background shows.
        BarcodeScannerCustomUI(modifier = Modifier.fillMaxSize())
    }
}
// @EndTag("Background behind the camera preview")

// @Tag("AR Overlay inside the scanner")
@Composable
fun ScannerWithArOverlay() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        // No viewfinder: the scanner reads the whole camera image, so the overlay marks every barcode in view.
        finderConfiguration = null,
        // The scanner passes its scan results to the overlay.
        arPolygonView = { barcodesFlow -> BarcodeArOverlaySnippet(barcodesFlow) },
    )
}
// @EndTag("AR Overlay inside the scanner")
