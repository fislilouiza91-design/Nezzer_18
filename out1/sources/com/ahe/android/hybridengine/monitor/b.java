package com.ahe.android.hybridengine.monitor;

import com.ahe.android.hybridengine.AHEngine;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends s5.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f5267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f5268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashMap f5269c;

    public b(String str, String str2, HashMap map) {
        this.f5267a = str;
        this.f5268b = str2;
        this.f5269c = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1927939032")) {
            iSurgeon.surgeon$dispatch("1927939032", new Object[]{this});
        } else {
            if (!AHEAppMonitor.d() || AHEngine.y()) {
                return;
            }
            AHEAppMonitor.a(this.f5267a, "PreRender", this.f5268b, null, this.f5269c);
        }
    }
}
