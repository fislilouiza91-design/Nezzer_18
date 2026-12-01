package com.ahe.android.hybridengine;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f5252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ byte[] f5253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f5254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AHETemplateItem f5256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0.b f5257f;

    public m0(l0.b bVar, String str, byte[] bArr, AtomicInteger atomicInteger, int i10, AHETemplateItem aHETemplateItem) {
        this.f5257f = bVar;
        this.f5252a = str;
        this.f5253b = bArr;
        this.f5254c = atomicInteger;
        this.f5255d = i10;
        this.f5256e = aHETemplateItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1285601409")) {
            iSurgeon.surgeon$dispatch("-1285601409", new Object[]{this});
        } else if (p5.b.d().h(this.f5252a, this.f5253b) && this.f5254c.incrementAndGet() == this.f5255d) {
            m5.d.b().d(this.f5256e, l0.this.f4913b);
        }
    }
}
