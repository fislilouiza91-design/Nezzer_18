package b61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.Pack;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d.c f5628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f5629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Pack<String> f5632f;

    public final void a(b bVar, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1905488786")) {
        } else {
            this.f5629c = bVar;
            this.f5630d = z12;
        }
    }

    public final void b(Pack pack) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2045415915")) {
        } else {
            this.f5632f = pack;
        }
    }

    public final void c(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1480223100")) {
        } else {
            this.f5631e = z12;
        }
    }
}
