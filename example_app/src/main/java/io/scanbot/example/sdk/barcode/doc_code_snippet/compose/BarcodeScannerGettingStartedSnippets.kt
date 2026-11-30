package io.scanbot.example.sdk.barcode.doc_code_snippet.compose

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.scanbot.common.onFailure
import io.scanbot.common.onSuccess
import io.scanbot.sdk.ui_v2.barcode.BarcodeScannerCustomUI


// @Tag("Minimal barcode scanner")
@Composable
fun MinimalBarcodeScanner() {
    // All parameters have defaults. The composable asks for the camera permission itself.
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        onBarcodeScanningResult = { result ->
            result.onSuccess { data ->
                // The callback runs for every analyzed frame, also when the list is empty.
                data.barcodes.forEach { barcode -> Log.d("BarcodeScanner", "Scanned: ${barcode.format} ${barcode.text}") }
            }.onFailure { error ->
                Log.e("BarcodeScanner", "Scanning failed: ${error.message}")
            }
        },
    )
}
// @EndTag("Minimal barcode scanner")

// @Tag("Scanner inside a layout")
@Composable
fun ScannerInLayout() {
    var lastBarcode by remember { mutableStateOf("Nothing scanned yet") }
    Column(Modifier.fillMaxSize().background(Color.White).systemBarsPadding()) {
        Text("Scan the code on the package", Modifier.padding(16.dp))
        // The camera preview fills exactly the space the modifier gives it.
        BarcodeScannerCustomUI(
            modifier = Modifier.fillMaxWidth().height(260.dp),
            onBarcodeScanningResult = { result ->
                result.onSuccess { data ->
                    data.barcodes.firstOrNull()?.let { lastBarcode = it.text }
                }
            },
        )
        Text(lastBarcode, Modifier.padding(16.dp))
    }
}
// @EndTag("Scanner inside a layout")
