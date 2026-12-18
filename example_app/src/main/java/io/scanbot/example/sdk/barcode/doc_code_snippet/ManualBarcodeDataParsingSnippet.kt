package io.scanbot.example.sdk.barcode.doc_code_snippet

/*
    NOTE: this snippet of code is to be used only as a part of the website documentation.
    This code is not intended for any use outside of the support of documentation by Scanbot SDK GmbH employees.
*/

import android.content.Context
import io.scanbot.sdk.barcode_scanner.ScanbotBarcodeScannerSDK

fun manualBarcodeDataParsing(context: Context, barcodeString: String) {
    val scanbotSDK = ScanbotBarcodeScannerSDK(context);
    scanbotSDK.createBarcodeDocumentParser().getOrNull()?.parse(barcodeString)
}
