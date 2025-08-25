package org.example.project.map

import android.content.Context
import android.content.Intent
import androidx.core.net.toUri

actual class Map(
    private val context: Context
) {
    actual fun openMap(latitude: Double, longitude: Double, label: String) {
        val uri = "geo:$latitude,$longitude?q=$latitude,$longitude($label)".toUri()
        val intent = Intent(Intent.ACTION_VIEW, uri).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        val chooser = Intent.createChooser(intent, "Choose Map App").apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        context.startActivity(chooser)
    }
}
