package io.scanbot.example.sdk.barcode.doc_code_snippet.compose

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.systemBars
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.ui.graphics.Color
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
            // Optional upper limit. The aspect ratio stays the same.
            maxWidth = 320.dp,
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
            // Keeps the viewfinder out of the status bar and the navigation bar.
            safeAreaInsets = WindowInsets.systemBars.asPaddingValues(),
            // 48 dp below the status bar, 16 dp from the sides.
            previewInsets = PaddingValues(start = 16.dp, top = 48.dp, end = 16.dp),
            // Moves the viewfinder to the top of the free space.
            verticalAlignment = Alignment.Top,
        ),
    )
}
// @EndTag("Viewfinder position")

// @Tag("Switching between 1D and 2D barcodes")
@Composable
fun ViewfinderForBarcodeType() {
    var scanQrCodes by remember { mutableStateOf(false) }
    Box(Modifier.fillMaxSize()) {
        // The composable reads its configuration only once. key() creates a new one, and the camera restarts.
        key(scanQrCodes) {
            BarcodeScannerCustomUI(
                modifier = Modifier.fillMaxSize(),
                barcodeScannerConfiguration = BarcodeScannerConfiguration().apply {
                    barcodeFormatConfigurations = listOf(
                        BarcodeFormatCommonConfiguration(
                            formats = listOf(if (scanQrCodes) BarcodeFormat.QR_CODE else BarcodeFormat.EAN_13),
                        )
                    )
                },
                finderConfiguration = FinderConfiguration(
                    // Square for QR codes, wide and flat for EAN-13 barcodes.
                    aspectRatio = if (scanQrCodes) AspectRatio(1.0, 1.0) else AspectRatio(3.0, 1.0),
                ),
            )
        }
        Button(
            onClick = { scanQrCodes = !scanQrCodes },
            modifier = Modifier.align(Alignment.BottomCenter).navigationBarsPadding(),
        ) {
            Text(if (scanQrCodes) "Scan EAN-13" else "Scan QR codes")
        }
    }
}
// @EndTag("Switching between 1D and 2D barcodes")

// @Tag("Viewfinder adapted to the screen width")
@Composable
fun ViewfinderForScreenWidth() {
    BoxWithConstraints(Modifier.fillMaxSize()) {
        // The width of the layout. BoxWithConstraints calls it maxWidth.
        val layoutWidth = maxWidth
        BarcodeScannerCustomUI(
            modifier = Modifier.fillMaxSize(),
            finderConfiguration = FinderConfiguration(
                aspectRatio = AspectRatio(2.0, 1.0),
                // 70 % of the layout width, but never wider than 400 dp, for example on tablets.
                maxWidth = minOf(layoutWidth * 0.7f, 400.dp),
            ),
        )
    }
}
// @EndTag("Viewfinder adapted to the screen width")

// @Tag("Viewfinder colors")
@Composable
fun ViewfinderColors() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        finderConfiguration = FinderConfiguration(
            // Area around the viewfinder. The alpha value sets the transparency.
            overlayColor = Color(0xFF1A237E).copy(alpha = 0.6f),
            // The outline is transparent by default.
            strokeColor = Color(0xFFFFC107),
            strokeWidth = 6.dp,
            cornerRadius = 4.dp,
        ),
    )
}
// @EndTag("Viewfinder colors")

// @Tag("No viewfinder")
@Composable
fun NoViewfinder() {
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        // No viewfinder and no dimmed area: the composable reads barcodes in the whole camera image.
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
            // Between the top edge of the safe area and the viewfinder. The hint sits right above the viewfinder.
            topContent = {
                Box(Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.BottomCenter) {
                    Text("Point the camera at a barcode", color = Color.White)
                }
            },
            // Exactly the size of the viewfinder.
            finderContent = { Box(Modifier.fillMaxSize().border(2.dp, Color.White)) },
            // Between the viewfinder and the bottom edge of the safe area. The button sits right below the viewfinder.
            bottomContent = {
                Box(Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.TopCenter) {
                    Button(onClick = { /* Your action */ }) { Text("Enter code manually") }
                }
            },
        ),
    )
}
// @EndTag("Content above, inside, and below the viewfinder")
