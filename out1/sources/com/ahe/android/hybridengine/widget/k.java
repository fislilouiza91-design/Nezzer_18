package com.ahe.android.hybridengine.widget;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f5816a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5821f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f5824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HashMap<String, Integer> f5825j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5817b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5818c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5819d = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5822g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5823h = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5826k = false;

    public final k a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-447311099")) {
            return (k) iSurgeon.surgeon$dispatch("-447311099", new Object[]{this, Boolean.TRUE});
        }
        k kVar = new k();
        kVar.f5816a = this.f5816a;
        kVar.f5817b = this.f5817b;
        kVar.f5818c = this.f5818c;
        kVar.f5819d = this.f5819d;
        kVar.f5820e = this.f5820e;
        kVar.f5821f = this.f5821f;
        kVar.f5822g = this.f5822g;
        kVar.f5823h = this.f5823h;
        kVar.f5824i = this.f5824i;
        kVar.f5825j = this.f5825j;
        kVar.f5826k = this.f5826k;
        return kVar;
    }
}
