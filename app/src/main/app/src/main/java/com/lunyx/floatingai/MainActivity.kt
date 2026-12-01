
package com.lunyx.floatingai

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 56, 40, 40)
        }

        layout.addView(TextView(this).apply {
            text = "Lunyx Floating AI"
            textSize = 24f
        })

        layout.addView(Button(this).apply {
            text = "Grant Overlay Permission"

            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    val intent = Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                    startActivity(intent)
                }
            }
        })

        layout.addView(Button(this).apply {
            text = "Start Floating Bubble"

            setOnClickListener {
                if (Settings.canDrawOverlays(this@MainActivity)) {
                    startService(
                        Intent(
                            this@MainActivity,
                            FloatingOverlayService::class.java
                        )
                    )
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Grant permission first",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        })

        layout.addView(Button(this).apply {
            text = "Stop Floating Bubble"

            setOnClickListener {
                stopService(
                    Intent(
                        this@MainActivity,
                        FloatingOverlayService::class.java
                    )
                )
            }
        })

        setContentView(layout)
    }
}
