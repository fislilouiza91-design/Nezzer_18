package com.aliexpress.sky.user.manager;

import android.app.Application;
import com.ahe.jscore.sdk.AHEConfig;
import com.ahe.jscore.sdk.AHEEnvironment;
import com.alibaba.sky.auth.user.pojo.SendEmailVerificationCodeResult;
import com.taobao.metrickit.event.config.ConfigEventSource;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39417c;

    public /* synthetic */ q(Object obj, Object obj2, int i12) {
        this.f39415a = i12;
        this.f39416b = obj;
        this.f39417c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f39415a) {
            case 0:
                r.s((m61.i) this.f39416b, (SendEmailVerificationCodeResult) this.f39417c);
                break;
            case 1:
                AHEEnvironment.init(((Application) this.f39416b).getApplicationContext(), (AHEConfig) this.f39417c);
                break;
            default:
                ((ConfigEventSource) this.f39416b).lambda$null$15((Map) this.f39417c);
                break;
        }
    }
}
