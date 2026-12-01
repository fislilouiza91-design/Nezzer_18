package com.huawei.hms.hatool;

import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class e0 {
    public static e0 c;
    public String a;
    public String b;

    public static e0 f() {
        if (c == null) {
            g();
        }
        return c;
    }

    public static synchronized void g() {
        if (c == null) {
            c = new e0();
        }
    }

    public String a() {
        if (TextUtils.isEmpty(this.a)) {
            this.a = c();
        }
        return this.a;
    }

    public final String b(String str) {
        return e() ? zl1.f.d("analytics_keystore", str) : d.b(str, d());
    }

    public final String c() {
        String strA = h0.a(b.i(), "Privacy_MY", "PrivacyData", "");
        if (!TextUtils.isEmpty(strA)) {
            return a(strA);
        }
        String strB = am1.c.b(16);
        c(b(strB));
        return strB;
    }

    public final String d() {
        if (TextUtils.isEmpty(this.b)) {
            this.b = new d0().a();
        }
        return this.b;
    }

    public final boolean e() {
        return Build.VERSION.SDK_INT >= 23;
    }

    public final String a(String str) {
        String strB = e() ? zl1.f.b("analytics_keystore", str) : "";
        if (!TextUtils.isEmpty(strB)) {
            return strB;
        }
        z.c("hmsSdk", "deCrypt work key first");
        String strA = d.a(str, d());
        if (!TextUtils.isEmpty(strA)) {
            if (e()) {
                c(b(strA));
                d0.d();
            }
            return strA;
        }
        String strB2 = am1.c.b(16);
        c(b(strB2));
        if (e()) {
            d0.d();
        }
        return strB2;
    }

    public void b() {
        String strB = am1.c.b(16);
        if (c(b(strB))) {
            this.a = strB;
        }
    }

    public final boolean c(String str) {
        z.c("hmsSdk", "refresh sp aes key");
        if (TextUtils.isEmpty(str)) {
            z.c("hmsSdk", "refreshLocalKey(): encrypted key is empty");
            return false;
        }
        h0.b(b.i(), "Privacy_MY", "PrivacyData", str);
        h0.b(b.i(), "Privacy_MY", "flashKeyTime", System.currentTimeMillis());
        return true;
    }
}
