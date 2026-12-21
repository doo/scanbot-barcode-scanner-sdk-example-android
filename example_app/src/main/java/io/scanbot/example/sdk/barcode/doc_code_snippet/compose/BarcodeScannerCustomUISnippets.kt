package io.scanbot.example.sdk.barcode.doc_code_snippet.compose

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.scanbot.common.onSuccess
import io.scanbot.sdk.barcode.BarcodeScannerConfiguration
import io.scanbot.sdk.ui_v2.barcode.BarcodeScannerCustomUI
import io.scanbot.sdk.ui_v2.common.CameraModule
import io.scanbot.sdk.ui_v2.common.CameraPermissionScreen
import io.scanbot.sdk.ui_v2.common.CameraPreviewMode
import io.scanbot.sdk.ui_v2.common.components.ScanbotCameraPermissionView

// @Tag("Minimal barcode scanner")
@Composable
fun MinimalBarcodeScannerSnippet() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        onBarcodeScanningResult = { result ->
            result.onSuccess { data ->
                // Handle scanned barcodes here:
                data.barcodes.forEach { Log.d("BarcodeScanner", "Scanned: ${it.text}") }
            }
        },
    )
}
// @EndTag("Minimal barcode scanner")

// @Tag("Camera permission view")
@Composable
fun CameraPermissionViewSnippet() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        // View that is shown while the camera permission is not granted:
        permissionView = {
            ScanbotCameraPermissionView(
                modifier = Modifier.fillMaxSize(),
                // Set the texts of the view here:
                permissionConfig = CameraPermissionScreen().apply {
                    enableCameraTitle.text = "Camera permission denied!"
                    enableCameraExplanation.text = "Allow the camera to start scanning."
                    enableCameraButton.text = "Grant permission"
                    closeButton.text = "Close"
                },
                onClose = {
                    // Handle the close button here
                },
            )
        },
    )
}
// @EndTag("Camera permission view")

// @Tag("Camera view settings")
@Composable
fun CameraViewSettingsSnippet() {
    BarcodeScannerCustomUI(
        // Modify the size of the camera view here:
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp),
        // Select the camera here. Possible values: BACK, FRONT, BACK_WIDEST
        cameraModule = CameraModule.BACK,
        // Set the camera preview mode here. Possible values: FILL_IN, FIT_IN
        cameraPreviewMode = CameraPreviewMode.FILL_IN,
        // Let the user tap the camera view to focus:
        touchToFocusEnabled = true,
    )
}
// @EndTag("Camera view settings")

// @Tag("Flashlight and zoom buttons")
@Composable
fun FlashlightAndZoomSnippet() {
    // Use these states to control the flashlight and the zoom:
    val torchEnabled = remember { mutableStateOf(false) }
    val zoomedIn = remember { mutableStateOf(false) }
    Box(modifier = Modifier.fillMaxSize()) {
        BarcodeScannerCustomUI(
            modifier = Modifier.fillMaxSize(),
            // Enable or disable the flashlight here:
            torchEnabled = torchEnabled.value,
            // Set the zoom level here. 1.0 is no zoom:
            zoomLevel = if (zoomedIn.value) 2.0f else 1.0f,
        )
        // Buttons after the camera view are drawn on top of it:
        Button(
            onClick = { torchEnabled.value = !torchEnabled.value },
            modifier = Modifier.align(Alignment.BottomStart).padding(16.dp),
        ) {
            Text("Flash")
        }
        Button(
            onClick = { zoomedIn.value = !zoomedIn.value },
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp),
        ) {
            Text("Zoom")
        }
    }
}
// @EndTag("Flashlight and zoom buttons")

// @Tag("Pause scanning")
@Composable
fun PauseScanningSnippet() {
    // The last scanned barcode. Scanning pauses while it is set:
    val scannedText = remember { mutableStateOf<String?>(null) }
    Box(modifier = Modifier.fillMaxSize()) {
        BarcodeScannerCustomUI(
            modifier = Modifier.fillMaxSize(),
            // Enable or disable barcode scanning here. The camera keeps running:
            barcodeScanningEnabled = scannedText.value == null,
            onBarcodeScanningResult = { result ->
                result.onSuccess { data ->
                    data.barcodes.firstOrNull()?.let { scannedText.value = it.text }
                }
            },
        )
        // Resume scanning when the user taps the button:
        scannedText.value?.let { text ->
            Button(
                onClick = { scannedText.value = null },
                modifier = Modifier.align(Alignment.BottomCenter),
            ) {
                Text("Scanned: $text. Scan next")
            }
        }
    }
}
// @EndTag("Pause scanning")

// @Tag("AR Overlay in the camera view")
@Composable
fun ArOverlayInCameraViewSnippet() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        // Remove the viewfinder, so that the AR Overlay marks every barcode in the camera image:
        finderConfiguration = null,
        // Enable low latency tracking to make the AR overlay follow barcodes faster
        barcodeScannerConfiguration = BarcodeScannerConfiguration(lowLatencyTracking = true),
        // Add the AR Overlay here:
        arPolygonView = { BarcodeArOverlaySnippet() },
    )
}
// @EndTag("AR Overlay in the camera view")
