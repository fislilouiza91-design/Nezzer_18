package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import aq0.a0;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends l1.b {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f1261p0 = 0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f1262q0 = true;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f1263r0 = 0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f1264s0 = false;

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final boolean A() {
        return this.f1264s0;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final boolean B() {
        return this.f1264s0;
    }

    public final boolean P() {
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        boolean z10 = true;
        while (true) {
            i10 = this.f14493o0;
            if (i13 >= i10) {
                break;
            }
            ConstraintWidget constraintWidget = this.f14492n0[i13];
            if ((this.f1262q0 || constraintWidget.f()) && ((((i11 = this.f1261p0) == 0 || i11 == 1) && !constraintWidget.A()) || (((i12 = this.f1261p0) == 2 || i12 == 3) && !constraintWidget.B()))) {
                z10 = false;
            }
            i13++;
        }
        if (!z10 || i10 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z11 = false;
        for (int i14 = 0; i14 < this.f14493o0; i14++) {
            ConstraintWidget constraintWidget2 = this.f14492n0[i14];
            if (this.f1262q0 || constraintWidget2.f()) {
                if (!z11) {
                    int i15 = this.f1261p0;
                    if (i15 == 0) {
                        iMax = constraintWidget2.m(ConstraintAnchor.Type.LEFT).d();
                    } else if (i15 == 1) {
                        iMax = constraintWidget2.m(ConstraintAnchor.Type.RIGHT).d();
                    } else if (i15 == 2) {
                        iMax = constraintWidget2.m(ConstraintAnchor.Type.TOP).d();
                    } else if (i15 == 3) {
                        iMax = constraintWidget2.m(ConstraintAnchor.Type.BOTTOM).d();
                    }
                    z11 = true;
                }
                int i16 = this.f1261p0;
                if (i16 == 0) {
                    iMax = Math.min(iMax, constraintWidget2.m(ConstraintAnchor.Type.LEFT).d());
                } else if (i16 == 1) {
                    iMax = Math.max(iMax, constraintWidget2.m(ConstraintAnchor.Type.RIGHT).d());
                } else if (i16 == 2) {
                    iMax = Math.min(iMax, constraintWidget2.m(ConstraintAnchor.Type.TOP).d());
                } else if (i16 == 3) {
                    iMax = Math.max(iMax, constraintWidget2.m(ConstraintAnchor.Type.BOTTOM).d());
                }
            }
        }
        int i17 = iMax + this.f1263r0;
        int i18 = this.f1261p0;
        if (i18 == 0 || i18 == 1) {
            G(i17, i17);
        } else {
            H(i17, i17);
        }
        this.f1264s0 = true;
        return true;
    }

    public final int Q() {
        int i10 = this.f1261p0;
        if (i10 == 0 || i10 == 1) {
            return 0;
        }
        return (i10 == 2 || i10 == 3) ? 1 : -1;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void e(androidx.constraintlayout.solver.c cVar, boolean z10) {
        boolean z11;
        int i10;
        int i11;
        ConstraintAnchor[] constraintAnchorArr = this.L;
        ConstraintAnchor constraintAnchor = this.D;
        constraintAnchorArr[0] = constraintAnchor;
        ConstraintAnchor constraintAnchor2 = this.E;
        int i12 = 2;
        constraintAnchorArr[2] = constraintAnchor2;
        ConstraintAnchor constraintAnchor3 = this.F;
        constraintAnchorArr[1] = constraintAnchor3;
        ConstraintAnchor constraintAnchor4 = this.G;
        constraintAnchorArr[3] = constraintAnchor4;
        for (ConstraintAnchor constraintAnchor5 : constraintAnchorArr) {
            constraintAnchor5.f1218i = cVar.k(constraintAnchor5);
        }
        int i13 = this.f1261p0;
        if (i13 < 0 || i13 >= 4) {
            return;
        }
        ConstraintAnchor constraintAnchor6 = constraintAnchorArr[i13];
        if (!this.f1264s0) {
            P();
        }
        if (this.f1264s0) {
            this.f1264s0 = false;
            int i14 = this.f1261p0;
            if (i14 == 0 || i14 == 1) {
                cVar.d(constraintAnchor.f1218i, this.U);
                cVar.d(constraintAnchor3.f1218i, this.U);
                return;
            } else {
                if (i14 == 2 || i14 == 3) {
                    cVar.d(constraintAnchor2.f1218i, this.V);
                    cVar.d(constraintAnchor4.f1218i, this.V);
                    return;
                }
                return;
            }
        }
        int i15 = 0;
        while (true) {
            if (i15 >= this.f14493o0) {
                z11 = false;
                break;
            }
            ConstraintWidget constraintWidget = this.f14492n0[i15];
            if ((this.f1262q0 || constraintWidget.f()) && ((((i11 = this.f1261p0) == 0 || i11 == 1) && constraintWidget.O[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.D.f1215f != null && constraintWidget.F.f1215f != null) || ((i11 == 2 || i11 == 3) && constraintWidget.O[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.E.f1215f != null && constraintWidget.G.f1215f != null))) {
                z11 = true;
                break;
            }
            i15++;
        }
        boolean z12 = constraintAnchor.g() || constraintAnchor3.g();
        boolean z13 = constraintAnchor2.g() || constraintAnchor4.g();
        int i16 = (z11 || !(((i10 = this.f1261p0) == 0 && z12) || ((i10 == 2 && z13) || ((i10 == 1 && z12) || (i10 == 3 && z13))))) ? 4 : 5;
        int i17 = 0;
        while (i17 < this.f14493o0) {
            ConstraintWidget constraintWidget2 = this.f14492n0[i17];
            if (this.f1262q0 || constraintWidget2.f()) {
                SolverVariable solverVariableK = cVar.k(constraintWidget2.L[this.f1261p0]);
                int i18 = this.f1261p0;
                ConstraintAnchor constraintAnchor7 = constraintWidget2.L[i18];
                constraintAnchor7.f1218i = solverVariableK;
                ConstraintAnchor constraintAnchor8 = constraintAnchor7.f1215f;
                int i19 = (constraintAnchor8 == null || constraintAnchor8.f1213d != this) ? 0 : constraintAnchor7.f1216g;
                if (i18 == 0 || i18 == i12) {
                    SolverVariable solverVariable = constraintAnchor6.f1218i;
                    int i20 = this.f1263r0 - i19;
                    androidx.constraintlayout.solver.b bVarL = cVar.l();
                    SolverVariable solverVariableM = cVar.m();
                    solverVariableM.f1163d = 0;
                    bVarL.d(solverVariable, solverVariableK, solverVariableM, i20);
                    cVar.c(bVarL);
                } else {
                    SolverVariable solverVariable2 = constraintAnchor6.f1218i;
                    int i21 = this.f1263r0 + i19;
                    androidx.constraintlayout.solver.b bVarL2 = cVar.l();
                    SolverVariable solverVariableM2 = cVar.m();
                    solverVariableM2.f1163d = 0;
                    bVarL2.c(solverVariable2, solverVariableK, solverVariableM2, i21);
                    cVar.c(bVarL2);
                }
                cVar.e(constraintAnchor6.f1218i, solverVariableK, this.f1263r0 + i19, i16);
            }
            i17++;
            i12 = 2;
        }
        int i22 = this.f1261p0;
        if (i22 == 0) {
            cVar.e(constraintAnchor3.f1218i, constraintAnchor.f1218i, 0, 8);
            cVar.e(constraintAnchor.f1218i, this.P.F.f1218i, 0, 4);
            cVar.e(constraintAnchor.f1218i, this.P.D.f1218i, 0, 0);
            return;
        }
        if (i22 == 1) {
            cVar.e(constraintAnchor.f1218i, constraintAnchor3.f1218i, 0, 8);
            cVar.e(constraintAnchor.f1218i, this.P.D.f1218i, 0, 4);
            cVar.e(constraintAnchor.f1218i, this.P.F.f1218i, 0, 0);
        } else if (i22 == 2) {
            cVar.e(constraintAnchor4.f1218i, constraintAnchor2.f1218i, 0, 8);
            cVar.e(constraintAnchor2.f1218i, this.P.G.f1218i, 0, 4);
            cVar.e(constraintAnchor2.f1218i, this.P.E.f1218i, 0, 0);
        } else if (i22 == 3) {
            cVar.e(constraintAnchor2.f1218i, constraintAnchor4.f1218i, 0, 8);
            cVar.e(constraintAnchor2.f1218i, this.P.E.f1218i, 0, 4);
            cVar.e(constraintAnchor2.f1218i, this.P.G.f1218i, 0, 0);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final boolean f() {
        return true;
    }

    @Override // l1.b, androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void j(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        super.j(constraintWidget, map);
        a aVar = (a) constraintWidget;
        this.f1261p0 = aVar.f1261p0;
        this.f1262q0 = aVar.f1262q0;
        this.f1263r0 = aVar.f1263r0;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final String toString() {
        String strB = a0.b(new StringBuilder("[Barrier] "), this.f1227d0, " {");
        for (int i10 = 0; i10 < this.f14493o0; i10++) {
            ConstraintWidget constraintWidget = this.f14492n0[i10];
            if (i10 > 0) {
                strB = android.taobao.windvane.jsbridge.api.d.b(strB, ", ");
            }
            StringBuilder sbA = m0.b.a(strB);
            sbA.append(constraintWidget.f1227d0);
            strB = sbA.toString();
        }
        return android.taobao.windvane.jsbridge.api.d.b(strB, "}");
    }
}
