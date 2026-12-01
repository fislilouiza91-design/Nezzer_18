package com.huawei.hms.push;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f47552c = {"url", "app", "cosa", "rp"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f47553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m f47554b;

    public s(Context context, m mVar) {
        this.f47553a = context;
        this.f47554b = mVar;
    }

    public static boolean a(String str) {
        for (String str2 : f47552c) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    private void b() {
        HMSLog.i("PushSelfShowLog", "run into launchCosaApp");
        try {
            HMSLog.i("PushSelfShowLog", "enter launchExistApp cosa, appPackageName =" + this.f47554b.d() + ",and msg.intentUri is " + this.f47554b.n());
            Intent intentB = d.b(this.f47553a, this.f47554b.d());
            boolean zBooleanValue = false;
            if (this.f47554b.n() != null) {
                try {
                    Intent uri = Intent.parseUri(this.f47554b.n(), 0);
                    uri.setSelector(null);
                    HMSLog.i("PushSelfShowLog", "Intent.parseUri(msg.intentUri, 0), action:" + uri.getAction());
                    zBooleanValue = d.a(this.f47553a, this.f47554b.d(), uri).booleanValue();
                    if (zBooleanValue) {
                        intentB = uri;
                    }
                } catch (Exception e12) {
                    HMSLog.w("PushSelfShowLog", "intentUri error." + e12.toString());
                }
            } else if (this.f47554b.a() != null) {
                Intent intent = new Intent(this.f47554b.a());
                if (d.a(this.f47553a, this.f47554b.d(), intent).booleanValue()) {
                    intentB = intent;
                }
            }
            if (intentB == null) {
                HMSLog.i("PushSelfShowLog", "launchCosaApp,intent == null");
                return;
            }
            intentB.setPackage(this.f47554b.d());
            if (zBooleanValue) {
                intentB.addFlags(268435456);
            } else {
                intentB.setFlags(805437440);
            }
            this.f47553a.startActivity(intentB);
        } catch (Exception e13) {
            HMSLog.e("PushSelfShowLog", "launch Cosa App exception." + e13.toString());
        }
    }

    public void c() {
        m mVar;
        HMSLog.d("PushSelfShowLog", "enter launchNotify()");
        if (this.f47553a == null || (mVar = this.f47554b) == null) {
            HMSLog.d("PushSelfShowLog", "launchNotify  context or msg is null");
            return;
        }
        if ("app".equals(mVar.i())) {
            a();
            return;
        }
        if ("cosa".equals(this.f47554b.i())) {
            b();
            return;
        }
        if ("rp".equals(this.f47554b.i())) {
            HMSLog.w("PushSelfShowLog", this.f47554b.i() + " not support rich message.");
            return;
        }
        if ("url".equals(this.f47554b.i())) {
            HMSLog.w("PushSelfShowLog", this.f47554b.i() + " not support URL.");
            return;
        }
        HMSLog.d("PushSelfShowLog", this.f47554b.i() + " is not exist in hShowType");
    }

    private void a() {
        try {
            HMSLog.i("PushSelfShowLog", "enter launchApp, appPackageName =" + this.f47554b.d());
            if (d.c(this.f47553a, this.f47554b.d())) {
                b();
            }
        } catch (Exception e12) {
            HMSLog.e("PushSelfShowLog", "launchApp error:" + e12.toString());
        }
    }
}
