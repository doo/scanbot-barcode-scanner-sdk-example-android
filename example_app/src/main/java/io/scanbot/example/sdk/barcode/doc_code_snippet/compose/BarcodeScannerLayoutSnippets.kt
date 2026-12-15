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


// @Tag("Buttons over the camera view")
@Composable
fun ButtonsOverCameraView() {
    // A Box draws its children in order: the button comes after the composable, so it's on top.
    Box(Modifier.fillMaxSize()) {
        BarcodeScannerCustomUI(modifier = Modifier.fillMaxSize())
        Button(
            onClick = { Log.d("BarcodeScanner", "Close tapped") },
            modifier = Modifier.align(Alignment.TopEnd).statusBarsPadding(),
        ) { Text("Close") }
    }
}
// @EndTag("Buttons over the camera view")

// @Tag("Background before the camera starts")
@Composable
fun BackgroundBeforeCameraStarts() {
    Box(Modifier.fillMaxSize().background(Color.Black)) {
        // The composable is transparent until the camera delivers its first image, so this background shows.
        BarcodeScannerCustomUI(modifier = Modifier.fillMaxSize())
    }
}
// @EndTag("Background before the camera starts")

// @Tag("AR Overlay in the camera view")
@Composable
fun ScannerWithArOverlay() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        // No viewfinder: the composable reads the whole camera image, so the overlay marks every barcode in view.
        finderConfiguration = null,
        // The composable passes its scan results to the overlay.
        arPolygonView = { barcodesFlow -> BarcodeArOverlaySnippet(barcodesFlow) },
    )
}
// @EndTag("AR Overlay in the camera view")
