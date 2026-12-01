package com.aliexpress.service.utils;

import android.webkit.CookieManager;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f39288a = 0;

    public static void a() {
        try {
            CookieManager.getInstance().removeAllCookies(null);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public static boolean b() {
        String cookie;
        boolean z12 = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        CookieManager cookieManager = CookieManager.getInstance();
        if (cookieManager == null || (cookie = cookieManager.getCookie(".aliexpress.com")) == null || "".equals(cookie)) {
            z12 = false;
        } else {
            for (String str : cookie.split(FixedSizeBlockingDeque.SEPERATOR_1)) {
                String strTrim = str.trim();
                if (strTrim.startsWith("xman_us_t")) {
                    if (!strTrim.contains("sign=y")) {
                        break;
                    }
                }
            }
            z12 = false;
        }
        l.e("d", a50.a.d(sf.g.a("hasAliexpressLoginCookies flag: ", " need: ", z12), System.currentTimeMillis() - jCurrentTimeMillis, "ms"), new Object[0]);
        return z12;
    }
}
