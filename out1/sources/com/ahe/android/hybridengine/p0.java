package com.ahe.android.hybridengine;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f5302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ byte[] f5303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f5304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AHETemplateItem f5306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0.c f5307f;

    public p0(l0.c cVar, String str, byte[] bArr, AtomicInteger atomicInteger, int i10, AHETemplateItem aHETemplateItem) {
        this.f5307f = cVar;
        this.f5302a = str;
        this.f5303b = bArr;
        this.f5304c = atomicInteger;
        this.f5305d = i10;
        this.f5306e = aHETemplateItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-584536831")) {
            iSurgeon.surgeon$dispatch("-584536831", new Object[]{this});
        } else if (p5.b.d().h(this.f5302a, this.f5303b) && this.f5304c.incrementAndGet() == this.f5305d) {
            m5.d.b().d(this.f5306e, l0.this.f4913b);
        }
    }
}
