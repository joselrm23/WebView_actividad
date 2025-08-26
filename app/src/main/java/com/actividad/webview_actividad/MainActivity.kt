package com.actividad.webview_actividad

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var webView: WebView  // opcionalmente como propiedad

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val urlInput = findViewById<EditText>(R.id.urlInput)
        val loadButton = findViewById<Button>(R.id.loadButton)
        webView = findViewById(R.id.webView)

        // Mantener navegación dentro del WebView
        webView.webViewClient = WebViewClient()

        // Habilitar JS solo si lo necesitas (ver nota de seguridad abajo)
        webView.settings.javaScriptEnabled = true

        // Carga inicial opcional
        webView.loadUrl("https://zajuna.sena.edu.co")

        loadButton.setOnClickListener {
            var url = urlInput.text.toString().trim()
            if (url.isNotEmpty()) {
                if (!url.startsWith("http://") && !url.startsWith("https://")) {
                    url = "https://$url"
                }
                webView.loadUrl(url)
            }
        }
    }
}