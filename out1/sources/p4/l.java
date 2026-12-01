package p4;

import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.c1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class l extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RecyclerView f15258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c1 f15260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c1 f15261g;

    public final c1 f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "514146438") ? (c1) iSurgeon.surgeon$dispatch("514146438", new Object[]{this}) : this.f15260f;
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1676024323") ? ((Integer) iSurgeon.surgeon$dispatch("1676024323", new Object[]{this})).intValue() : this.f15259e;
    }

    public final RecyclerView h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1822280840") ? (RecyclerView) iSurgeon.surgeon$dispatch("-1822280840", new Object[]{this}) : this.f15258d;
    }

    public final c1 i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1127185573") ? (c1) iSurgeon.surgeon$dispatch("1127185573", new Object[]{this}) : this.f15261g;
    }

    public final void j(c1 c1Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-370704972")) {
            iSurgeon.surgeon$dispatch("-370704972", new Object[]{this, c1Var});
        } else {
            this.f15260f = c1Var;
        }
    }

    public final void k(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1354559897")) {
            iSurgeon.surgeon$dispatch("-1354559897", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f15259e = i10;
        }
    }

    public final void l(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1353636376")) {
            iSurgeon.surgeon$dispatch("-1353636376", new Object[]{this, Integer.valueOf(i10)});
        }
    }

    public final void m(RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1769462958")) {
            iSurgeon.surgeon$dispatch("-1769462958", new Object[]{this, recyclerView});
        } else {
            this.f15258d = recyclerView;
        }
    }

    public final void n(c1 c1Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "185159437")) {
            iSurgeon.surgeon$dispatch("185159437", new Object[]{this, c1Var});
        } else {
            this.f15261g = c1Var;
        }
    }
}
