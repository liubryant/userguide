package com.inmo.userguide

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startActivity(
            Intent(this, LocalWebViewActivity::class.java).apply {
                putExtra(LocalWebViewActivity.EXTRA_URL, LocalWebViewActivity.DEFAULT_ASSET_URL)
            }
        )
        finish()
    }
}