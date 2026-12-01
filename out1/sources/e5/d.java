package e5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class d implements h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f13039a;

    public d(c cVar) {
        this.f13039a = cVar;
    }

    public void a(long j10, h5.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "140936659")) {
            iSurgeon.surgeon$dispatch("140936659", new Object[]{this, Long.valueOf(j10), aVar});
        }
    }

    public void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1334448171")) {
            iSurgeon.surgeon$dispatch("-1334448171", new Object[]{this});
        }
    }

    public boolean c(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1093540302")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1093540302", new Object[]{this, cVar})).booleanValue();
        }
        return false;
    }
}
