package me;

import android.taobao.windvane.extra.uc.t;
import com.uc.webview.export.JsPromptResult;
import com.uc.webview.export.JsResult;
import com.uc.webview.export.WebView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class e extends t {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f14730g;

    public e(b bVar) {
        this.f14730g = bVar;
    }

    @Override // android.taobao.windvane.extra.uc.t
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        b bVar = this.f14730g;
        if (bVar != null) {
            return bVar.u1(webView, str, str2, jsResult);
        }
        return false;
    }

    @Override // android.taobao.windvane.extra.uc.t
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        b bVar = this.f14730g;
        if (bVar == null) {
            return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }
        if (bVar.C2(webView, str, str2, str3, jsPromptResult)) {
            return true;
        }
        return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }

    public final void onProgressChanged(WebView webView, int i10) {
        b bVar = this.f14730g;
        if (bVar != null) {
            bVar.t0(webView, i10);
        }
        super.onProgressChanged(webView, i10);
    }

    @Override // android.taobao.windvane.extra.uc.t
    public void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        b bVar = this.f14730g;
        if (bVar != null) {
            bVar.w2(webView, str);
        }
    }
}
