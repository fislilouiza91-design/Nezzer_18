package com.ahe.android.hybridengine;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f5291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ byte[] f5292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f5293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AHETemplateItem f5295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o0 f5296f;

    public n0(o0 o0Var, String str, byte[] bArr, AtomicInteger atomicInteger, int i10, AHETemplateItem aHETemplateItem) {
        this.f5296f = o0Var;
        this.f5291a = str;
        this.f5292b = bArr;
        this.f5293c = atomicInteger;
        this.f5294d = i10;
        this.f5295e = aHETemplateItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1212414528")) {
            iSurgeon.surgeon$dispatch("1212414528", new Object[]{this});
        } else if (p5.b.d().h(this.f5291a, this.f5292b) && this.f5293c.incrementAndGet() == this.f5294d) {
            m5.d.b().d(this.f5295e, this.f5296f.f5298b.f4913b);
        }
    }
}
