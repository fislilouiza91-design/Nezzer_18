package com.ahe.android.hybridengine.widget;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5834d;

    public final m a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1384175069")) {
            return (m) iSurgeon.surgeon$dispatch("-1384175069", new Object[]{this, Boolean.TRUE});
        }
        m mVar = new m();
        mVar.f5831a = this.f5831a;
        mVar.f5832b = this.f5832b;
        mVar.f5833c = this.f5833c;
        mVar.f5834d = this.f5834d;
        return mVar;
    }
}
