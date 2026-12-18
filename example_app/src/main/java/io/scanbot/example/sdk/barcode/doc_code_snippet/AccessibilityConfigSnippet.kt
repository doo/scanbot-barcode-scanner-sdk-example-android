package io.scanbot.example.sdk.barcode.doc_code_snippet

/*
    NOTE: this snippet of code is to be used only as a part of the website documentation.
    This code is not intended for any use outside of the support of documentation by Scanbot SDK GmbH employees.
*/

// @Tag("Configuring RTU UI v2 accessibility snippet")
import io.scanbot.sdk.ui_v2.barcode.configuration.BarcodeScannerScreenConfiguration

fun accessibilityConfigSnippet() {
    BarcodeScannerScreenConfiguration().apply {
        this.actionBar.flipCameraButton.title.visible = true
        this.actionBar.torchButton.title.visible = true
        this.actionBar.zoomButton.title.visible = true
    }
}
// @EndTag("Configuring RTU UI v2 accessibility snippet")
