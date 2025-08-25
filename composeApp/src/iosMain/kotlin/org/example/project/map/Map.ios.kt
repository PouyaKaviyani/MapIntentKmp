package org.example.project.map

import platform.Foundation.NSCharacterSet
import platform.Foundation.NSString
import platform.Foundation.NSURL
import platform.Foundation.URLQueryAllowedCharacterSet
import platform.Foundation.stringByAddingPercentEncodingWithAllowedCharacters
import platform.UIKit.UIApplication

actual class Map {
    actual fun openMap(latitude: Double, longitude: Double, label: String) {
        val encodedLabel = label.encodeURLComponent()
        val url = "http://maps.apple.com/?ll=$latitude,$longitude&q=$encodedLabel"

        val nsUrl = NSURL.URLWithString(url)
        if (nsUrl != null) {
            UIApplication.sharedApplication.openURL(
                nsUrl,
                options = emptyMap<Any?, Any?>(),
                completionHandler = null
            )
        }
    }
}

// helper برای Encode کردن متن فارسی در URL
fun String.encodeURLComponent(): String = this.encodeURIComponent()

// پیاده‌سازی encodeURIComponent با استفاده از APIهای بنیادین iOS برای پشتیبانی بهتر از یونیکد مانند فارسی
fun String.encodeURIComponent(): String =
    (this as NSString).stringByAddingPercentEncodingWithAllowedCharacters(NSCharacterSet.URLQueryAllowedCharacterSet) ?: this
