package com.aliexpress.module.traffic;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile b0 f38578e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Application f38579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f38580b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Activity f38582d;

    public static b0 c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1323064484")) {
            return (b0) iSurgeon.surgeon$dispatch("-1323064484", new Object[0]);
        }
        if (f38578e == null) {
            synchronized (b0.class) {
                try {
                    if (f38578e == null) {
                        f38578e = new b0();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f38578e;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-570704416") ? ((Integer) iSurgeon.surgeon$dispatch("-570704416", new Object[]{this})).intValue() : this.f38580b.get();
    }

    public final Context b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1603250207")) {
            return (Context) iSurgeon.surgeon$dispatch("1603250207", new Object[]{this});
        }
        Application application = this.f38579a;
        return application == null ? com.aidc.immortal.a.f8351a : application;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1084039013")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1084039013", new Object[]{this})).booleanValue();
        }
        return this.f38581c > 0;
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-405312760")) {
            iSurgeon.surgeon$dispatch("-405312760", new Object[]{this, str});
        } else {
            if (this.f38582d == null || TextUtils.isEmpty(str)) {
                return;
            }
            Nav.d(this.f38582d).z(str);
        }
    }

    public final void f(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-301490291")) {
            iSurgeon.surgeon$dispatch("-301490291", new Object[]{this, application});
        } else if (this.f38579a == null) {
            this.f38579a = application;
            if (androidx.fragment.app.g0.b(application)) {
                application.registerActivityLifecycleCallbacks(new a0(this));
            }
        }
    }
}
