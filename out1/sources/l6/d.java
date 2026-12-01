package l6;

import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView f14571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AHERecyclerLayout.f f14572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AHERecyclerLayout.e f14573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AHERecyclerLayout.g f14574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f14575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AHERecyclerLayout.h f14576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f14577g = 500;

    public class a implements m6.e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f14578a;

        public a(float f10) {
            this.f14578a = f10;
        }

        @Override // m6.e
        public final float a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1185380964") ? ((Float) iSurgeon.surgeon$dispatch("-1185380964", new Object[]{this})).floatValue() : this.f14578a;
        }
    }

    public d(RecyclerView recyclerView, AHERecyclerLayout.g gVar) {
        this.f14571a = recyclerView;
        this.f14574d = gVar;
    }

    public final c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1464890735") ? (c) iSurgeon.surgeon$dispatch("1464890735", new Object[]{this}) : new c(this.f14571a, this);
    }

    public final d b(AHERecyclerLayout.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1742081204")) {
            return (d) iSurgeon.surgeon$dispatch("1742081204", new Object[]{this, fVar});
        }
        this.f14572b = fVar;
        return this;
    }

    public final d c(AHERecyclerLayout.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1762210646")) {
            return (d) iSurgeon.surgeon$dispatch("1762210646", new Object[]{this, hVar});
        }
        this.f14576f = hVar;
        return this;
    }

    public final d d(AHERecyclerLayout.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-227916612")) {
            return (d) iSurgeon.surgeon$dispatch("-227916612", new Object[]{this, eVar});
        }
        this.f14573c = eVar;
        return this;
    }

    public final long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1892741133") ? ((Long) iSurgeon.surgeon$dispatch("-1892741133", new Object[]{this})).longValue() : this.f14577g;
    }

    public final m6.b f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "192491991") ? (m6.b) iSurgeon.surgeon$dispatch("192491991", new Object[]{this}) : this.f14572b;
    }

    public final m6.a g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "927315579") ? (m6.a) iSurgeon.surgeon$dispatch("927315579", new Object[]{this}) : this.f14574d;
    }

    public final m6.c h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "577263319") ? (m6.c) iSurgeon.surgeon$dispatch("577263319", new Object[]{this}) : this.f14573c;
    }

    public final m6.d i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-570885641") ? (m6.d) iSurgeon.surgeon$dispatch("-570885641", new Object[]{this}) : this.f14576f;
    }

    public final m6.e j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1173624720") ? (m6.e) iSurgeon.surgeon$dispatch("1173624720", new Object[]{this}) : this.f14575e;
    }

    public final d k(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-663018093")) {
            return (d) iSurgeon.surgeon$dispatch("-663018093", new Object[]{this, Float.valueOf(f10)});
        }
        this.f14575e = new a(f10);
        return this;
    }

    public final d l(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "232724944")) {
            return (d) iSurgeon.surgeon$dispatch("232724944", new Object[]{this, Long.valueOf(j10)});
        }
        this.f14577g = j10;
        return this;
    }
}
