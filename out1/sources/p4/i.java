package p4;

import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15255g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f15256h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AHEWidgetNode f15257i;

    public final void f(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-807178964")) {
            iSurgeon.surgeon$dispatch("-807178964", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f15253e = i10;
        }
    }

    public final void g(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-806255443")) {
            iSurgeon.surgeon$dispatch("-806255443", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f15252d = i10;
        }
    }

    public final void h(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1423832523")) {
            iSurgeon.surgeon$dispatch("-1423832523", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f15255g = i10;
        }
    }

    public final void i(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1422909002")) {
            iSurgeon.surgeon$dispatch("-1422909002", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f15254f = i10;
        }
    }

    public final void j(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-813583537")) {
            iSurgeon.surgeon$dispatch("-813583537", new Object[]{this, aHEWidgetNode});
        } else {
            this.f15257i = aHEWidgetNode;
        }
    }

    public final void k(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-773818405")) {
            iSurgeon.surgeon$dispatch("-773818405", new Object[]{this, str});
        } else {
            this.f15256h = str;
        }
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1409295013")) {
            return (String) iSurgeon.surgeon$dispatch("-1409295013", new Object[]{this});
        }
        return "AHERecyclerEvent{, deltaY=" + this.f15252d + ", deltaX=" + this.f15253e + ", offsetY=" + this.f15254f + ", offsetX=" + this.f15255g + ", userId='" + this.f15256h + "', selfWidget=" + this.f15257i + '}';
    }
}
