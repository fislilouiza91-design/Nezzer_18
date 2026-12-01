package ag0;

import android.graphics.Bitmap;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends WebChromeClient {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1010194810")) {
            iSurgeon.surgeon$dispatch("-1010194810", new Object[]{this, webView, Integer.valueOf(i12)});
        } else {
            super.onProgressChanged(webView, i12);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-312333508")) {
            iSurgeon.surgeon$dispatch("-312333508", new Object[]{this, webView, bitmap});
        } else {
            super.onReceivedIcon(webView, bitmap);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1575492489")) {
            iSurgeon.surgeon$dispatch("-1575492489", new Object[]{this, webView, str});
        } else {
            super.onReceivedTitle(webView, str);
        }
    }
}
