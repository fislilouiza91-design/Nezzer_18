package com.uc.webview.internal;

import android.content.Context;
import android.util.AttributeSet;
import com.taobao.orange.OConstant;
import com.uc.webview.base.Log;
import com.uc.webview.base.timing.TraceEvent;
import com.uc.webview.export.WebSettings;
import com.uc.webview.export.WebView;
import com.uc.webview.export.extension.UCClient;
import com.uc.webview.export.extension.UCExtension;
import com.uc.webview.internal.android.WebViewAndroid;
import com.uc.webview.internal.interfaces.IWebView;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class h {
    public static boolean a = false;
    public static final AtomicInteger b = new AtomicInteger(0);
    public static final AtomicInteger c = new AtomicInteger(0);
    public static final AtomicInteger d = new AtomicInteger(0);
    public static final f e = new f();

    public static void a() {
        f fVar = e;
        fVar.getClass();
        if (b()) {
            return;
        }
        fVar.c();
    }

    public static boolean b() {
        return b.get() != 0;
    }

    public static boolean c() {
        a();
        return b.get() == 2;
    }

    public static void a(int i, int i2) {
        if (i != 0) {
            String str = String.valueOf(i) + "(" + i2 + ")";
            Log.rInfo("WebViewFactory", "setCoreType:" + str);
            com.uc.webview.base.task.l.b("addHeaderInfo", new com.uc.webview.base.d(a8.a.c(d, new StringBuilder("wk_ucbsCoreType")), str));
            b.set(i);
            c.set(i2);
            f fVar = e;
            synchronized (fVar.a) {
                try {
                    fVar.a.notifyAll();
                } catch (Exception e2) {
                    Log.i("WebViewFactory", OConstant.DIMEN_FILE_LOCK, e2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    public static g a(Context context, WebView webView, AttributeSet attributeSet, boolean z, boolean z2, Map map) {
        int i;
        IWebView iWebViewCreateWebView;
        TraceEvent traceEventScoped = TraceEvent.scoped("WebViewFactory.createWebView");
        try {
            if (a || z) {
                i = 2;
            } else {
                if (!z2) {
                    e.a();
                }
                i = b.get();
                if (i == 0) {
                    i = 2;
                }
            }
            boolean z3 = 2 == i;
            Log.d("WebViewFactory", "createWebView(forceSys=" + z + ", creatingSysWin=" + a + ", useSys=" + z3 + ")=" + i);
            if (z3) {
                iWebViewCreateWebView = WebViewAndroid.create(context, attributeSet, webView);
            } else {
                iWebViewCreateWebView = c.a().createWebView(context, attributeSet, map);
            }
            IWebView iWebView = iWebViewCreateWebView;
            iWebView.setOverrideObject(webView);
            if (iWebView.getExtension() != null) {
                iWebView.getExtension().setClient(new UCClient());
            }
            WebSettings settingsInner = iWebView.getSettingsInner();
            settingsInner.setMixedContentMode(0);
            g gVar = new g(i, iWebView, new m(context.getApplicationContext(), iWebView), settingsInner, z3 ? null : new UCExtension(iWebView));
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
            return gVar;
        } catch (Throwable th) {
            if (traceEventScoped == null) {
                throw th;
            }
            try {
                traceEventScoped.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }
}
