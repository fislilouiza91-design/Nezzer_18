package com.ahe.android.hybridengine;

import android.view.View;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHERenderPipelineFlow {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f4844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AHEWidgetNode f4845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AHEWidgetNode f4846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AHERuntimeContext f4847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4849g;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AHEPipelineMode {
    }

    public AHEWidgetNode a() {
        throw null;
    }

    public AHEWidgetNode b() {
        throw null;
    }

    public AHEWidgetNode c() {
        throw null;
    }

    public AHEWidgetNode d() {
        throw null;
    }

    public AHEWidgetNode e() {
        throw null;
    }

    public View f() {
        throw null;
    }

    public final void g(int i10, int i11, @Nullable AHERenderOptions aHERenderOptions) {
        AHEWidgetNode aHEWidgetNode;
        AHEWidgetNode aHEWidgetNodeE;
        AHEWidgetNode aHEWidgetNodeD;
        AHEWidgetNode aHEWidgetNodeC;
        AHEWidgetNode aHEWidgetNodeB;
        AHEWidgetNode aHEWidgetNodeA;
        View viewF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-278505830")) {
            iSurgeon.surgeon$dispatch("-278505830", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), aHERenderOptions});
            return;
        }
        if (i10 > i11) {
            return;
        }
        try {
            this.f4843a = i10;
            while (this.f4843a <= i11) {
                if (aHERenderOptions != null && (aHERenderOptions.f() == 1 || aHERenderOptions.f() == 2)) {
                    if (aHERenderOptions.k()) {
                        return;
                    }
                }
                switch (this.f4843a) {
                    case 0:
                    case 1:
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-952482583")) {
                            aHEWidgetNode = (AHEWidgetNode) iSurgeon2.surgeon$dispatch("-952482583", new Object[]{this});
                        } else {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            aHEWidgetNode = InstrumentAPI.support(iSurgeon3, "-232981995") ? (AHEWidgetNode) iSurgeon3.surgeon$dispatch("-232981995", new Object[]{this}) : this.f4845c;
                            this.f4845c = aHEWidgetNode;
                        }
                        if (aHEWidgetNode == null) {
                            return;
                        }
                        break;
                    case 2:
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-1525273708")) {
                            aHEWidgetNodeE = (AHEWidgetNode) iSurgeon4.surgeon$dispatch("-1525273708", new Object[]{this});
                        } else {
                            aHEWidgetNodeE = e();
                            this.f4845c = aHEWidgetNodeE;
                        }
                        if (aHEWidgetNodeE == null) {
                            return;
                        }
                        break;
                    case 3:
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon5, "-1780282679")) {
                            aHEWidgetNodeD = (AHEWidgetNode) iSurgeon5.surgeon$dispatch("-1780282679", new Object[]{this});
                        } else {
                            aHEWidgetNodeD = d();
                            this.f4845c = aHEWidgetNodeD;
                        }
                        if (aHEWidgetNodeD == null) {
                            return;
                        }
                        break;
                    case 4:
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "-1194574811")) {
                            aHEWidgetNodeC = (AHEWidgetNode) iSurgeon6.surgeon$dispatch("-1194574811", new Object[]{this});
                        } else {
                            aHEWidgetNodeC = c();
                            this.f4845c = aHEWidgetNodeC;
                        }
                        if (aHEWidgetNodeC == null) {
                            return;
                        }
                        break;
                    case 5:
                        ISurgeon iSurgeon7 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon7, "-691148317")) {
                            aHEWidgetNodeB = (AHEWidgetNode) iSurgeon7.surgeon$dispatch("-691148317", new Object[]{this});
                        } else {
                            aHEWidgetNodeB = b();
                            this.f4846d = aHEWidgetNodeB;
                        }
                        if (aHEWidgetNodeB == null) {
                            return;
                        }
                        break;
                    case 6:
                        ISurgeon iSurgeon8 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon8, "-1775193302")) {
                            aHEWidgetNodeA = (AHEWidgetNode) iSurgeon8.surgeon$dispatch("-1775193302", new Object[]{this});
                        } else {
                            aHEWidgetNodeA = a();
                            this.f4846d = aHEWidgetNodeA;
                        }
                        if (aHEWidgetNodeA == null) {
                            return;
                        }
                        break;
                    case 7:
                        ISurgeon iSurgeon9 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon9, "-368084555")) {
                            viewF = (View) iSurgeon9.surgeon$dispatch("-368084555", new Object[]{this});
                        } else {
                            viewF = f();
                            this.f4844b = viewF;
                        }
                        if (viewF == null) {
                            return;
                        }
                        break;
                }
                this.f4843a++;
            }
        } catch (Throwable th2) {
            h.a aVar = new h.a("Pipeline", "SIMPLE_PIPELINE_CRASH", 400010);
            aVar.f5163e = n4.a.a(th2);
            AHERuntimeContext aHERuntimeContext = this.f4847e;
            if (aHERuntimeContext == null || aHERuntimeContext.f() == null || this.f4847e.f().f5156c == null) {
                return;
            }
            this.f4847e.f().f5156c.add(aVar);
        }
    }
}
