package com.example.demowebview
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.fragment.app.Fragment
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest


class HomeFragment : Fragment() {

    private lateinit var webView: WebView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_home, container, false)

        webView = view.findViewById(R.id.webView)

        webView.clearCache(true)
        webView.clearHistory()

        val settings = webView.settings
        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true
        settings.cacheMode = WebSettings.LOAD_NO_CACHE
        settings.mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
        settings.useWideViewPort = true
        settings.loadWithOverviewMode = true
        settings.userAgentString = settings.userAgentString + " MobileApp"

        // Activate the cookie
        android.webkit.CookieManager.getInstance().setAcceptCookie(true)
        android.webkit.CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true)

        // WebViewClient for handling error
        webView.webViewClient = object : WebViewClient() {

            override fun shouldOverrideUrlLoading(
                view: WebView,
                request: WebResourceRequest
            ): Boolean {
                // force refresh from network
                view.loadUrl(
                    request.url.toString(),
                    mapOf(
                        "Cache-Control" to "no-cache",
                        "Pragma" to "no-cache"
                    )
                )
                return true
            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                // if error, force re-load
                    view.post {
                        view.loadUrl(
                            request.url.toString(),
                            mapOf(
                                "Cache-Control" to "no-cache",
                                "Pragma" to "no-cache"
                            )
                        )
                    }

            }
        }

        webView.webChromeClient = WebChromeClient()

        // URL widget
        val url = "https://api.rschooltoday.com/widget/c3a9e584-0573-11ea-b603-82d0d8eb3b02"
        webView.loadUrl(
            url,
            mapOf(
                "Cache-Control" to "no-cache",
                "Pragma" to "no-cache"
            )
        )

        return view
    }

    override fun onDestroyView() {
        super.onDestroyView()
        webView.destroy()
    }
}