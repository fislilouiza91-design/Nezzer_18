package com.aliexpress.common.channel;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.BaseInitApplication;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static c b;
    public Context a;

    public static c b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "42941938")) {
            return (c) iSurgeon.surgeon$dispatch("42941938", new Object[0]);
        }
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        if (baseInitApplication != null) {
            return c(baseInitApplication);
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
        if (b == null) {
            synchronized (c.class) {
                try {
                    if (b == null) {
                        c cVar = new c();
                        cVar.a = context.getApplicationContext();
                        b = cVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public final Context a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1732779788") ? (Context) iSurgeon.surgeon$dispatch("-1732779788", new Object[]{this}) : this.a;
    }
}
