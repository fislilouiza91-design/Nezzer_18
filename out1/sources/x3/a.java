package x3;

import android.content.Context;
import android.webkit.CookieManager;
import anet.channel.util.ALog;
import anetwork.channel.http.NetworkSdkSetting;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import w3.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f16861a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static CookieManager f16862b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f16863c = true;

    /* JADX INFO: renamed from: x3.a$a, reason: collision with other inner class name */
    public static class RunnableC0227a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            a.a();
        }
    }

    public static synchronized void a() {
        if (f16861a) {
            return;
        }
        boolean z10 = b.f16707a;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            CookieManager cookieManager = CookieManager.getInstance();
            f16862b = cookieManager;
            cookieManager.setAcceptCookie(true);
            ALog.e("anet.CookieManager", "CookieManager setup.", null, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th2) {
            f16863c = false;
            ALog.d("anet.CookieManager", "Cookie Manager setup failed!!!", null, th2, new Object[0]);
        }
        f16861a = true;
    }

    public static synchronized String b(String str) {
        if (!f16861a && NetworkSdkSetting.getContext() != null) {
            NetworkSdkSetting.getContext();
            a();
        }
        String cookie = null;
        if (!f16861a || !f16863c) {
            return null;
        }
        try {
            cookie = f16862b.getCookie(str);
        } catch (Throwable th2) {
            ALog.d("anet.CookieManager", "get cookie failed. url=" + str, null, th2, new Object[0]);
        }
        return cookie;
    }

    public static synchronized void c(String str, String str2) {
        if (!f16861a && NetworkSdkSetting.getContext() != null) {
            NetworkSdkSetting.getContext();
            a();
        }
        if (f16861a && f16863c) {
            try {
                f16862b.setCookie(str, str2);
                f16862b.flush();
            } catch (Throwable th2) {
                ALog.d("anet.CookieManager", "set cookie failed.", null, th2, "url", str, "cookies", str2);
            }
        }
    }

    public static void d(String str, Map<String, List<String>> map) {
        if (str == null || map == null) {
            return;
        }
        try {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null && (key.equalsIgnoreCase("Set-Cookie") || key.equalsIgnoreCase("Set-Cookie2"))) {
                    Iterator<String> it = entry.getValue().iterator();
                    while (it.hasNext()) {
                        c(str, it.next());
                    }
                }
            }
        } catch (Exception e10) {
            ALog.d("anet.CookieManager", "set cookie failed", null, e10, "url", str, "\nheaders", map);
        }
    }

    public static void e(Context context) {
        Boolean boolH = u3.a.h("network_launch_optimize_v2");
        if (boolH == null || !boolH.booleanValue()) {
            a();
        } else {
            t3.b.f(1, new RunnableC0227a());
        }
    }
}
