package io.scanbot.example.sdk.barcode.doc_code_snippet

/*
    NOTE: this snippet of code is to be used only as a part of the website documentation.
    This code is not intended for any use outside of the support of documentation by Scanbot SDK GmbH employees.
*/

import androidx.appcompat.app.AppCompatActivity
import io.scanbot.common.Result
import io.scanbot.example.sdk.barcode.R
import io.scanbot.sdk.barcode.BarcodeScannerFrameHandler
import io.scanbot.sdk.barcode.BarcodeScannerResult
import io.scanbot.sdk.barcode_scanner.ScanbotBarcodeScannerSDK
import io.scanbot.sdk.camera.FrameHandler
import io.scanbot.sdk.geometry.AspectRatio
import io.scanbot.sdk.ui.camera.FinderOverlayView
import io.scanbot.sdk.ui.camera.ScanbotCameraXView

fun finderOverlayViewSetup(activity: AppCompatActivity) {
    // @Tag("Setting up FinderOverlayView")
    val cameraView = activity.findViewById<ScanbotCameraXView>(R.id.camera)
    val finderOverlayView = activity.findViewById<FinderOverlayView>(R.id.finder_overlay)

    // we can use several aspect ratios:
    val barcodeAspectRatios = listOf(
        AspectRatio(1.0, 1.0), // square, e.g. for QR codes
        AspectRatio(4.0, 1.0) // wide, e.g. for 1D barcodes
    )
    finderOverlayView.setRequiredAspectRatios(barcodeAspectRatios)

    val barcodeScanner = ScanbotBarcodeScannerSDK(activity).createBarcodeScanner().getOrThrow()

    val barcodeScannerFrameHandler = BarcodeScannerFrameHandler.attach(cameraView, barcodeScanner)
    barcodeScannerFrameHandler.addResultHandler(object : BarcodeScannerFrameHandler.ResultHandler {
        override fun handle(result: Result<BarcodeScannerResult>, frame: FrameHandler.Frame): Boolean {
            // process the scanned result here
            return false
        }
    })
    // @EndTag("Setting up FinderOverlayView")
}
