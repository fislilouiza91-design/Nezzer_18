package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends ConstraintWidget {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public float f1373n0 = -1.0f;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f1374o0 = -1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f1375p0 = -1;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public ConstraintAnchor f1376q0 = this.E;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f1377r0 = 0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f1378s0;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1379a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f1379a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1379a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1379a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1379a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1379a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1379a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1379a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1379a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1379a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public f() {
        this.M.clear();
        this.M.add(this.f1376q0);
        int length = this.L.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.L[i10] = this.f1376q0;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final boolean A() {
        return this.f1378s0;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final boolean B() {
        return this.f1378s0;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void N(androidx.constraintlayout.solver.c cVar, boolean z10) {
        if (this.P == null) {
            return;
        }
        ConstraintAnchor constraintAnchor = this.f1376q0;
        cVar.getClass();
        int iN = androidx.constraintlayout.solver.c.n(constraintAnchor);
        if (this.f1377r0 == 1) {
            this.U = iN;
            this.V = 0;
            I(this.P.o());
            L(0);
            return;
        }
        this.U = 0;
        this.V = iN;
        L(this.P.r());
        I(0);
    }

    public final void O(int i10) {
        this.f1376q0.l(i10);
        this.f1378s0 = true;
    }

    public final void P(int i10) {
        if (this.f1377r0 == i10) {
            return;
        }
        this.f1377r0 = i10;
        ArrayList<ConstraintAnchor> arrayList = this.M;
        arrayList.clear();
        if (this.f1377r0 == 1) {
            this.f1376q0 = this.D;
        } else {
            this.f1376q0 = this.E;
        }
        arrayList.add(this.f1376q0);
        ConstraintAnchor[] constraintAnchorArr = this.L;
        int length = constraintAnchorArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            constraintAnchorArr[i11] = this.f1376q0;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void e(androidx.constraintlayout.solver.c cVar, boolean z10) {
        d dVar = (d) this.P;
        if (dVar == null) {
            return;
        }
        Object objM = dVar.m(ConstraintAnchor.Type.LEFT);
        Object objM2 = dVar.m(ConstraintAnchor.Type.RIGHT);
        ConstraintWidget constraintWidget = this.P;
        boolean z11 = constraintWidget != null && constraintWidget.O[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (this.f1377r0 == 0) {
            objM = dVar.m(ConstraintAnchor.Type.TOP);
            objM2 = dVar.m(ConstraintAnchor.Type.BOTTOM);
            ConstraintWidget constraintWidget2 = this.P;
            z11 = constraintWidget2 != null && constraintWidget2.O[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        }
        if (this.f1378s0) {
            ConstraintAnchor constraintAnchor = this.f1376q0;
            if (constraintAnchor.f1212c) {
                SolverVariable solverVariableK = cVar.k(constraintAnchor);
                cVar.d(solverVariableK, this.f1376q0.d());
                if (this.f1374o0 != -1) {
                    if (z11) {
                        cVar.f(cVar.k(objM2), solverVariableK, 0, 5);
                    }
                } else if (this.f1375p0 != -1 && z11) {
                    SolverVariable solverVariableK2 = cVar.k(objM2);
                    cVar.f(solverVariableK, cVar.k(objM), 0, 5);
                    cVar.f(solverVariableK2, solverVariableK, 0, 5);
                }
                this.f1378s0 = false;
                return;
            }
        }
        if (this.f1374o0 != -1) {
            SolverVariable solverVariableK3 = cVar.k(this.f1376q0);
            cVar.e(solverVariableK3, cVar.k(objM), this.f1374o0, 8);
            if (z11) {
                cVar.f(cVar.k(objM2), solverVariableK3, 0, 5);
                return;
            }
            return;
        }
        if (this.f1375p0 != -1) {
            SolverVariable solverVariableK4 = cVar.k(this.f1376q0);
            SolverVariable solverVariableK5 = cVar.k(objM2);
            cVar.e(solverVariableK4, solverVariableK5, -this.f1375p0, 8);
            if (z11) {
                cVar.f(solverVariableK4, cVar.k(objM), 0, 5);
                cVar.f(solverVariableK5, solverVariableK4, 0, 5);
                return;
            }
            return;
        }
        if (this.f1373n0 != -1.0f) {
            SolverVariable solverVariableK6 = cVar.k(this.f1376q0);
            SolverVariable solverVariableK7 = cVar.k(objM2);
            float f10 = this.f1373n0;
            androidx.constraintlayout.solver.b bVarL = cVar.l();
            bVarL.f1185d.f(solverVariableK6, -1.0f);
            bVarL.f1185d.f(solverVariableK7, f10);
            cVar.c(bVarL);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final boolean f() {
        return true;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void j(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        super.j(constraintWidget, map);
        f fVar = (f) constraintWidget;
        this.f1373n0 = fVar.f1373n0;
        this.f1374o0 = fVar.f1374o0;
        this.f1375p0 = fVar.f1375p0;
        P(fVar.f1377r0);
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final ConstraintAnchor m(ConstraintAnchor.Type type) {
        switch (a.f1379a[type.ordinal()]) {
            case 1:
            case 2:
                if (this.f1377r0 == 1) {
                    return this.f1376q0;
                }
                break;
            case 3:
            case 4:
                if (this.f1377r0 == 0) {
                    return this.f1376q0;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(type.name());
    }
}
