package com.ahe.android.hybridengine.widget;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7937d;

    public final m a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1384175069")) {
            return (m) iSurgeon.surgeon$dispatch("-1384175069", new Object[]{this, Boolean.TRUE});
        }
        m mVar = new m();
        mVar.f7934a = this.f7934a;
        mVar.f7935b = this.f7935b;
        mVar.f7936c = this.f7936c;
        mVar.f7937d = this.f7937d;
        return mVar;
    }
}
