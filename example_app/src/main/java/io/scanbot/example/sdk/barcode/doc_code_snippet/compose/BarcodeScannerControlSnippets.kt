package io.scanbot.example.sdk.barcode.doc_code_snippet.compose

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import io.scanbot.common.onSuccess
import io.scanbot.sdk.ui_v2.barcode.BarcodeScannerCustomUI
import io.scanbot.sdk.ui_v2.common.CameraModule
import io.scanbot.sdk.ui_v2.common.CameraPreviewMode
import io.scanbot.sdk.ui_v2.common.CameraPermissionScreen
import io.scanbot.sdk.ui_v2.common.components.ScanbotCameraPermissionView


// @Tag("Pause recognition after a scan")
@Composable
fun PauseAfterScan() {
    var scannedText by remember { mutableStateOf<String?>(null) }
    Box(Modifier.fillMaxSize()) {
        BarcodeScannerCustomUI(
            modifier = Modifier.fillMaxSize(),
            // The preview keeps running. Only the recognition stops.
            barcodeScanningEnabled = scannedText == null,
            onBarcodeScanningResult = { result ->
                result.onSuccess { data -> scannedText = data.barcodes.firstOrNull()?.text }
            },
        )
        scannedText?.let { text ->
            Column(Modifier.align(Alignment.BottomCenter)) {
                Text("Scanned: $text")
                Button(onClick = { scannedText = null }) { Text("Scan next") }
            }
        }
    }
}
// @EndTag("Pause recognition after a scan")

// @Tag("Torch and zoom from state")
@Composable
fun TorchAndZoom() {
    var torchEnabled by remember { mutableStateOf(false) }
    var zoomLevel by remember { mutableFloatStateOf(1f) }
    Box(Modifier.fillMaxSize()) {
        BarcodeScannerCustomUI(
            modifier = Modifier.fillMaxSize(),
            torchEnabled = torchEnabled,
            // 1.0 is no zoom. The camera limits larger values to its maximum.
            zoomLevel = zoomLevel,
        )
        Row(Modifier.align(Alignment.BottomCenter)) {
            Button(onClick = { torchEnabled = !torchEnabled }) { Text("Flash") }
            Button(onClick = { zoomLevel = if (zoomLevel < 2f) 2f else 1f }) { Text("Zoom") }
        }
    }
}
// @EndTag("Torch and zoom from state")

// @Tag("Camera and preview mode")
@Composable
fun CameraAndPreviewMode() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        // BACK (default), FRONT, or BACK_WIDEST.
        cameraModule = CameraModule.BACK,
        // FILL_IN (default) crops the camera image to fill the composable. FIT_IN shows the whole image.
        cameraPreviewMode = CameraPreviewMode.FIT_IN,
        // Lets the user tap the preview to focus.
        touchToFocusEnabled = true,
    )
}
// @EndTag("Camera and preview mode")

// @Tag("Camera permission view with a button")
@Composable
fun ScannerWithOwnPermissionView() {
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {
        // The scanner shows the camera as soon as the permission is granted.
    }
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        // Shown instead of the camera while the permission is missing.
        permissionView = {
            Column {
                Text("The camera is needed to scan barcodes.")
                Button(onClick = { launcher.launch(Manifest.permission.CAMERA) }) { Text("Allow camera") }
            }
        },
    )
}
// @EndTag("Camera permission view with a button")

// @Tag("Scanbot camera permission view with your texts")
@Composable
fun ScannerWithScanbotPermissionView() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        permissionView = {
            ScanbotCameraPermissionView(
                // Without a size, the view is only as tall as its content.
                modifier = Modifier.fillMaxSize(),
                // Without these texts, the view shows placeholder keys.
                permissionConfig = CameraPermissionScreen().apply {
                    enableCameraTitle.text = "Camera permission denied!"
                    enableCameraExplanation.text = "Allow the camera to start scanning."
                    enableCameraButton.text = "Grant permission"
                    closeButton.text = "Close"
                },
                onClose = { /* Runs when the user taps the close button. */ },
            )
        },
    )
}
// @EndTag("Scanbot camera permission view with your texts")
