package com.aliexpress.module.launcher.biz.task;

import android.app.Application;
import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f32172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f32173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f32174d;

    public /* synthetic */ e(int i12, Object obj, Object obj2, Object obj3) {
        this.f32171a = i12;
        this.f32173c = obj;
        this.f32174d = obj2;
        this.f32172b = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f32171a) {
            case 0:
                InitDaiTask.m90initAIModuleAsync$lambda3((InitDaiTask) this.f32173c, (Application) this.f32174d, (Context) this.f32172b);
                break;
            case 1:
                String str = (String) this.f32173c;
                Context context = (Context) this.f32172b;
                String str2 = (String) this.f32174d;
                com.facebook.internal.n.f42622a.getClass();
                JSONObject jSONObjectA = com.facebook.internal.n.a();
                if (jSONObjectA.length() != 0) {
                    com.facebook.internal.n.d(str, jSONObjectA);
                    context.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(str2, jSONObjectA.toString()).apply();
                    com.facebook.internal.n.f42626e = Long.valueOf(System.currentTimeMillis());
                }
                com.facebook.internal.n.e();
                com.facebook.internal.n.f42623b.set(false);
                break;
            default:
                com.google.firebase.concurrent.k kVar = (com.google.firebase.concurrent.k) this.f32173c;
                kVar.f46458a.execute(new com.aliexpress.module.global.payment.c((Runnable) this.f32174d, (com.google.firebase.concurrent.l.a) this.f32172b, 1));
                break;
        }
    }

    public /* synthetic */ e(Context context, String str, String str2) {
        this.f32171a = 1;
        this.f32173c = str;
        this.f32172b = context;
        this.f32174d = str2;
    }
}
