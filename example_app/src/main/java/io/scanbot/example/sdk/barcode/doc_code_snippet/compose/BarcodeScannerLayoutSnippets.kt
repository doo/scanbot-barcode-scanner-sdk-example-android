package io.scanbot.example.sdk.barcode.doc_code_snippet.compose

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import io.scanbot.sdk.ui_v2.barcode.BarcodeScannerCustomUI


// @Tag("Buttons over the camera preview")
@Composable
fun ButtonsOverPreview() {
    // A Box draws its children in order: the button comes after the scanner, so it's on top.
    Box(Modifier.fillMaxSize()) {
        BarcodeScannerCustomUI(modifier = Modifier.fillMaxSize())
        Button(
            onClick = { Log.d("BarcodeScanner", "Close tapped") },
            modifier = Modifier.align(Alignment.TopEnd).statusBarsPadding(),
        ) { Text("Close") }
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
