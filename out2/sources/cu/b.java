package cu;

import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import dh0.c0;
import oe.d;
import oe.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends a implements f, d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final b a = new b();

    public static b k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1511102768") ? (b) iSurgeon.surgeon$dispatch("1511102768", new Object[0]) : a;
    }

    public final boolean b(WebView webView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1819414282")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1819414282", new Object[]{this, webView, str, null})).booleanValue();
        }
        return false;
    }

    public final void c(WebView webView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1931256701")) {
            iSurgeon.surgeon$dispatch("-1931256701", new Object[]{this, webView, str, null});
        }
    }

    public final void d(WebView webView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "900677150")) {
            iSurgeon.surgeon$dispatch("900677150", new Object[]{this, webView, str, null});
        }
    }

    public final boolean e(WebView webView, String str, String str2, JsResult jsResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1800831285")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1800831285", new Object[]{this, webView, str, str2, jsResult, null})).booleanValue();
        }
        return false;
    }

    public final void f(WebView webView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1582262002")) {
            iSurgeon.surgeon$dispatch("-1582262002", new Object[]{this, webView, Integer.valueOf(i), null});
        }
    }

    public final void g(WebView webView, int i, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1027406718")) {
            iSurgeon.surgeon$dispatch("-1027406718", new Object[]{this, webView, Integer.valueOf(i), str, str2, null});
        }
    }

    public final void h(WebView webView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1835190442")) {
            iSurgeon.surgeon$dispatch("1835190442", new Object[]{this, webView, str, null});
        }
    }

    public final boolean i(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "587029629")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("587029629", new Object[]{this, webView, str, str2, str3, jsPromptResult, null})).booleanValue();
        }
        if (!TextUtils.equals("hw_aecmd:", str3)) {
            return false;
        }
        try {
            h hVarC = c0.c(webView);
            if (yt.b.d() != null) {
                c0.q(yt.b.d(), (Fragment) null, hVarC, str2);
            }
        } catch (Exception e) {
            l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
        }
        jsPromptResult.confirm(InitSecurityBridge.BLANK_STRING);
        return true;
    }
}
