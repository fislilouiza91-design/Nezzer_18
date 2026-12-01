package hc;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanParam2Result;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ec.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f54539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public GdmOceanParam2Result.Head f54540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public GdmBaseException f54541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f54542d;

    public final GdmBaseException a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-990746492") ? (GdmBaseException) iSurgeon.surgeon$dispatch("-990746492", new Object[]{this}) : this.f54541c;
    }

    public final l b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1657040822") ? (l) iSurgeon.surgeon$dispatch("1657040822", new Object[]{this}) : this.f54542d;
    }

    public final Object c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-930877897") ? iSurgeon.surgeon$dispatch("-930877897", new Object[]{this}) : this.f54539a;
    }

    public final GdmOceanParam2Result.Head d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2049153743") ? (GdmOceanParam2Result.Head) iSurgeon.surgeon$dispatch("2049153743", new Object[]{this}) : this.f54540b;
    }

    public final void e(GdmBaseException gdmBaseException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "935163608")) {
            iSurgeon.surgeon$dispatch("935163608", new Object[]{this, gdmBaseException});
        } else {
            this.f54541c = gdmBaseException;
        }
    }

    public final void f(l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "570715826")) {
            iSurgeon.surgeon$dispatch("570715826", new Object[]{this, lVar});
        } else {
            this.f54542d = lVar;
        }
    }

    public final void g(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1729427435")) {
            iSurgeon.surgeon$dispatch("1729427435", new Object[]{this, obj});
        } else {
            this.f54539a = obj;
        }
    }

    public final void h(GdmOceanParam2Result.Head head) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1016476855")) {
            iSurgeon.surgeon$dispatch("-1016476855", new Object[]{this, head});
        } else {
            this.f54540b = head;
        }
    }
}
