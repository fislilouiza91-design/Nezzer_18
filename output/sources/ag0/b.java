package ag0;

import android.graphics.Bitmap;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.s;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b extends WebViewClient {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1461393729")) {
            iSurgeon.surgeon$dispatch("1461393729", new Object[]{this, webView, str});
            return;
        }
        l.e("CookieWebView", this + " onLoadResource url: " + str, new Object[0]);
        super.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-67630764")) {
            iSurgeon.surgeon$dispatch("-67630764", new Object[]{this, webView, str});
            return;
        }
        l.e("CookieWebView", this + " onPageFinished url: " + str, new Object[0]);
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1946477839")) {
            iSurgeon.surgeon$dispatch("-1946477839", new Object[]{this, webView, str, bitmap});
            return;
        }
        l.e("CookieWebView", this + " onPageStarted url: " + str, new Object[0]);
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i12, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1031217305")) {
            iSurgeon.surgeon$dispatch("1031217305", new Object[]{this, webView, Integer.valueOf(i12), str, str2});
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this);
        sb2.append(" onReceivedError errorCode: ");
        sb2.append(i12);
        sb2.append(" description: ");
        sb2.append(str);
        l.e("CookieWebView", a0.b(sb2, " failingUrl: ", str2), new Object[0]);
        super.onReceivedError(webView, i12, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "887458092")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("887458092", new Object[]{this, webView, str})).booleanValue();
        }
        l.e("CookieWebView", this + " shouldOverrideUrlLoading url: " + str, new Object[0]);
        String strA = s.a(str);
        l.e("CookieWebView", this + " shouldOverrideUrlLoading newUrl: " + strA, new Object[0]);
        webView.loadUrl(strA);
        return true;
    }
}
