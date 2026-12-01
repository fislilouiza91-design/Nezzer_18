package com.aliexpress.common.channel;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f25263b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f25264a;

    public static c b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "42941938")) {
            return (c) iSurgeon.surgeon$dispatch("42941938", new Object[0]);
        }
        AEApp aEApp = com.aidc.immortal.a.f8351a;
        if (aEApp != null) {
            return c(aEApp);
        }
        throw new RuntimeException("you must invoke getInstance(Context context) first");
    }

    public static c c(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-376171594")) {
            return (c) iSurgeon.surgeon$dispatch("-376171594", new Object[]{context});
        }
        if (context == null) {
            throw new NullPointerException("context can not be null");
        }
        if (f25263b == null) {
            synchronized (c.class) {
                try {
                    if (f25263b == null) {
                        c cVar = new c();
                        cVar.f25264a = context.getApplicationContext();
                        f25263b = cVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f25263b;
    }

    public final Context a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1732779788") ? (Context) iSurgeon.surgeon$dispatch("-1732779788", new Object[]{this}) : this.f25264a;
    }
}
