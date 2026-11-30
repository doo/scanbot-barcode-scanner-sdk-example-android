package io.scanbot.example.sdk.barcode.doc_code_snippet.compose

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import io.scanbot.sdk.barcode.BarcodeFormat
import io.scanbot.sdk.barcode.BarcodeFormatCommonConfiguration
import io.scanbot.sdk.barcode.BarcodeScannerConfiguration
import io.scanbot.sdk.geometry.AspectRatio
import io.scanbot.sdk.ui_v2.barcode.BarcodeScannerCustomUI
import io.scanbot.sdk.ui_v2.common.components.FinderConfiguration

// @Tag("Viewfinder size and aspect ratio")
@Composable
fun ViewfinderSize() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        finderConfiguration = FinderConfiguration(
            // Width to height. The viewfinder takes the largest size with this ratio that fits.
            aspectRatio = AspectRatio(3.0, 1.0),
            // Optional upper limits. The aspect ratio stays the same.
            maxWidth = 320.dp,
            maxHeight = 200.dp,
        ),
    )
}
// @EndTag("Viewfinder size and aspect ratio")

// @Tag("Viewfinder position")
@Composable
fun ViewfinderPosition() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        finderConfiguration = FinderConfiguration(
            aspectRatio = AspectRatio(1.0, 1.0),
            maxWidth = 240.dp,
            // Keeps the viewfinder out of the status bar and the navigation bar.
            safeAreaInsets = WindowInsets.systemBars.asPaddingValues(),
            // Minimum distance between the viewfinder and the edges of the safe area.
            previewInsets = PaddingValues(top = 48.dp, start = 24.dp, end = 24.dp, bottom = 24.dp),
            // Moves the viewfinder to the top of the free space.
            verticalAlignment = Alignment.Top,
            horizontalAlignment = Alignment.CenterHorizontally,
        ),
    )
}
// @EndTag("Viewfinder position")

// @Tag("Viewfinder that follows the barcode type")
@Composable
fun ViewfinderForBarcodeType() {
    var twoD by remember { mutableStateOf(false) }
    Box(Modifier.fillMaxSize()) {
        BarcodeScannerCustomUI(
            modifier = Modifier.fillMaxSize(),
            finderConfiguration = FinderConfiguration(
                // Wide and flat for 1D codes, square for 2D codes.
                aspectRatio = if (twoD) AspectRatio(1.0, 1.0) else AspectRatio(3.0, 1.0),
                maxWidth = 300.dp,
            ),
        )
        Button(
            onClick = { twoD = !twoD },
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 64.dp),
        ) {
            Text(if (twoD) "Scan 1D codes" else "Scan 2D codes")
        }
    }
}
// @EndTag("Viewfinder that follows the barcode type")

// @Tag("Barcode types that follow the viewfinder")
@Composable
fun BarcodeTypesForViewfinder() {
    var twoD by remember { mutableStateOf(false) }
    val scannerConfiguration = remember(twoD) {
        BarcodeScannerConfiguration().apply {
            barcodeFormatConfigurations = listOf(
                BarcodeFormatCommonConfiguration(
                    formats = if (twoD) listOf(BarcodeFormat.QR_CODE) else listOf(BarcodeFormat.EAN_13)
                )
            )
        }
    }
    Box(Modifier.fillMaxSize()) {
        // The scanner reads its configuration only once. key() creates a new scanner, and the camera restarts.
        key(twoD) {
            BarcodeScannerCustomUI(
                modifier = Modifier.fillMaxSize(),
                barcodeScannerConfiguration = scannerConfiguration,
                finderConfiguration = FinderConfiguration(
                    aspectRatio = if (twoD) AspectRatio(1.0, 1.0) else AspectRatio(3.0, 1.0),
                    maxWidth = 300.dp,
                ),
            )
        }
        Button(onClick = { twoD = !twoD }, modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 64.dp)) {
            Text(if (twoD) "Scan 1D codes" else "Scan 2D codes")
        }
    }
}
// @EndTag("Barcode types that follow the viewfinder")

// @Tag("Viewfinder adapted to the screen width")
@Composable
fun ViewfinderForScreenWidth() {
    // BoxWithConstraints provides maxWidth, the width that is available to the scanner.
    BoxWithConstraints(Modifier.fillMaxSize()) {
        BarcodeScannerCustomUI(
            modifier = Modifier.fillMaxSize(),
            finderConfiguration = FinderConfiguration(
                aspectRatio = AspectRatio(2.0, 1.0),
                // 70 % of the width on phones, never wider than 400 dp on tablets.
                maxWidth = minOf(maxWidth * 0.7f, 400.dp),
            ),
        )
    }
}
// @EndTag("Viewfinder adapted to the screen width")

// @Tag("Overlay and stroke colors")
@Composable
fun ViewfinderColors() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        finderConfiguration = FinderConfiguration(
            // Area around the viewfinder. The alpha value sets the transparency.
            overlayColor = Color(0xFF1A237E).copy(alpha = 0.6f),
            // The stroke is transparent by default.
            strokeColor = Color(0xFFFFC107),
            strokeWidth = 6.dp,
            cornerRadius = 4.dp,
        ),
    )
}
// @EndTag("Overlay and stroke colors")

// @Tag("No viewfinder")
@Composable
fun NoViewfinder() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        // No overlay, no viewfinder: the scanner reads barcodes in the whole camera frame.
        finderConfiguration = null,
    )
}
// @EndTag("No viewfinder")

// @Tag("Content above, inside, and below the viewfinder")
@Composable
fun ViewfinderContent() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        finderConfiguration = FinderConfiguration(
            aspectRatio = AspectRatio(2.0, 1.0),
            // Between the top edge of the safe area and the viewfinder, full width.
            topContent = {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
                    Text(
                        "Point the camera at a barcode",
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                    )
                }
            },
            // Exactly the size of the viewfinder.
            finderContent = {
                Box(Modifier.fillMaxSize().border(BorderStroke(2.dp, Color.White), RoundedCornerShape(24.dp)))
            },
            // Between the viewfinder and the bottom edge of the safe area, full width.
            bottomContent = {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Button(onClick = { /* Your action */ }) {
                        Text("Enter code manually")
                    }
                }
            },
        ),
    )
}
// @EndTag("Content above, inside, and below the viewfinder")
