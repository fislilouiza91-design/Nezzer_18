package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends h {
    public ConstraintWidget[] X0;
    public int A0 = -1;
    public int B0 = -1;
    public int C0 = -1;
    public int D0 = -1;
    public int E0 = -1;
    public int F0 = -1;
    public float G0 = 0.5f;
    public float H0 = 0.5f;
    public float I0 = 0.5f;
    public float J0 = 0.5f;
    public float K0 = 0.5f;
    public float L0 = 0.5f;
    public int M0 = 0;
    public int N0 = 0;
    public int O0 = 2;
    public int P0 = 2;
    public int Q0 = 0;
    public int R0 = -1;
    public int S0 = 0;
    public final ArrayList<a> T0 = new ArrayList<>();
    public ConstraintWidget[] U0 = null;
    public ConstraintWidget[] V0 = null;
    public int[] W0 = null;
    public int Y0 = 0;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1355a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ConstraintAnchor f1358d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ConstraintAnchor f1359e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ConstraintAnchor f1360f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ConstraintAnchor f1361g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1362h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1363i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1364j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f1365k;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f1371q;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ConstraintWidget f1356b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1357c = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f1366l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f1367m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f1368n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f1369o = 0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f1370p = 0;

        public a(int i10, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i11) {
            this.f1362h = 0;
            this.f1363i = 0;
            this.f1364j = 0;
            this.f1365k = 0;
            this.f1371q = 0;
            this.f1355a = i10;
            this.f1358d = constraintAnchor;
            this.f1359e = constraintAnchor2;
            this.f1360f = constraintAnchor3;
            this.f1361g = constraintAnchor4;
            this.f1362h = e.this.f1385t0;
            this.f1363i = e.this.f1381p0;
            this.f1364j = e.this.f1386u0;
            this.f1365k = e.this.f1382q0;
            this.f1371q = i11;
        }

        public final void a(ConstraintWidget constraintWidget) {
            int i10 = this.f1355a;
            e eVar = e.this;
            if (i10 == 0) {
                int iS = eVar.S(constraintWidget, this.f1371q);
                if (constraintWidget.O[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f1370p++;
                    iS = 0;
                }
                this.f1366l = iS + (constraintWidget.f1225c0 != 8 ? eVar.M0 : 0) + this.f1366l;
                int iR = eVar.R(constraintWidget, this.f1371q);
                if (this.f1356b == null || this.f1357c < iR) {
                    this.f1356b = constraintWidget;
                    this.f1357c = iR;
                    this.f1367m = iR;
                }
            } else {
                int iS2 = eVar.S(constraintWidget, this.f1371q);
                int iR2 = eVar.R(constraintWidget, this.f1371q);
                if (constraintWidget.O[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f1370p++;
                    iR2 = 0;
                }
                this.f1367m = iR2 + (constraintWidget.f1225c0 != 8 ? eVar.N0 : 0) + this.f1367m;
                if (this.f1356b == null || this.f1357c < iS2) {
                    this.f1356b = constraintWidget;
                    this.f1357c = iS2;
                    this.f1366l = iS2;
                }
            }
            this.f1369o++;
        }

        public final void b(int i10, boolean z10, boolean z11) {
            e eVar;
            int i11;
            ConstraintWidget constraintWidget;
            int i12;
            int i13;
            int i14;
            int i15 = this.f1369o;
            int i16 = 0;
            while (true) {
                eVar = e.this;
                if (i16 >= i15 || (i14 = this.f1368n + i16) >= eVar.Y0) {
                    break;
                }
                ConstraintWidget constraintWidget2 = eVar.X0[i14];
                if (constraintWidget2 != null) {
                    constraintWidget2.D();
                }
                i16++;
            }
            if (i15 == 0 || this.f1356b == null) {
                return;
            }
            boolean z12 = z11 && i10 == 0;
            int i17 = -1;
            int i18 = -1;
            for (int i19 = 0; i19 < i15; i19++) {
                int i20 = this.f1368n + (z10 ? (i15 - 1) - i19 : i19);
                if (i20 >= eVar.Y0) {
                    break;
                }
                if (eVar.X0[i20].f1225c0 == 0) {
                    if (i17 == -1) {
                        i17 = i19;
                    }
                    i18 = i19;
                }
            }
            if (this.f1355a != 0) {
                ConstraintWidget constraintWidget3 = this.f1356b;
                constraintWidget3.f1229e0 = eVar.A0;
                int i21 = this.f1362h;
                if (i10 > 0) {
                    i21 += eVar.M0;
                }
                ConstraintAnchor constraintAnchor = constraintWidget3.D;
                ConstraintAnchor constraintAnchor2 = constraintWidget3.F;
                if (z10) {
                    constraintAnchor2.a(this.f1360f, i21);
                    if (z11) {
                        constraintAnchor.a(this.f1358d, this.f1364j);
                    }
                    if (i10 > 0) {
                        this.f1360f.f1213d.D.a(constraintAnchor2, 0);
                    }
                } else {
                    constraintAnchor.a(this.f1358d, i21);
                    if (z11) {
                        constraintAnchor2.a(this.f1360f, this.f1364j);
                    }
                    if (i10 > 0) {
                        this.f1358d.f1213d.F.a(constraintAnchor, 0);
                    }
                }
                int i22 = 0;
                ConstraintWidget constraintWidget4 = null;
                while (i22 < i15) {
                    int i23 = this.f1368n + i22;
                    if (i23 >= eVar.Y0) {
                        return;
                    }
                    ConstraintWidget constraintWidget5 = eVar.X0[i23];
                    if (i22 == 0) {
                        constraintWidget5.i(constraintWidget5.E, this.f1359e, this.f1363i);
                        int i24 = eVar.B0;
                        float f10 = eVar.H0;
                        if (this.f1368n == 0) {
                            int i25 = eVar.D0;
                            i11 = -1;
                            if (i25 != -1) {
                                f10 = eVar.J0;
                            }
                            i24 = i25;
                            constraintWidget5.f1231f0 = i24;
                            constraintWidget5.f1221a0 = f10;
                        } else {
                            i11 = -1;
                        }
                        if (z11 && (i25 = eVar.F0) != i11) {
                            f10 = eVar.L0;
                            i24 = i25;
                        }
                        constraintWidget5.f1231f0 = i24;
                        constraintWidget5.f1221a0 = f10;
                    }
                    if (i22 == i15 - 1) {
                        constraintWidget5.i(constraintWidget5.G, this.f1361g, this.f1365k);
                    }
                    if (constraintWidget4 != null) {
                        ConstraintAnchor constraintAnchor3 = constraintWidget5.E;
                        int i26 = eVar.N0;
                        ConstraintAnchor constraintAnchor4 = constraintWidget4.G;
                        constraintAnchor3.a(constraintAnchor4, i26);
                        ConstraintAnchor constraintAnchor5 = constraintWidget5.E;
                        if (i22 == i17) {
                            int i27 = this.f1363i;
                            if (constraintAnchor5.h()) {
                                constraintAnchor5.f1217h = i27;
                            }
                        }
                        constraintAnchor4.a(constraintAnchor5, 0);
                        if (i22 == i18 + 1) {
                            int i28 = this.f1365k;
                            if (constraintAnchor4.h()) {
                                constraintAnchor4.f1217h = i28;
                            }
                        }
                    }
                    if (constraintWidget5 != constraintWidget3) {
                        if (z10) {
                            int i29 = eVar.O0;
                            if (i29 == 0) {
                                constraintWidget5.F.a(constraintAnchor2, 0);
                            } else if (i29 == 1) {
                                constraintWidget5.D.a(constraintAnchor, 0);
                            } else if (i29 == 2) {
                                constraintWidget5.D.a(constraintAnchor, 0);
                                constraintWidget5.F.a(constraintAnchor2, 0);
                            }
                        } else {
                            int i30 = eVar.O0;
                            if (i30 == 0) {
                                constraintWidget5.D.a(constraintAnchor, 0);
                            } else if (i30 == 1) {
                                constraintWidget5.F.a(constraintAnchor2, 0);
                            } else if (i30 == 2) {
                                if (z12) {
                                    constraintWidget5.D.a(this.f1358d, this.f1362h);
                                    constraintWidget5.F.a(this.f1360f, this.f1364j);
                                } else {
                                    constraintWidget5.D.a(constraintAnchor, 0);
                                    constraintWidget5.F.a(constraintAnchor2, 0);
                                }
                            }
                        }
                    }
                    i22++;
                    constraintWidget4 = constraintWidget5;
                }
                return;
            }
            ConstraintWidget constraintWidget6 = this.f1356b;
            constraintWidget6.f1231f0 = eVar.B0;
            int i31 = this.f1363i;
            if (i10 > 0) {
                i31 += eVar.N0;
            }
            ConstraintAnchor constraintAnchor6 = this.f1359e;
            ConstraintAnchor constraintAnchor7 = constraintWidget6.E;
            constraintAnchor7.a(constraintAnchor6, i31);
            ConstraintAnchor constraintAnchor8 = constraintWidget6.G;
            if (z11) {
                constraintAnchor8.a(this.f1361g, this.f1365k);
            }
            if (i10 > 0) {
                this.f1359e.f1213d.G.a(constraintAnchor7, 0);
            }
            if (eVar.P0 != 3 || constraintWidget6.f1257y) {
                constraintWidget = constraintWidget6;
                break;
            }
            int i32 = 0;
            while (true) {
                if (i32 < i15) {
                    int i33 = this.f1368n + (z10 ? (i15 - 1) - i32 : i32);
                    if (i33 < eVar.Y0) {
                        constraintWidget = eVar.X0[i33];
                        if (constraintWidget.f1257y) {
                            break;
                        } else {
                            i32++;
                        }
                    }
                }
                constraintWidget = constraintWidget6;
                break;
            }
            ConstraintWidget constraintWidget7 = null;
            int i34 = 0;
            while (i34 < i15) {
                int i35 = z10 ? (i15 - 1) - i34 : i34;
                int i36 = this.f1368n + i35;
                if (i36 >= eVar.Y0) {
                    return;
                }
                ConstraintWidget constraintWidget8 = eVar.X0[i36];
                if (i34 == 0) {
                    constraintWidget8.i(constraintWidget8.D, this.f1358d, this.f1362h);
                }
                if (i35 == 0) {
                    int i37 = eVar.A0;
                    float f11 = eVar.G0;
                    if (this.f1368n == 0) {
                        int i38 = eVar.C0;
                        i12 = -1;
                        if (i38 != -1) {
                            f11 = eVar.I0;
                        }
                        i13 = i38;
                        constraintWidget8.f1229e0 = i13;
                        constraintWidget8.Z = f11;
                    } else {
                        i12 = -1;
                    }
                    if (!z11 || (i38 = eVar.E0) == i12) {
                        i13 = i37;
                    } else {
                        f11 = eVar.K0;
                        i13 = i38;
                    }
                    constraintWidget8.f1229e0 = i13;
                    constraintWidget8.Z = f11;
                }
                if (i34 == i15 - 1) {
                    constraintWidget8.i(constraintWidget8.F, this.f1360f, this.f1364j);
                }
                if (constraintWidget7 != null) {
                    ConstraintAnchor constraintAnchor9 = constraintWidget8.D;
                    int i39 = eVar.M0;
                    ConstraintAnchor constraintAnchor10 = constraintWidget7.F;
                    constraintAnchor9.a(constraintAnchor10, i39);
                    ConstraintAnchor constraintAnchor11 = constraintWidget8.D;
                    if (i34 == i17) {
                        int i40 = this.f1362h;
                        if (constraintAnchor11.h()) {
                            constraintAnchor11.f1217h = i40;
                        }
                    }
                    constraintAnchor10.a(constraintAnchor11, 0);
                    if (i34 == i18 + 1) {
                        int i41 = this.f1364j;
                        if (constraintAnchor10.h()) {
                            constraintAnchor10.f1217h = i41;
                        }
                    }
                }
                if (constraintWidget8 != constraintWidget6) {
                    int i42 = eVar.P0;
                    if (i42 == 3 && constraintWidget.f1257y && constraintWidget8 != constraintWidget && constraintWidget8.f1257y) {
                        constraintWidget8.H.a(constraintWidget.H, 0);
                    } else if (i42 == 0) {
                        constraintWidget8.E.a(constraintAnchor7, 0);
                    } else if (i42 == 1) {
                        constraintWidget8.G.a(constraintAnchor8, 0);
                    } else if (z12) {
                        constraintWidget8.E.a(this.f1359e, this.f1363i);
                        constraintWidget8.G.a(this.f1361g, this.f1365k);
                    } else {
                        constraintWidget8.E.a(constraintAnchor7, 0);
                        constraintWidget8.G.a(constraintAnchor8, 0);
                    }
                }
                i34++;
                constraintWidget7 = constraintWidget8;
            }
        }

        public final int c() {
            return this.f1355a == 1 ? this.f1367m - e.this.N0 : this.f1367m;
        }

        public final int d() {
            return this.f1355a == 0 ? this.f1366l - e.this.M0 : this.f1366l;
        }

        public final void e(int i10) {
            int i11 = this.f1370p;
            if (i11 == 0) {
                return;
            }
            int i12 = this.f1369o;
            int i13 = i10 / i11;
            for (int i14 = 0; i14 < i12; i14++) {
                int i15 = this.f1368n;
                int i16 = i15 + i14;
                e eVar = e.this;
                if (i16 >= eVar.Y0) {
                    break;
                }
                ConstraintWidget constraintWidget = eVar.X0[i15 + i14];
                if (this.f1355a == 0) {
                    if (constraintWidget != null) {
                        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.O;
                        if (dimensionBehaviourArr[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f1242l == 0) {
                            eVar.Q(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i13, dimensionBehaviourArr[1], constraintWidget.o());
                        }
                    }
                } else if (constraintWidget != null) {
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = constraintWidget.O;
                    if (dimensionBehaviourArr2[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f1244m == 0) {
                        int i17 = i13;
                        eVar.Q(constraintWidget, dimensionBehaviourArr2[0], constraintWidget.r(), ConstraintWidget.DimensionBehaviour.FIXED, i17);
                        i13 = i17;
                    }
                }
            }
            this.f1366l = 0;
            this.f1367m = 0;
            this.f1356b = null;
            this.f1357c = 0;
            int i18 = this.f1369o;
            for (int i19 = 0; i19 < i18; i19++) {
                int i20 = this.f1368n + i19;
                e eVar2 = e.this;
                if (i20 >= eVar2.Y0) {
                    return;
                }
                ConstraintWidget constraintWidget2 = eVar2.X0[i20];
                if (this.f1355a == 0) {
                    int iR = constraintWidget2.r();
                    int i21 = eVar2.M0;
                    if (constraintWidget2.f1225c0 == 8) {
                        i21 = 0;
                    }
                    this.f1366l = iR + i21 + this.f1366l;
                    int iR2 = eVar2.R(constraintWidget2, this.f1371q);
                    if (this.f1356b == null || this.f1357c < iR2) {
                        this.f1356b = constraintWidget2;
                        this.f1357c = iR2;
                        this.f1367m = iR2;
                    }
                } else {
                    int iS = eVar2.S(constraintWidget2, this.f1371q);
                    int iR3 = eVar2.R(constraintWidget2, this.f1371q);
                    int i22 = eVar2.N0;
                    if (constraintWidget2.f1225c0 == 8) {
                        i22 = 0;
                    }
                    this.f1367m = iR3 + i22 + this.f1367m;
                    if (this.f1356b == null || this.f1357c < iS) {
                        this.f1356b = constraintWidget2;
                        this.f1357c = iS;
                        this.f1366l = iS;
                    }
                }
            }
        }

        public final void f(int i10, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i11, int i12, int i13, int i14, int i15) {
            this.f1355a = i10;
            this.f1358d = constraintAnchor;
            this.f1359e = constraintAnchor2;
            this.f1360f = constraintAnchor3;
            this.f1361g = constraintAnchor4;
            this.f1362h = i11;
            this.f1363i = i12;
            this.f1364j = i13;
            this.f1365k = i14;
            this.f1371q = i15;
        }
    }

    /* JADX WARN: Code duplicated, block: B:185:0x025c  */
    /* JADX WARN: Code duplicated, block: B:303:0x051e  */
    /* JADX WARN: Code duplicated, block: B:304:0x0520 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:305:0x0522  */
    /* JADX WARN: Code duplicated, block: B:306:0x0527 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:308:0x052a  */
    /* JADX WARN: Code duplicated, block: B:310:0x052d  */
    /* JADX WARN: Code duplicated, block: B:311:0x052f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:312:0x0531  */
    /* JADX WARN: Code duplicated, block: B:313:0x0536 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:315:0x0539  */
    /* JADX WARN: Code duplicated, block: B:318:0x0548  */
    /* JADX WARN: Code duplicated, block: B:319:0x054a  */
    @Override // androidx.constraintlayout.solver.widgets.h
    public final void P(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int[] iArr;
        int i16;
        int i17;
        int i18;
        a aVar;
        char c10;
        int iMin;
        int iMin2;
        boolean z10;
        int i19;
        int[] iArr2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        ConstraintWidget constraintWidget;
        int i25;
        int iCeil;
        int iCeil2;
        ConstraintWidget constraintWidget2;
        int i26;
        if (this.f14493o0 > 0) {
            ConstraintWidget constraintWidget3 = this.P;
            androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0010b interfaceC0010b = constraintWidget3 != null ? ((d) constraintWidget3).f1345q0 : null;
            if (interfaceC0010b == null) {
                this.f1388w0 = 0;
                this.f1389x0 = 0;
                this.f1387v0 = false;
                return;
            }
            for (int i27 = 0; i27 < this.f14493o0; i27++) {
                ConstraintWidget constraintWidget4 = this.f14492n0[i27];
                if (constraintWidget4 != null && !(constraintWidget4 instanceof f)) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviourN = constraintWidget4.n(0);
                    ConstraintWidget.DimensionBehaviour dimensionBehaviourN2 = constraintWidget4.n(1);
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviourN != dimensionBehaviour || constraintWidget4.f1242l == 1 || dimensionBehaviourN2 != dimensionBehaviour || constraintWidget4.f1244m == 1) {
                        if (dimensionBehaviourN == dimensionBehaviour) {
                            dimensionBehaviourN = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                        }
                        if (dimensionBehaviourN2 == dimensionBehaviour) {
                            dimensionBehaviourN2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                        }
                        androidx.constraintlayout.solver.widgets.analyzer.b.a aVar2 = this.f1390y0;
                        aVar2.f1291a = dimensionBehaviourN;
                        aVar2.f1292b = dimensionBehaviourN2;
                        aVar2.f1293c = constraintWidget4.r();
                        aVar2.f1294d = constraintWidget4.o();
                        ((ConstraintLayout.b) interfaceC0010b).b(constraintWidget4, aVar2);
                        constraintWidget4.L(aVar2.f1295e);
                        constraintWidget4.I(aVar2.f1296f);
                        constraintWidget4.F(aVar2.f1297g);
                    }
                }
            }
        }
        int i28 = this.f1385t0;
        int i29 = this.f1386u0;
        int i30 = this.f1381p0;
        int i31 = this.f1382q0;
        int[] iArr3 = new int[2];
        int i32 = (i11 - i28) - i29;
        int i33 = this.S0;
        if (i33 == 1) {
            i32 = (i13 - i30) - i31;
        }
        if (i33 == 0) {
            if (this.A0 == -1) {
                this.A0 = 0;
            }
            if (this.B0 == -1) {
                this.B0 = 0;
            }
        } else {
            if (this.A0 == -1) {
                this.A0 = 0;
            }
            if (this.B0 == -1) {
                this.B0 = 0;
            }
        }
        ConstraintWidget[] constraintWidgetArr = this.f14492n0;
        int i34 = 0;
        int i35 = 0;
        char c11 = 0;
        while (true) {
            i14 = this.f14493o0;
            if (i34 >= i14) {
                break;
            }
            if (this.f14492n0[i34].f1225c0 == 8) {
                i35++;
            }
            i34++;
        }
        if (i35 > 0) {
            constraintWidgetArr = new ConstraintWidget[i14 - i35];
            int i36 = 0;
            i14 = 0;
            while (i36 < this.f14493o0) {
                ConstraintWidget constraintWidget5 = this.f14492n0[i36];
                int i37 = i30;
                if (constraintWidget5.f1225c0 != 8) {
                    constraintWidgetArr[i14] = constraintWidget5;
                    i14++;
                }
                i36++;
                i30 = i37;
            }
        }
        int i38 = i30;
        int i39 = i14;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidgetArr;
        this.X0 = constraintWidgetArr2;
        this.Y0 = i39;
        int i40 = this.Q0;
        ArrayList<a> arrayList = this.T0;
        if (i40 == 0) {
            i15 = i31;
            iArr = iArr3;
            int i41 = i32;
            i16 = i28;
            i17 = i29;
            i18 = i38;
            int i42 = this.S0;
            if (i39 != 0) {
                if (arrayList.size() == 0) {
                    aVar = new a(i42, this.D, this.E, this.F, this.G, i41);
                    arrayList.add(aVar);
                } else {
                    a aVar3 = arrayList.get(0);
                    aVar3.f1357c = 0;
                    aVar3.f1356b = null;
                    aVar3.f1366l = 0;
                    aVar3.f1367m = 0;
                    aVar3.f1368n = 0;
                    aVar3.f1369o = 0;
                    aVar3.f1370p = 0;
                    aVar3.f(i42, this.D, this.E, this.F, this.G, this.f1385t0, this.f1381p0, this.f1386u0, this.f1382q0, i41);
                    aVar = aVar3;
                }
                for (int i43 = 0; i43 < i39; i43++) {
                    aVar.a(constraintWidgetArr2[i43]);
                }
                c11 = 0;
                iArr[0] = aVar.d();
                c10 = 1;
                iArr[1] = aVar.c();
            }
            iMin = iArr[c11] + i16 + i17;
            iMin2 = iArr[c10] + i18 + i15;
            if (i10 == 1073741824) {
                iMin = i11;
            } else if (i10 == Integer.MIN_VALUE) {
                iMin = Math.min(iMin, i11);
            } else if (i10 != 0) {
                iMin = 0;
            }
            if (i12 == 1073741824) {
                iMin2 = i13;
            } else if (i12 == Integer.MIN_VALUE) {
                iMin2 = Math.min(iMin2, i13);
            } else if (i12 != 0) {
                iMin2 = 0;
            }
            this.f1388w0 = iMin;
            this.f1389x0 = iMin2;
            L(iMin);
            I(iMin2);
            if (this.f14493o0 > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f1387v0 = z10;
        }
        if (i40 == 1) {
            i19 = i31;
            iArr2 = iArr3;
            int i44 = this.S0;
            if (i39 == 0) {
                i16 = i28;
                i17 = i29;
                i18 = i38;
                i15 = i19;
                iArr = iArr2;
            } else {
                arrayList.clear();
                int i45 = i32;
                i18 = i38;
                i15 = i19;
                iArr = iArr2;
                a aVar4 = new a(i44, this.D, this.E, this.F, this.G, i45);
                arrayList.add(aVar4);
                if (i44 == 0) {
                    int i46 = 0;
                    i20 = 0;
                    int i47 = 0;
                    while (i46 < i39) {
                        ConstraintWidget constraintWidget6 = constraintWidgetArr2[i46];
                        int iS = S(constraintWidget6, i45);
                        int i48 = i44;
                        int i49 = i46;
                        if (constraintWidget6.O[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                            i20++;
                        }
                        int i50 = i20;
                        boolean z11 = (i47 == i45 || (this.M0 + i47) + iS > i45) && aVar4.f1356b != null;
                        if (!z11 && i49 > 0 && (i25 = this.R0) > 0 && i49 % i25 == 0) {
                            z11 = true;
                        }
                        if (z11) {
                            i22 = i28;
                            i23 = i29;
                            i24 = i49;
                            constraintWidget = constraintWidget6;
                            i44 = i48;
                            aVar4 = new a(i44, this.D, this.E, this.F, this.G, i45);
                            aVar4.f1368n = i24;
                            arrayList.add(aVar4);
                        } else {
                            i22 = i28;
                            i23 = i29;
                            i44 = i48;
                            i24 = i49;
                            constraintWidget = constraintWidget6;
                            if (i24 > 0) {
                                i47 = this.M0 + iS + i47;
                            }
                            aVar4.a(constraintWidget);
                            i46 = i24 + 1;
                            i20 = i50;
                            i28 = i22;
                            i29 = i23;
                        }
                        i47 = iS;
                        aVar4.a(constraintWidget);
                        i46 = i24 + 1;
                        i20 = i50;
                        i28 = i22;
                        i29 = i23;
                    }
                    i16 = i28;
                    i17 = i29;
                } else {
                    i16 = i28;
                    i17 = i29;
                    int i51 = 0;
                    int i52 = 0;
                    int i53 = 0;
                    while (i53 < i39) {
                        ConstraintWidget constraintWidget7 = constraintWidgetArr2[i53];
                        int iR = R(constraintWidget7, i45);
                        if (constraintWidget7.O[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                            i51++;
                        }
                        int i54 = i51;
                        boolean z12 = (i52 == i45 || (this.N0 + i52) + iR > i45) && aVar4.f1356b != null;
                        if (!z12 && i53 > 0 && (i21 = this.R0) > 0 && i53 % i21 == 0) {
                            z12 = true;
                        }
                        if (z12) {
                            aVar4 = new a(i44, this.D, this.E, this.F, this.G, i45);
                            aVar4.f1368n = i53;
                            arrayList.add(aVar4);
                        } else {
                            if (i53 > 0) {
                                i52 = this.N0 + iR + i52;
                            }
                            aVar4.a(constraintWidget7);
                            i53++;
                            i51 = i54;
                        }
                        i52 = iR;
                        aVar4.a(constraintWidget7);
                        i53++;
                        i51 = i54;
                    }
                    i20 = i51;
                }
                int size = arrayList.size();
                int i55 = this.f1385t0;
                int i56 = this.f1381p0;
                int i57 = this.f1386u0;
                int i58 = this.f1382q0;
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = this.O;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[0];
                int i59 = i44;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                boolean z13 = dimensionBehaviour2 == dimensionBehaviour3 || dimensionBehaviourArr[1] == dimensionBehaviour3;
                if (i20 > 0 && z13) {
                    for (int i60 = 0; i60 < size; i60++) {
                        a aVar5 = arrayList.get(i60);
                        if (i59 == 0) {
                            aVar5.e(i45 - aVar5.d());
                        } else {
                            aVar5.e(i45 - aVar5.c());
                        }
                    }
                }
                ConstraintAnchor constraintAnchor = this.G;
                ConstraintAnchor constraintAnchor2 = this.F;
                ConstraintAnchor constraintAnchor3 = constraintAnchor;
                int i61 = i55;
                ConstraintAnchor constraintAnchor4 = constraintAnchor2;
                int i62 = i56;
                int i63 = i57;
                int i64 = i58;
                ConstraintAnchor constraintAnchor5 = this.D;
                ConstraintAnchor constraintAnchor6 = this.E;
                int iMax = 0;
                int i65 = 0;
                for (int i66 = 0; i66 < size; i66++) {
                    a aVar6 = arrayList.get(i66);
                    if (i59 == 0) {
                        if (i66 < size - 1) {
                            constraintAnchor3 = arrayList.get(i66 + 1).f1356b.E;
                            i64 = 0;
                        } else {
                            constraintAnchor3 = constraintAnchor;
                            i64 = this.f1382q0;
                        }
                        ConstraintAnchor constraintAnchor7 = aVar6.f1356b.G;
                        aVar6.f(i59, constraintAnchor5, constraintAnchor6, constraintAnchor4, constraintAnchor3, i61, i62, i63, i64, i45);
                        iMax = Math.max(iMax, aVar6.d());
                        int iC = aVar6.c() + i65;
                        if (i66 > 0) {
                            iC += this.N0;
                        }
                        i65 = iC;
                        constraintAnchor6 = constraintAnchor7;
                        i62 = 0;
                    } else {
                        if (i66 < size - 1) {
                            constraintAnchor4 = arrayList.get(i66 + 1).f1356b.D;
                            i63 = 0;
                        } else {
                            constraintAnchor4 = constraintAnchor2;
                            i63 = this.f1386u0;
                        }
                        ConstraintAnchor constraintAnchor8 = aVar6.f1356b.F;
                        aVar6.f(i59, constraintAnchor5, constraintAnchor6, constraintAnchor4, constraintAnchor3, i61, i62, i63, i64, i45);
                        int iD = aVar6.d() + iMax;
                        int iMax2 = Math.max(i65, aVar6.c());
                        if (i66 > 0) {
                            iD += this.M0;
                        }
                        i65 = iMax2;
                        iMax = iD;
                        constraintAnchor5 = constraintAnchor8;
                        i61 = 0;
                    }
                }
                iArr[0] = iMax;
                iArr[1] = i65;
            }
        } else if (i40 != 2) {
            i15 = i31;
            iArr = iArr3;
            i16 = i28;
            i17 = i29;
            i18 = i38;
        } else {
            int i67 = this.S0;
            if (i67 == 0) {
                int i68 = this.R0;
                if (i68 <= 0) {
                    int i69 = 0;
                    int i70 = 0;
                    iCeil2 = 0;
                    while (i69 < i39) {
                        int i71 = i69;
                        if (i69 > 0) {
                            i70 += this.M0;
                        }
                        ConstraintWidget constraintWidget8 = constraintWidgetArr2[i71];
                        if (constraintWidget8 != null) {
                            int iS2 = S(constraintWidget8, i32) + i70;
                            if (iS2 > i32) {
                                break;
                            }
                            iCeil2++;
                            i70 = iS2;
                        }
                        i69 = i71 + 1;
                    }
                } else {
                    iCeil2 = i68;
                }
                iCeil = 0;
            } else {
                iCeil = this.R0;
                if (iCeil <= 0) {
                    int i72 = 0;
                    int i73 = 0;
                    int i74 = 0;
                    while (i72 < i39) {
                        int i75 = i72;
                        if (i72 > 0) {
                            i73 += this.N0;
                        }
                        ConstraintWidget constraintWidget9 = constraintWidgetArr2[i75];
                        if (constraintWidget9 != null) {
                            int iR2 = R(constraintWidget9, i32) + i73;
                            if (iR2 > i32) {
                                break;
                            }
                            i74++;
                            i73 = iR2;
                        }
                        i72 = i75 + 1;
                    }
                    iCeil = i74;
                }
                iCeil2 = 0;
            }
            if (this.W0 == null) {
                this.W0 = new int[2];
            }
            boolean z14 = (iCeil == 0 && i67 == 1) || (iCeil2 == 0 && i67 == 0);
            while (!z14) {
                if (i67 == 0) {
                    iCeil = (int) Math.ceil(i39 / iCeil2);
                } else {
                    iCeil2 = (int) Math.ceil(i39 / iCeil);
                    iCeil = iCeil;
                }
                ConstraintWidget[] constraintWidgetArr3 = this.V0;
                boolean z15 = z14;
                if (constraintWidgetArr3 == null || constraintWidgetArr3.length < iCeil2) {
                    this.V0 = new ConstraintWidget[iCeil2];
                } else {
                    Arrays.fill(constraintWidgetArr3, (Object) null);
                }
                ConstraintWidget[] constraintWidgetArr4 = this.U0;
                if (constraintWidgetArr4 == null || constraintWidgetArr4.length < iCeil) {
                    this.U0 = new ConstraintWidget[iCeil];
                } else {
                    Arrays.fill(constraintWidgetArr4, (Object) null);
                }
                int i76 = 0;
                while (i76 < iCeil2) {
                    int i77 = 0;
                    while (i77 < iCeil) {
                        int i78 = (i77 * iCeil2) + i76;
                        int i79 = i76;
                        if (i67 == 1) {
                            i78 = (i79 * iCeil) + i77;
                        }
                        int i80 = i67;
                        int i81 = i78;
                        if (i81 < constraintWidgetArr2.length && (constraintWidget2 = constraintWidgetArr2[i81]) != null) {
                            int iS3 = S(constraintWidget2, i32);
                            i26 = i77;
                            ConstraintWidget constraintWidget10 = this.V0[i79];
                            if (constraintWidget10 == null || constraintWidget10.r() < iS3) {
                                this.V0[i79] = constraintWidget2;
                            }
                            int iR3 = R(constraintWidget2, i32);
                            ConstraintWidget constraintWidget11 = this.U0[i26];
                            if (constraintWidget11 == null || constraintWidget11.o() < iR3) {
                                this.U0[i26] = constraintWidget2;
                            }
                        } else {
                            i26 = i77;
                        }
                        i77 = i26 + 1;
                        i76 = i79;
                        i67 = i80;
                    }
                    i76++;
                }
                int i82 = i67;
                int i83 = 0;
                int iS4 = 0;
                while (i83 < iCeil2) {
                    ConstraintWidget constraintWidget12 = this.V0[i83];
                    int i84 = i83;
                    if (constraintWidget12 != null) {
                        if (i83 > 0) {
                            iS4 += this.M0;
                        }
                        iS4 = S(constraintWidget12, i32) + iS4;
                    }
                    i83 = i84 + 1;
                }
                int i85 = 0;
                int iR4 = 0;
                while (i85 < iCeil) {
                    int i86 = i85;
                    ConstraintWidget constraintWidget13 = this.U0[i86];
                    int[] iArr4 = iArr3;
                    if (constraintWidget13 != null) {
                        if (i86 > 0) {
                            iR4 += this.N0;
                        }
                        iR4 = R(constraintWidget13, i32) + iR4;
                    }
                    i85 = i86 + 1;
                    iArr3 = iArr4;
                }
                int[] iArr5 = iArr3;
                iArr5[0] = iS4;
                iArr5[1] = iR4;
                if (i82 == 0) {
                    if (iS4 <= i32 || iCeil2 <= 1) {
                        z14 = true;
                    } else {
                        iCeil2--;
                        z14 = z15;
                    }
                } else if (iR4 <= i32 || iCeil <= 1) {
                    z14 = true;
                } else {
                    iCeil--;
                    z14 = z15;
                }
                i31 = i31;
                iArr3 = iArr5;
                i67 = i82;
            }
            int i87 = iCeil;
            i19 = i31;
            iArr2 = iArr3;
            int[] iArr6 = this.W0;
            iArr6[0] = iCeil2;
            iArr6[1] = i87;
            i16 = i28;
            i17 = i29;
            i18 = i38;
            i15 = i19;
            iArr = iArr2;
        }
        c10 = 1;
        iMin = iArr[c11] + i16 + i17;
        iMin2 = iArr[c10] + i18 + i15;
        if (i10 == 1073741824) {
            iMin = i11;
        } else if (i10 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i11);
        } else if (i10 != 0) {
            iMin = 0;
        }
        if (i12 == 1073741824) {
            iMin2 = i13;
        } else if (i12 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i13);
        } else if (i12 != 0) {
            iMin2 = 0;
        }
        this.f1388w0 = iMin;
        this.f1389x0 = iMin2;
        L(iMin);
        I(iMin2);
        if (this.f14493o0 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f1387v0 = z10;
    }

    public final int R(ConstraintWidget constraintWidget, int i10) {
        ConstraintWidget constraintWidget2;
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.O[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i11 = constraintWidget.f1244m;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (constraintWidget.f1252t * i10);
                if (i12 != constraintWidget.o()) {
                    constraintWidget.f1232g = true;
                    Q(constraintWidget, constraintWidget.O[0], constraintWidget.r(), ConstraintWidget.DimensionBehaviour.FIXED, i12);
                }
                return i12;
            }
            constraintWidget2 = constraintWidget;
            if (i11 == 1) {
                return constraintWidget2.o();
            }
            if (i11 == 3) {
                return (int) ((constraintWidget2.r() * constraintWidget2.S) + 0.5f);
            }
        } else {
            constraintWidget2 = constraintWidget;
        }
        return constraintWidget2.o();
    }

    public final int S(ConstraintWidget constraintWidget, int i10) {
        ConstraintWidget constraintWidget2;
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.O[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i11 = constraintWidget.f1242l;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (constraintWidget.f1249q * i10);
                if (i12 != constraintWidget.r()) {
                    constraintWidget.f1232g = true;
                    Q(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i12, constraintWidget.O[1], constraintWidget.o());
                }
                return i12;
            }
            constraintWidget2 = constraintWidget;
            if (i11 == 1) {
                return constraintWidget2.r();
            }
            if (i11 == 3) {
                return (int) ((constraintWidget2.o() * constraintWidget2.S) + 0.5f);
            }
        } else {
            constraintWidget2 = constraintWidget;
        }
        return constraintWidget2.r();
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void e(androidx.constraintlayout.solver.c cVar, boolean z10) {
        ConstraintWidget constraintWidget;
        super.e(cVar, z10);
        ConstraintWidget constraintWidget2 = this.P;
        boolean z11 = constraintWidget2 != null ? ((d) constraintWidget2).f1346r0 : false;
        int i10 = this.Q0;
        ArrayList<a> arrayList = this.T0;
        if (i10 != 0) {
            if (i10 == 1) {
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    arrayList.get(i11).b(i11, z11, i11 == size + (-1));
                    i11++;
                }
            } else if (i10 == 2 && this.W0 != null && this.V0 != null && this.U0 != null) {
                for (int i12 = 0; i12 < this.Y0; i12++) {
                    this.X0[i12].D();
                }
                int[] iArr = this.W0;
                int i13 = iArr[0];
                int i14 = iArr[1];
                ConstraintWidget constraintWidget3 = null;
                for (int i15 = 0; i15 < i13; i15++) {
                    ConstraintWidget constraintWidget4 = this.V0[z11 ? (i13 - i15) - 1 : i15];
                    if (constraintWidget4 != null && constraintWidget4.f1225c0 != 8) {
                        ConstraintAnchor constraintAnchor = constraintWidget4.D;
                        if (i15 == 0) {
                            constraintWidget4.i(constraintAnchor, this.D, this.f1385t0);
                            constraintWidget4.f1229e0 = this.A0;
                            constraintWidget4.Z = this.G0;
                        }
                        if (i15 == i13 - 1) {
                            constraintWidget4.i(constraintWidget4.F, this.F, this.f1386u0);
                        }
                        if (i15 > 0) {
                            constraintWidget4.i(constraintAnchor, constraintWidget3.F, this.M0);
                            constraintWidget3.i(constraintWidget3.F, constraintAnchor, 0);
                        }
                        constraintWidget3 = constraintWidget4;
                    }
                }
                for (int i16 = 0; i16 < i14; i16++) {
                    ConstraintWidget constraintWidget5 = this.U0[i16];
                    if (constraintWidget5 != null && constraintWidget5.f1225c0 != 8) {
                        ConstraintAnchor constraintAnchor2 = constraintWidget5.E;
                        if (i16 == 0) {
                            constraintWidget5.i(constraintAnchor2, this.E, this.f1381p0);
                            constraintWidget5.f1231f0 = this.B0;
                            constraintWidget5.f1221a0 = this.H0;
                        }
                        if (i16 == i14 - 1) {
                            constraintWidget5.i(constraintWidget5.G, this.G, this.f1382q0);
                        }
                        if (i16 > 0) {
                            constraintWidget5.i(constraintAnchor2, constraintWidget3.G, this.N0);
                            constraintWidget3.i(constraintWidget3.G, constraintAnchor2, 0);
                        }
                        constraintWidget3 = constraintWidget5;
                    }
                }
                for (int i17 = 0; i17 < i13; i17++) {
                    for (int i18 = 0; i18 < i14; i18++) {
                        int i19 = (i18 * i13) + i17;
                        if (this.S0 == 1) {
                            i19 = (i17 * i14) + i18;
                        }
                        ConstraintWidget[] constraintWidgetArr = this.X0;
                        if (i19 < constraintWidgetArr.length && (constraintWidget = constraintWidgetArr[i19]) != null && constraintWidget.f1225c0 != 8) {
                            ConstraintWidget constraintWidget6 = this.V0[i17];
                            ConstraintWidget constraintWidget7 = this.U0[i18];
                            if (constraintWidget != constraintWidget6) {
                                constraintWidget.i(constraintWidget.D, constraintWidget6.D, 0);
                                constraintWidget.i(constraintWidget.F, constraintWidget6.F, 0);
                            }
                            if (constraintWidget != constraintWidget7) {
                                constraintWidget.i(constraintWidget.E, constraintWidget7.E, 0);
                                constraintWidget.i(constraintWidget.G, constraintWidget7.G, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            arrayList.get(0).b(0, z11, true);
        }
        this.f1387v0 = false;
    }

    @Override // l1.b, androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void j(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        super.j(constraintWidget, map);
        e eVar = (e) constraintWidget;
        this.A0 = eVar.A0;
        this.B0 = eVar.B0;
        this.C0 = eVar.C0;
        this.D0 = eVar.D0;
        this.E0 = eVar.E0;
        this.F0 = eVar.F0;
        this.G0 = eVar.G0;
        this.H0 = eVar.H0;
        this.I0 = eVar.I0;
        this.J0 = eVar.J0;
        this.K0 = eVar.K0;
        this.L0 = eVar.L0;
        this.M0 = eVar.M0;
        this.N0 = eVar.N0;
        this.O0 = eVar.O0;
        this.P0 = eVar.P0;
        this.Q0 = eVar.Q0;
        this.R0 = eVar.R0;
        this.S0 = eVar.S0;
    }
}
