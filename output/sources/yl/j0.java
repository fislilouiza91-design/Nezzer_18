package yl;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f74407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i0.a f74408c;

    public j0(i0.a aVar, int i12, String str) {
        this.f74408c = aVar;
        this.f74406a = i12;
        this.f74407b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "84836336")) {
            iSurgeon.surgeon$dispatch("84836336", new Object[]{this});
        } else {
            i0.this.f74395c.onFailed(this.f74406a, this.f74407b);
        }
    }
}
