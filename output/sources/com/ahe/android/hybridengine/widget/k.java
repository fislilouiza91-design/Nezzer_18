package com.ahe.android.hybridengine.widget;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f7919a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7924f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f7927i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HashMap<String, Integer> f7928j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7920b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7921c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7922d = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7925g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7926h = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7929k = false;

    public final k a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-447311099")) {
            return (k) iSurgeon.surgeon$dispatch("-447311099", new Object[]{this, Boolean.TRUE});
        }
        k kVar = new k();
        kVar.f7919a = this.f7919a;
        kVar.f7920b = this.f7920b;
        kVar.f7921c = this.f7921c;
        kVar.f7922d = this.f7922d;
        kVar.f7923e = this.f7923e;
        kVar.f7924f = this.f7924f;
        kVar.f7925g = this.f7925g;
        kVar.f7926h = this.f7926h;
        kVar.f7927i = this.f7927i;
        kVar.f7928j = this.f7928j;
        kVar.f7929k = this.f7929k;
        return kVar;
    }
}
