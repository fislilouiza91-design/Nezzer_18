package ug0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s90.e.c f70668a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f70669a = new g();
    }

    public static g a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "991663532") ? (g) iSurgeon.surgeon$dispatch("991663532", new Object[0]) : a.f70669a;
    }

    public final f b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-685030985") ? (f) iSurgeon.surgeon$dispatch("-685030985", new Object[]{this}) : this.f70668a;
    }

    public final void c(s90.e.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1910642")) {
            iSurgeon.surgeon$dispatch("-1910642", new Object[]{this, cVar});
        } else {
            this.f70668a = cVar;
        }
    }
}
