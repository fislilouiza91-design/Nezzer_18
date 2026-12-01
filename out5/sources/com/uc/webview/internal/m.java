package com.uc.webview.internal;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.taobao.windvane.extra.uc.v;
import com.uc.webview.base.Log;
import com.uc.webview.internal.interfaces.IPlatformPort;
import com.uc.webview.internal.interfaces.IWebView;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m {
    public static d i;
    public final boolean a;
    public int b = -1;
    public int c = -1;
    public static final Handler d = new Handler(Looper.getMainLooper());
    public static final LinkedHashSet e = new LinkedHashSet();
    public static final AtomicInteger f = new AtomicInteger();
    public static final AtomicInteger g = new AtomicInteger();
    public static boolean h = false;
    public static final i j = new i();
    public static final k k = new k();

    public m(Context context, IWebView iWebView) {
        boolean z = iWebView.getExtension() != null;
        this.a = z;
        if (z && i == null) {
            d dVar = new d(context);
            i = dVar;
            dVar.b = new l(context);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            dVar.a.registerReceiver(dVar, intentFilter);
            try {
                if (((Boolean) d.c.invoke((PowerManager) dVar.a.getSystemService("power"), null)).booleanValue()) {
                    l lVar = dVar.b;
                    if (lVar != null) {
                        Log.d("WebViewStatusMonitor", "onScreenOn");
                        if (((KeyguardManager) lVar.a.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
                            return;
                        }
                        Log.d("WebViewStatusMonitor", "onScreenUnLock");
                        IPlatformPort iPlatformPort = IPlatformPort.Instance.get();
                        if (iPlatformPort != null) {
                            iPlatformPort.onScreenUnLock();
                            iPlatformPort.onResume();
                            return;
                        }
                        return;
                    }
                    return;
                }
            } catch (Exception unused) {
            }
            if (dVar.b != null) {
                Log.d("WebViewStatusMonitor", "onScreenOff");
                Log.d("WebViewStatusMonitor", "onScreenLock");
                IPlatformPort iPlatformPort2 = IPlatformPort.Instance.get();
                if (iPlatformPort2 != null) {
                    iPlatformPort2.onScreenLock();
                    iPlatformPort2.onPause();
                }
            }
        }
    }

    public static String b(IWebView iWebView) {
        String url = iWebView.getUrl();
        if (url == null || url.isEmpty()) {
            return Integer.toHexString(iWebView.hashCode());
        }
        if (url.length() <= 40) {
            StringBuilder sbB = v.b(url, "@");
            sbB.append(Integer.toHexString(iWebView.hashCode()));
            return sbB.toString();
        }
        return url.substring(0, 40) + "...@" + Integer.toHexString(iWebView.hashCode());
    }

    public final void a(IWebView iWebView) {
        Log.d("WebViewStatusMonitor", "onCreate webview: " + b(iWebView));
        (this.a ? g : f).incrementAndGet();
        int i2 = g.get();
        int i3 = f.get();
        com.uc.webview.base.task.l.b("addHeaderInfo", new com.uc.webview.base.d("wk_exportWebview", String.format(Locale.CHINA, "total:%d, u4:%d, system:%d", Integer.valueOf(i2 + i3), Integer.valueOf(i2), Integer.valueOf(i3))));
        if (this.a) {
            k kVar = k;
            if (kVar.a.getAndSet(true)) {
                return;
            }
            Log.d("WebViewStatusMonitor", "onFirstCreateU4WebViewFinished");
            com.uc.webview.base.task.l.a("fU4Wv", new j(kVar));
        }
    }
}
