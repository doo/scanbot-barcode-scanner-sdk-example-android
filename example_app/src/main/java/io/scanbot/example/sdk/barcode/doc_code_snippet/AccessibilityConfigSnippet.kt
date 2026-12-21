package io.scanbot.example.sdk.barcode.doc_code_snippet

/*
    NOTE: this snippet of code is to be used only as a part of the website documentation.
    This code is not intended for any use outside of the support of documentation by Scanbot SDK GmbH employees.
*/

import io.scanbot.sdk.ui_v2.barcode.configuration.MultipleScanningMode
import io.scanbot.sdk.ui_v2.common.PolygonOutlineMode
import io.scanbot.sdk.ui_v2.barcode.configuration.BarcodeScannerScreenConfiguration

// @Tag("Configuring RTU UI v2 accessibility snippet")

fun accessibilityConfigSnippet() {
    BarcodeScannerScreenConfiguration().apply {
        this.actionBar.flipCameraButton.title.visible = true
        this.actionBar.torchButton.title.visible = true
        this.actionBar.zoomButton.title.visible = true
    }
}
// @EndTag("Configuring RTU UI v2 accessibility snippet")

fun accessibilityArOverlayOutlineSnippet() {
    // @Tag("Configuring RTU UI v2 AR overlay outline mode")
    BarcodeScannerScreenConfiguration().apply {
        this.useCase = MultipleScanningMode().apply {
            this.arOverlay.visible = true
            this.arOverlay.polygon.outlineMode = PolygonOutlineMode.STROKE
        }
    }
    // @EndTag("Configuring RTU UI v2 AR overlay outline mode")
}
