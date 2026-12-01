package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class h extends l1.b {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f1381p0 = 0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f1382q0 = 0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f1383r0 = 0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f1384s0 = 0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f1385t0 = 0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f1386u0 = 0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f1387v0 = false;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f1388w0 = 0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f1389x0 = 0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final androidx.constraintlayout.solver.widgets.analyzer.b.a f1390y0 = new androidx.constraintlayout.solver.widgets.analyzer.b.a();

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0010b f1391z0 = null;

    public void P(int i10, int i11, int i12, int i13) {
    }

    public final void Q(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i10, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i11) {
        androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0010b interfaceC0010b;
        ConstraintWidget constraintWidget2;
        while (true) {
            interfaceC0010b = this.f1391z0;
            if (interfaceC0010b != null || (constraintWidget2 = this.P) == null) {
                break;
            } else {
                this.f1391z0 = ((d) constraintWidget2).f1345q0;
            }
        }
        androidx.constraintlayout.solver.widgets.analyzer.b.a aVar = this.f1390y0;
        aVar.f1291a = dimensionBehaviour;
        aVar.f1292b = dimensionBehaviour2;
        aVar.f1293c = i10;
        aVar.f1294d = i11;
        ((ConstraintLayout.b) interfaceC0010b).b(constraintWidget, aVar);
        constraintWidget.L(aVar.f1295e);
        constraintWidget.I(aVar.f1296f);
        constraintWidget.f1257y = aVar.f1298h;
        constraintWidget.F(aVar.f1297g);
    }

    @Override // l1.b, l1.a
    public final void c() {
        for (int i10 = 0; i10 < this.f14493o0; i10++) {
            ConstraintWidget constraintWidget = this.f14492n0[i10];
            if (constraintWidget != null) {
                constraintWidget.A = true;
            }
        }
    }
}
