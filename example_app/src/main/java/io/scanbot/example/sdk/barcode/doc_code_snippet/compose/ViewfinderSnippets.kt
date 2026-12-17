package io.scanbot.example.sdk.barcode.doc_code_snippet.compose

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import io.scanbot.sdk.barcode.BarcodeFormat
import io.scanbot.sdk.barcode.BarcodeFormatCommonConfiguration
import io.scanbot.sdk.barcode.BarcodeFormats
import io.scanbot.sdk.barcode.BarcodeScannerConfiguration
import io.scanbot.sdk.geometry.AspectRatio
import io.scanbot.sdk.ui_v2.barcode.BarcodeScannerCustomUI
import io.scanbot.sdk.ui_v2.common.components.FinderConfiguration

// @Tag("Viewfinder settings")
@Composable
fun ViewfinderSettingsSnippet() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        finderConfiguration = FinderConfiguration(
            // Modify aspect ratio of the viewfinder here:
            aspectRatio = AspectRatio(3.0, 1.0),
            // Limit the width of the viewfinder here:
            maxWidth = 320.dp,
            // Move the viewfinder to the top here:
            verticalAlignment = Alignment.Top,
            // Set the distance from the edges of the camera view here:
            previewInsets = PaddingValues(start = 16.dp, top = 48.dp, end = 16.dp),
            // Change viewfinder overlay color here:
            overlayColor = Color.Black.copy(alpha = 0.6f),
            // Change viewfinder stroke color here. It is transparent by default:
            strokeColor = Color.Yellow,
            // Change viewfinder stroke width and corner radius here:
            strokeWidth = 4.dp,
            cornerRadius = 8.dp,
        ),
    )
}
// @EndTag("Viewfinder settings")

// @Tag("Viewfinder content")
@Composable
fun ViewfinderContentSnippet() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        finderConfiguration = FinderConfiguration(
            aspectRatio = AspectRatio(2.0, 1.0),
            // Content between the top edge of the camera view and the viewfinder:
            topContent = {
                Text(
                    "Point the camera at a barcode",
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth(),
                )
            },
            // Content inside the viewfinder:
            finderContent = {
                Box(modifier = Modifier.fillMaxSize().border(2.dp, Color.Cyan))
            },
            // Content between the viewfinder and the bottom edge of the camera view:
            bottomContent = {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Button(onClick = { /* Handle the click here */ }) {
                        Text("Enter code manually")
                    }
                }
            },
        ),
    )
}
// @EndTag("Viewfinder content")

// @Tag("Viewfinder for the barcode type")
@Composable
fun ViewfinderForBarcodeTypeSnippet(scanQrCodes: Boolean) {
    // Create the scanner again when the barcode type changes, so that the new formats apply:
    key(scanQrCodes) {
        BarcodeScannerCustomUI(
            modifier = Modifier.fillMaxSize(),
            // Accept only QR codes or only 1D barcodes here:
            barcodeScannerConfiguration = BarcodeScannerConfiguration(
                barcodeFormatConfigurations = listOf(
                    BarcodeFormatCommonConfiguration.default().copy(
                        formats = if (scanQrCodes) listOf(BarcodeFormat.QR_CODE) else BarcodeFormats.oned,
                    ),
                ),
            ),
            finderConfiguration = FinderConfiguration(
                // Use a square viewfinder for QR codes and a wide one for 1D barcodes here:
                aspectRatio = if (scanQrCodes) AspectRatio(1.0, 1.0) else AspectRatio(3.0, 1.0),
            ),
        )
    }
}
// @EndTag("Viewfinder for the barcode type")
