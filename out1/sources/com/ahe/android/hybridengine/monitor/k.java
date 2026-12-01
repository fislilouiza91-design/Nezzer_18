package com.ahe.android.hybridengine.monitor;

import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static k f5287a;

    @NonNull
    public static k c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-478504393")) {
            return (k) iSurgeon.surgeon$dispatch("-478504393", new Object[0]);
        }
        if (f5287a == null) {
            synchronized (k.class) {
                try {
                    if (f5287a == null) {
                        f5287a = new k();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f5287a;
    }

    public final void a(@NonNull com.ahe.android.hybridengine.h hVar, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1641760098")) {
            iSurgeon.surgeon$dispatch("-1641760098", new Object[]{this, hVar, Boolean.valueOf(z10)});
        }
    }

    public final void b(int i10, String str, String str2, String str3, AHETemplateItem aHETemplateItem, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-230035172")) {
            iSurgeon.surgeon$dispatch("-230035172", new Object[]{this, Integer.valueOf(i10), str, str2, str3, aHETemplateItem, Double.valueOf(d10)});
        }
    }

    public final void d(g gVar, h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1046705245")) {
            iSurgeon.surgeon$dispatch("1046705245", new Object[]{this, gVar, hVar});
        }
    }

    public final void e(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1954749386")) {
            iSurgeon.surgeon$dispatch("1954749386", new Object[]{this, gVar});
        }
    }
}
