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

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static d f49417i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f49420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f49421b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f49422c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Handler f49412d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final LinkedHashSet f49413e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicInteger f49414f = new AtomicInteger();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicInteger f49415g = new AtomicInteger();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f49416h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i f49418j = new i();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k f49419k = new k();

    public m(Context context, IWebView iWebView) {
        boolean z12 = iWebView.getExtension() != null;
        this.f49420a = z12;
        if (z12 && f49417i == null) {
            d dVar = new d(context);
            f49417i = dVar;
            dVar.f49396b = new l(context);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            dVar.f49395a.registerReceiver(dVar, intentFilter);
            try {
                if (((Boolean) d.f49394c.invoke((PowerManager) dVar.f49395a.getSystemService("power"), null)).booleanValue()) {
                    l lVar = dVar.f49396b;
                    if (lVar != null) {
                        Log.d("WebViewStatusMonitor", "onScreenOn");
                        if (((KeyguardManager) lVar.f49411a.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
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
            if (dVar.f49396b != null) {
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
        (this.f49420a ? f49415g : f49414f).incrementAndGet();
        int i12 = f49415g.get();
        int i13 = f49414f.get();
        com.uc.webview.base.task.l.b("addHeaderInfo", new com.uc.webview.base.d("wk_exportWebview", String.format(Locale.CHINA, "total:%d, u4:%d, system:%d", Integer.valueOf(i12 + i13), Integer.valueOf(i12), Integer.valueOf(i13))));
        if (this.f49420a) {
            k kVar = f49419k;
            if (kVar.f49410a.getAndSet(true)) {
                return;
            }
            Log.d("WebViewStatusMonitor", "onFirstCreateU4WebViewFinished");
            com.uc.webview.base.task.l.a("fU4Wv", new j(kVar));
        }
    }
}
