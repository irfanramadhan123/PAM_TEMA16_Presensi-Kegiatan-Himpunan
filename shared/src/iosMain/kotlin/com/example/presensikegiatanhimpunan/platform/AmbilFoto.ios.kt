@file:OptIn(ExperimentalForeignApi::class)

package com.example.presensikegiatanhimpunan.platform

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.usePinned
import platform.AVFoundation.AVAuthorizationStatusAuthorized
import platform.AVFoundation.AVAuthorizationStatusNotDetermined
import platform.AVFoundation.AVCaptureDevice
import platform.AVFoundation.AVMediaTypeVideo
import platform.AVFoundation.authorizationStatusForMediaType
import platform.AVFoundation.requestAccessForMediaType
import platform.Foundation.NSData
import platform.UIKit.UIApplication
import platform.UIKit.UIImage
import platform.UIKit.UIImageJPEGRepresentation
import platform.UIKit.UIImagePickerController
import platform.UIKit.UIImagePickerControllerDelegateProtocol
import platform.UIKit.UIImagePickerControllerOriginalImage
import platform.UIKit.UIImagePickerControllerSourceType
import platform.UIKit.UINavigationControllerDelegateProtocol
import platform.darwin.NSObject
import platform.darwin.dispatch_async
import platform.darwin.dispatch_get_main_queue
import platform.posix.memcpy

// Izin kamera dicek dulu; kalau ditolak atau dibatalkan, hasilnya null.
@Composable
actual fun rememberAmbilFoto(hasil: (ByteArray?) -> Unit): () -> Unit {
    val delegate = remember { DelegatKamera() }
    delegate.hasil = hasil
    return remember {
        {
            when (AVCaptureDevice.authorizationStatusForMediaType(AVMediaTypeVideo)) {
                AVAuthorizationStatusAuthorized -> bukaKamera(delegate)
                AVAuthorizationStatusNotDetermined ->
                    AVCaptureDevice.requestAccessForMediaType(AVMediaTypeVideo) { boleh ->
                        dispatch_async(dispatch_get_main_queue()) {
                            if (boleh) bukaKamera(delegate) else delegate.hasil(null)
                        }
                    }
                else -> delegate.hasil(null)
            }
        }
    }
}

private fun bukaKamera(delegate: DelegatKamera) {
    val sumber = UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypeCamera
    if (!UIImagePickerController.isSourceTypeAvailable(sumber)) {
        delegate.hasil(null)
        return
    }
    val picker = UIImagePickerController().apply {
        sourceType = sumber
        this.delegate = delegate
    }
    UIApplication.sharedApplication.keyWindow?.rootViewController
        ?.presentViewController(picker, animated = true, completion = null)
}

private class DelegatKamera : NSObject(),
    UIImagePickerControllerDelegateProtocol, UINavigationControllerDelegateProtocol {
    var hasil: (ByteArray?) -> Unit = {}

    override fun imagePickerController(
        picker: UIImagePickerController,
        didFinishPickingMediaWithInfo: Map<Any?, *>
    ) {
        val gambar = didFinishPickingMediaWithInfo[UIImagePickerControllerOriginalImage] as? UIImage
        val data = gambar?.let { UIImageJPEGRepresentation(it, 0.85) }
        picker.dismissViewControllerAnimated(true, null)
        hasil(data?.keByteArray())
    }

    override fun imagePickerControllerDidCancel(picker: UIImagePickerController) {
        picker.dismissViewControllerAnimated(true, null)
        hasil(null)
    }
}

private fun NSData.keByteArray(): ByteArray {
    val ukuran = length.toInt()
    val bytes = ByteArray(ukuran)
    if (ukuran > 0) bytes.usePinned { memcpy(it.addressOf(0), this.bytes, length) }
    return bytes
}
