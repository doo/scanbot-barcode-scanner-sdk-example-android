package io.scanbot.example.sdk.barcode.doc_code_snippet.compose

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.background
import io.scanbot.common.onSuccess
import io.scanbot.sdk.ui_v2.barcode.BarcodeScannerCustomUI
import io.scanbot.sdk.ui_v2.common.CameraModule
import io.scanbot.sdk.ui_v2.common.CameraPreviewMode
import io.scanbot.sdk.ui_v2.common.CameraPermissionScreen
import io.scanbot.sdk.ui_v2.common.components.ScanbotCameraPermissionView


// @Tag("Pause scanning after a scan")
@Composable
fun PauseAfterScan() {
    var scannedText by remember { mutableStateOf<String?>(null) }
    Box(Modifier.fillMaxSize()) {
        BarcodeScannerCustomUI(
            modifier = Modifier.fillMaxSize(),
            // The camera view keeps running. Only scanning stops.
            barcodeScanningEnabled = scannedText == null,
            onBarcodeScanningResult = { result ->
                // Empty results don't clear the text.
                result.onSuccess { data -> data.barcodes.firstOrNull()?.let { scannedText = it.text } }
            },
        )
        scannedText?.let { text ->
            // A result panel at the bottom, above the navigation bar.
            Column(
                Modifier.align(Alignment.BottomCenter).fillMaxWidth()
                    .background(Color.White).navigationBarsPadding().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text("Scanned: $text")
                Button(onClick = { scannedText = null }) { Text("Scan next") }
            }
        }
    }
}
// @EndTag("Pause scanning after a scan")

// @Tag("Flashlight and zoom buttons")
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
        Row(
            modifier = Modifier.align(Alignment.BottomCenter).navigationBarsPadding(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Button(onClick = { torchEnabled = !torchEnabled }) { Text("Flash") }
            Button(onClick = { zoomLevel = if (zoomLevel < 2f) 2f else 1f }) { Text("Zoom") }
        }
    }
}
// @EndTag("Flashlight and zoom buttons")

// @Tag("Camera, preview mode, and focus")
@Composable
fun CameraPreviewModeAndFocus() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        // BACK (default), FRONT, or BACK_WIDEST.
        cameraModule = CameraModule.BACK,
        // FILL_IN (default) crops the camera image to fill the camera view. FIT_IN displays the whole camera image.
        cameraPreviewMode = CameraPreviewMode.FIT_IN,
        // Lets the user tap the camera view to focus.
        touchToFocusEnabled = true,
    )
}
// @EndTag("Camera, preview mode, and focus")

// @Tag("Camera permission view with a button")
@Composable
fun ScannerWithOwnPermissionView() {
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {
        // The composable displays the camera image as soon as the permission is granted.
    }
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        // Displayed instead of the camera image while the permission is missing.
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
                // Without these texts, the view displays the names of its text keys.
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
