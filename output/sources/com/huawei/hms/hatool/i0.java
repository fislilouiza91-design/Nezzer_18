package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.taobao.orange.OConstant;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static i0 f47218b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f47219a;

    static {
        new HashMap();
    }

    public static i0 a() {
        return b();
    }

    public static synchronized i0 b() {
        try {
            if (f47218b == null) {
                f47218b = new i0();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f47218b;
    }

    public void a(Context context) {
        this.f47219a = context;
        b(context);
        i.c().b().h(f.a());
    }

    public final void b(Context context) {
        String strD = f.d(context);
        b.a(strD);
        if (!x0.b().a()) {
            z.c("hmsSdk", "userManager.isUserUnlocked() == false");
            return;
        }
        String strA = h0.a(context, "global_v2", OConstant.CANDIDATE_APPVER, "");
        h0.b(context, "global_v2", OConstant.CANDIDATE_APPVER, strD);
        b.b(strA);
        if (TextUtils.isEmpty(strA)) {
            z.c("hmsSdk", "app ver is first save!");
        } else {
            if (strA.equals(strD)) {
                return;
            }
            z.c("hmsSdk", "the appVers are different!");
            a().a("", "alltype", strA);
        }
    }

    public void a(String str, int i12) {
        if (this.f47219a == null) {
            z.e("hmsSdk", "onReport() null context or SDK was not init.");
        } else {
            z.c("hmsSdk", "onReport: Before calling runtaskhandler()");
            a(str, v0.a(i12), b.g());
        }
    }

    public void a(String str, int i12, String str2, JSONObject jSONObject) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (2 == i12) {
            jCurrentTimeMillis = v0.a("yyyy-MM-dd", jCurrentTimeMillis);
        }
        p0.c().a(new k0(str2, jSONObject, str, v0.a(i12), jCurrentTimeMillis));
    }

    public void a(String str, int i12, String str2, JSONObject jSONObject, long j12) {
        new x(str, v0.a(i12), str2, jSONObject.toString(), j12).a();
    }

    public void a(String str, String str2) {
        if (!c.a(str, str2)) {
            z.c("hmsSdk", "auto report is closed tag:" + str);
            return;
        }
        long j12 = c.j(str, str2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - j12 <= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            z.f("hmsSdk", "autoReport timeout. interval < 30s ");
            return;
        }
        z.a("hmsSdk", "begin to call onReport!");
        c.a(str, str2, jCurrentTimeMillis);
        a(str, str2, b.g());
    }

    public void a(String str, String str2, String str3) {
        Context context = this.f47219a;
        if (context == null) {
            z.e("hmsSdk", "onReport() null context or SDK was not init.");
            return;
        }
        String strA = h.a(context);
        if (c.e(str, str2) && !"WIFI".equals(strA)) {
            z.c("hmsSdk", "strNetworkType is :" + strA);
        } else if (TextUtils.isEmpty(strA) || "2G".equals(strA)) {
            z.e("hmsSdk", "The network is bad.");
        } else {
            p0.c().a(new l0(str, str2, str3));
        }
    }
}
