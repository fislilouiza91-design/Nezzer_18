package qi;

import android.content.Context;
import android.graphics.Canvas;
import com.alibaba.felin.core.countdown.RichFloorCountDownView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f15511m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b f15512n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f15513o;

    @Override // qi.b
    public final void b(RichFloorCountDownView richFloorCountDownView, Canvas canvas, ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1656264237")) {
            iSurgeon.surgeon$dispatch("1656264237", new Object[]{this, richFloorCountDownView, canvas, arrayList});
            return;
        }
        if (arrayList.size() == 5) {
            this.f15513o = true;
            this.f15512n.b(richFloorCountDownView, canvas, arrayList);
        } else if (arrayList.size() == 3) {
            if (this.f15513o) {
                richFloorCountDownView.requestLayout();
                this.f15513o = false;
            }
            this.f15511m.b(richFloorCountDownView, canvas, arrayList);
            richFloorCountDownView.invalidate();
        }
    }

    @Override // qi.b
    public final int c(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1749699472")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1749699472", new Object[]{this, arrayList})).intValue();
        }
        if (arrayList.size() == 5) {
            return this.f15512n.c(arrayList);
        }
        if (arrayList.size() == 3) {
            return this.f15511m.c(arrayList);
        }
        return 0;
    }

    @Override // qi.a, qi.b
    public final int d(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-936627243")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-936627243", new Object[]{this, arrayList})).intValue();
        }
        if (arrayList.size() == 5) {
            return this.f15512n.d(arrayList);
        }
        return arrayList.size() == 3 ? this.f15511m.d(arrayList) : this.f15511m.d(arrayList);
    }

    @Override // qi.a
    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1142025972")) {
            iSurgeon.surgeon$dispatch("-1142025972", new Object[]{this});
            return;
        }
        if (this.f15488j > 0) {
            this.f15512n = c.a(this.f15481c, this.f15480b).l(1).j(this.f15479a).g(this.f15487i).h(this.f15488j).f(this.f15486h).e(this.f15485g).i(this.f15484f).b();
        } else {
            this.f15512n = c.a(this.f15481c, this.f15480b).l(1).j(this.f15479a).g(this.f15487i).f(this.f15486h).e(this.f15485g).i(this.f15484f).b();
        }
        this.f15511m = c.a(this.f15481c, this.f15480b).l(0).j(this.f15479a).e(this.f15485g).i(this.f15484f).b();
    }

    @Override // qi.a
    public final void i(Context context, long j10, ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "813541211")) {
            iSurgeon.surgeon$dispatch("813541211", new Object[]{this, context, Long.valueOf(j10), arrayList});
        } else if (j10 >= 86400000) {
            this.f15512n.a(context, j10, arrayList);
        } else {
            this.f15511m.a(context, j10, arrayList);
        }
    }

    @Override // qi.a
    public final void k(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "185782967")) {
            iSurgeon.surgeon$dispatch("185782967", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        super.k(i10);
        b bVar = this.f15511m;
        if (bVar instanceof a) {
            ((a) bVar).k(i10);
        }
        b bVar2 = this.f15512n;
        if (bVar2 instanceof a) {
            ((a) bVar2).k(i10);
        }
    }

    @Override // qi.a
    public final void l(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1336702072")) {
            iSurgeon.surgeon$dispatch("1336702072", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        super.l(i10);
        b bVar = this.f15512n;
        if (bVar instanceof a) {
            ((a) bVar).l(i10);
        }
    }

    @Override // qi.a
    public final void m(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "744681241")) {
            iSurgeon.surgeon$dispatch("744681241", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        super.m(i10);
        b bVar = this.f15512n;
        if (bVar instanceof a) {
            ((a) bVar).m(i10);
        }
    }

    @Override // qi.a
    public final void n(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1775622567")) {
            iSurgeon.surgeon$dispatch("1775622567", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        super.n(i10);
        b bVar = this.f15512n;
        if (bVar instanceof a) {
            ((a) bVar).n(i10);
        }
    }

    @Override // qi.a
    public final void o(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1571124784")) {
            iSurgeon.surgeon$dispatch("-1571124784", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        super.o(i10);
        b bVar = this.f15511m;
        if (bVar instanceof a) {
            ((a) bVar).o(i10);
        }
        b bVar2 = this.f15512n;
        if (bVar2 instanceof a) {
            ((a) bVar2).o(i10);
        }
    }

    @Override // qi.a
    public final void p(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-521378795")) {
            iSurgeon.surgeon$dispatch("-521378795", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        super.p(z10);
        b bVar = this.f15511m;
        if (bVar instanceof a) {
            ((a) bVar).p(z10);
        }
        b bVar2 = this.f15512n;
        if (bVar2 instanceof a) {
            ((a) bVar2).p(z10);
        }
    }
}
