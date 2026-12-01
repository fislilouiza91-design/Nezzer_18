package km0;

import android.util.SparseArray;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.cart.anc.biz.p;
import com.aliexpress.module.cart.widget.java.com.qw.curtain.lib.HollowView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f57854b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p f57856d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f57855c = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseArray<km0.a> f57853a = new SparseArray<>();

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseArray<km0.a> f57857a = new SparseArray<>();

        public final c a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1188771946")) {
                return (c) iSurgeon.surgeon$dispatch("1188771946", new Object[]{this});
            }
            c cVar = new c();
            cVar.f57853a = this.f57857a;
            return cVar;
        }

        public final void b(int i12, km0.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "556933018")) {
            } else {
                this.f57857a.append(i12, aVar);
            }
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1104644556")) {
            iSurgeon.surgeon$dispatch("-1104644556", new Object[]{this});
            return;
        }
        e eVar = this.f57854b;
        if (eVar != null) {
            eVar.G2();
        }
        p pVar = this.f57856d;
        if (pVar != null) {
            pVar.a();
        }
    }

    public final void b() {
        km0.a aVarValueAt;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1857366323")) {
            iSurgeon.surgeon$dispatch("-1857366323", new Object[]{this});
            return;
        }
        int iIndexOfKey = this.f57853a.indexOfKey(this.f57855c) + 1;
        SparseArray<km0.a> sparseArray = this.f57853a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-493213460")) {
            aVarValueAt = (km0.a) iSurgeon2.surgeon$dispatch("-493213460", new Object[]{this, sparseArray, Integer.valueOf(iIndexOfKey)});
        } else {
            try {
                aVarValueAt = sparseArray.valueAt(iIndexOfKey);
            } catch (Exception unused) {
                aVarValueAt = null;
            }
        }
        if (aVarValueAt == null) {
            a();
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1449410632")) {
            iSurgeon3.surgeon$dispatch("1449410632", new Object[]{this, aVarValueAt, Integer.valueOf(iIndexOfKey)});
            return;
        }
        d(aVarValueAt);
        this.f57854b.L2();
        int iKeyAt = this.f57853a.keyAt(iIndexOfKey);
        this.f57855c = iKeyAt;
        p pVar = this.f57856d;
        if (pVar != null) {
            pVar.b(iKeyAt, this);
        }
    }

    public final void c(p pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-409587486")) {
            iSurgeon.surgeon$dispatch("-409587486", new Object[]{this, pVar});
            return;
        }
        this.f57856d = pVar;
        if (this.f57853a.size() == 0) {
            return;
        }
        km0.a aVarValueAt = this.f57853a.valueAt(0);
        this.f57855c = this.f57853a.keyAt(0);
        if (aVarValueAt.f57846a.f57849c.size() == 0) {
            return;
        }
        View view = aVarValueAt.f57846a.f57849c.valueAt(0).f29680a;
        if (view.getWidth() == 0) {
            view.post(new b(this, pVar));
            return;
        }
        this.f57854b = new e();
        d(aVarValueAt);
        this.f57854b.K2();
        pVar.b(this.f57855c, this);
    }

    public final void d(km0.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1027411896")) {
            iSurgeon.surgeon$dispatch("-1027411896", new Object[]{this, aVar});
            return;
        }
        km0.a.C0686a c0686a = aVar.f57846a;
        HollowView hollowView = new HollowView(c0686a.f57847a);
        hollowView.setCurtainColor(-1442840576);
        hollowView.setHollowInfo(c0686a.f57849c);
        this.f57854b.I2(hollowView);
        this.f57854b.setCancelable(true);
        this.f57854b.H2(c0686a.f57850d);
        this.f57854b.J2(c0686a);
    }
}
