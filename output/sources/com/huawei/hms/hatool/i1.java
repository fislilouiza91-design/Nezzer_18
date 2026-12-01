package com.huawei.hms.hatool;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static i1 f47220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f47221c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f47222a;

    public static i1 a() {
        if (f47220b == null) {
            b();
        }
        return f47220b;
    }

    public static synchronized void b() {
        if (f47220b == null) {
            f47220b = new i1();
        }
    }

    public void a(Context context) {
        synchronized (f47221c) {
            try {
                if (this.f47222a != null) {
                    z.f("hmsSdk", "DataManager already initialized.");
                    return;
                }
                this.f47222a = context;
                i.c().b().a(this.f47222a);
                i.c().b().j(context.getPackageName());
                a1.a().a(context);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void a(String str) {
        z.c("hmsSdk", "HiAnalyticsDataManager.setAppid(String appid) is execute.");
        Context context = this.f47222a;
        if (context == null) {
            z.e("hmsSdk", "sdk is not init");
        } else {
            i.c().b().i(t0.a("appID", str, "[a-zA-Z0-9_][a-zA-Z0-9. _-]{0,255}", context.getPackageName()));
        }
    }
}
