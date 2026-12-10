
package com.violetwave.music

import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFF10091D))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFF1B1030))
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "VIOLET WAVE",
                            color = Color(0xFFD6A4FF),
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "MUSIC SEARCH",
                            color = Color.White,
                            fontSize = 12.sp,
                            letterSpacing = 4.sp
                        )
                    }

                    AndroidView(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp),
                        factory = { context ->
                            WebView(context).apply {
                                settings.javaScriptEnabled = true
                                settings.domStorageEnabled = true
                                settings.loadWithOverviewMode = true
                                settings.useWideViewPort = true

                                webViewClient = WebViewClient()
                                webChromeClient = WebChromeClient()

                                loadDataWithBaseURL(
                                    "https://cse.google.com",
                                    searchPage(),
                                    "text/html",
                                    "UTF-8",
                                    null
                                )
                            }
                        }
                    )
                }
            }
        }
    }

    private fun searchPage(): String {
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <meta name="viewport"
                      content="width=device-width, initial-scale=1.0">
                <style>
                    body {
                        margin: 0;
                        padding: 12px;
                        background: #10091D;
                        color: white;
                        font-family: Arial, sans-serif;
                    }
                    .gsc-control-cse {
                        background: #10091D !important;
                        border: none !important;
                    }
                    .gsc-webResult.gsc-result {
                        background: #211433 !important;
                        border: 1px solid #563477 !important;
                        border-radius: 12px !important;
                        margin-bottom: 10px !important;
                    }
                    .gs-title, .gs-title * {
                        color: #D6A4FF !important;
                    }
                    .gs-snippet {
                        color: white !important;
                    }
                    .gsc-input-box {
                        border-radius: 10px !important;
                    }
                    input.gsc-input {
                        color: black !important;
                    }
                    .gsc-search-button-v2 {
                        background: #873BCE !important;
                        border-color: #873BCE !important;
                        border-radius: 10px !important;
                    }
                </style>
                <script async
                    src="https://cse.google.com/cse.js?cx=e4f1d9ade24714ae0">
                </script>
            </head>
            <body>
                <div class="gcse-search"></div>
            </body>
            </html>
        """.trimIndent()
    }
}
