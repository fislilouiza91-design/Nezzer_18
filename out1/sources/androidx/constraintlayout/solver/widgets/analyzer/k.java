package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends WidgetRun {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f1313k = new int[2];

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1314a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f1314a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1314a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1314a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public k(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.f1284h.f1269e = DependencyNode.Type.LEFT;
        this.f1285i.f1269e = DependencyNode.Type.RIGHT;
        this.f1282f = 0;
    }

    public static void m(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0266  */
    /* JADX WARN: Code duplicated, block: B:117:0x0275  */
    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.d
    public final void a(d dVar) {
        int iG;
        int i10;
        int iG2;
        float f10;
        float f11;
        float f12;
        int i11;
        if (a.f1314a[this.f1286j.ordinal()] == 3) {
            ConstraintWidget constraintWidget = this.f1278b;
            l(constraintWidget.D, constraintWidget.F, 0);
            return;
        }
        f fVar = this.f1281e;
        boolean z10 = fVar.f1274j;
        DependencyNode dependencyNode = this.f1284h;
        DependencyNode dependencyNode2 = this.f1285i;
        if (!z10 && this.f1280d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = this.f1278b;
            int i12 = constraintWidget2.f1242l;
            if (i12 == 2) {
                ConstraintWidget constraintWidget3 = constraintWidget2.P;
                if (constraintWidget3 != null) {
                    f fVar2 = constraintWidget3.f1226d.f1281e;
                    if (fVar2.f1274j) {
                        fVar.d((int) ((fVar2.f1271g * constraintWidget2.f1249q) + 0.5f));
                    }
                }
            } else if (i12 == 3) {
                int i13 = constraintWidget2.f1244m;
                if (i13 == 0 || i13 == 3) {
                    m mVar = constraintWidget2.f1228e;
                    DependencyNode dependencyNode3 = mVar.f1284h;
                    DependencyNode dependencyNode4 = mVar.f1285i;
                    boolean z11 = constraintWidget2.D.f1215f != null;
                    boolean z12 = constraintWidget2.E.f1215f != null;
                    boolean z13 = constraintWidget2.F.f1215f != null;
                    boolean z14 = constraintWidget2.G.f1215f != null;
                    int i14 = constraintWidget2.T;
                    if (z11 && z12 && z13 && z14) {
                        float f13 = constraintWidget2.S;
                        boolean z15 = dependencyNode3.f1274j;
                        int[] iArr = f1313k;
                        if (z15 && dependencyNode4.f1274j) {
                            if (dependencyNode.f1267c && dependencyNode2.f1267c) {
                                m(iArr, ((DependencyNode) dependencyNode.f1276l.get(0)).f1271g + dependencyNode.f1270f, ((DependencyNode) dependencyNode2.f1276l.get(0)).f1271g - dependencyNode2.f1270f, dependencyNode3.f1271g + dependencyNode3.f1270f, dependencyNode4.f1271g - dependencyNode4.f1270f, f13, i14);
                                fVar.d(iArr[0]);
                                this.f1278b.f1228e.f1281e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        boolean z16 = dependencyNode.f1274j;
                        ArrayList arrayList = dependencyNode3.f1276l;
                        if (z16 && dependencyNode2.f1274j) {
                            if (!dependencyNode3.f1267c || !dependencyNode4.f1267c) {
                                return;
                            }
                            m(iArr, dependencyNode.f1271g + dependencyNode.f1270f, dependencyNode2.f1271g - dependencyNode2.f1270f, ((DependencyNode) arrayList.get(0)).f1271g + dependencyNode3.f1270f, ((DependencyNode) dependencyNode4.f1276l.get(0)).f1271g - dependencyNode4.f1270f, f13, i14);
                            fVar.d(iArr[0]);
                            this.f1278b.f1228e.f1281e.d(iArr[1]);
                        }
                        if (!dependencyNode.f1267c || !dependencyNode2.f1267c || !dependencyNode3.f1267c || !dependencyNode4.f1267c) {
                            return;
                        }
                        m(iArr, ((DependencyNode) dependencyNode.f1276l.get(0)).f1271g + dependencyNode.f1270f, ((DependencyNode) dependencyNode2.f1276l.get(0)).f1271g - dependencyNode2.f1270f, ((DependencyNode) arrayList.get(0)).f1271g + dependencyNode3.f1270f, ((DependencyNode) dependencyNode4.f1276l.get(0)).f1271g - dependencyNode4.f1270f, f13, i14);
                        fVar.d(iArr[0]);
                        this.f1278b.f1228e.f1281e.d(iArr[1]);
                    } else if (z11 && z13) {
                        if (!dependencyNode.f1267c || !dependencyNode2.f1267c) {
                            return;
                        }
                        float f14 = constraintWidget2.S;
                        int i15 = ((DependencyNode) dependencyNode.f1276l.get(0)).f1271g + dependencyNode.f1270f;
                        int i16 = ((DependencyNode) dependencyNode2.f1276l.get(0)).f1271g - dependencyNode2.f1270f;
                        if (i14 == -1 || i14 == 0) {
                            int iG3 = g(i16 - i15, 0);
                            int i17 = (int) ((iG3 * f14) + 0.5f);
                            int iG4 = g(i17, 1);
                            if (i17 != iG4) {
                                iG3 = (int) ((iG4 / f14) + 0.5f);
                            }
                            fVar.d(iG3);
                            this.f1278b.f1228e.f1281e.d(iG4);
                        } else if (i14 == 1) {
                            int iG5 = g(i16 - i15, 0);
                            int i18 = (int) ((iG5 / f14) + 0.5f);
                            int iG6 = g(i18, 1);
                            if (i18 != iG6) {
                                iG5 = (int) ((iG6 * f14) + 0.5f);
                            }
                            fVar.d(iG5);
                            this.f1278b.f1228e.f1281e.d(iG6);
                        }
                    } else if (z12 && z14) {
                        if (!dependencyNode3.f1267c || !dependencyNode4.f1267c) {
                            return;
                        }
                        float f15 = constraintWidget2.S;
                        int i19 = ((DependencyNode) dependencyNode3.f1276l.get(0)).f1271g + dependencyNode3.f1270f;
                        int i20 = ((DependencyNode) dependencyNode4.f1276l.get(0)).f1271g - dependencyNode4.f1270f;
                        if (i14 == -1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / f15) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * f15) + 0.5f);
                            }
                            fVar.d(iG2);
                            this.f1278b.f1228e.f1281e.d(iG);
                        } else if (i14 == 0) {
                            int iG7 = g(i20 - i19, 1);
                            int i21 = (int) ((iG7 * f15) + 0.5f);
                            int iG8 = g(i21, 0);
                            if (i21 != iG8) {
                                iG7 = (int) ((iG8 / f15) + 0.5f);
                            }
                            fVar.d(iG8);
                            this.f1278b.f1228e.f1281e.d(iG7);
                        } else if (i14 == 1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / f15) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * f15) + 0.5f);
                            }
                            fVar.d(iG2);
                            this.f1278b.f1228e.f1281e.d(iG);
                        }
                    }
                } else {
                    int i22 = constraintWidget2.T;
                    if (i22 != -1) {
                        if (i22 == 0) {
                            f12 = constraintWidget2.f1228e.f1281e.f1271g / constraintWidget2.S;
                            i11 = (int) (f12 + 0.5f);
                        } else if (i22 != 1) {
                            i11 = 0;
                        } else {
                            f10 = constraintWidget2.f1228e.f1281e.f1271g;
                            f11 = constraintWidget2.S;
                        }
                        fVar.d(i11);
                    } else {
                        f10 = constraintWidget2.f1228e.f1281e.f1271g;
                        f11 = constraintWidget2.S;
                    }
                    f12 = f10 * f11;
                    i11 = (int) (f12 + 0.5f);
                    fVar.d(i11);
                }
            }
        }
        if (dependencyNode.f1267c && dependencyNode2.f1267c) {
            if (dependencyNode.f1274j && dependencyNode2.f1274j && fVar.f1274j) {
                return;
            }
            if (!fVar.f1274j && this.f1280d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget constraintWidget4 = this.f1278b;
                if (constraintWidget4.f1242l == 0 && !constraintWidget4.x()) {
                    DependencyNode dependencyNode5 = (DependencyNode) dependencyNode.f1276l.get(0);
                    DependencyNode dependencyNode6 = (DependencyNode) dependencyNode2.f1276l.get(0);
                    int i23 = dependencyNode5.f1271g + dependencyNode.f1270f;
                    int i24 = dependencyNode6.f1271g + dependencyNode2.f1270f;
                    dependencyNode.d(i23);
                    dependencyNode2.d(i24);
                    fVar.d(i24 - i23);
                    return;
                }
            }
            if (!fVar.f1274j && this.f1280d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f1277a == 1 && dependencyNode.f1276l.size() > 0 && dependencyNode2.f1276l.size() > 0) {
                int iMin = Math.min((((DependencyNode) dependencyNode2.f1276l.get(0)).f1271g + dependencyNode2.f1270f) - (((DependencyNode) dependencyNode.f1276l.get(0)).f1271g + dependencyNode.f1270f), fVar.f1311m);
                ConstraintWidget constraintWidget5 = this.f1278b;
                int i25 = constraintWidget5.f1248p;
                int iMax = Math.max(constraintWidget5.f1247o, iMin);
                if (i25 > 0) {
                    iMax = Math.min(i25, iMax);
                }
                fVar.d(iMax);
            }
            if (fVar.f1274j) {
                DependencyNode dependencyNode7 = (DependencyNode) dependencyNode.f1276l.get(0);
                DependencyNode dependencyNode8 = (DependencyNode) dependencyNode2.f1276l.get(0);
                int i26 = dependencyNode7.f1271g;
                int i27 = dependencyNode.f1270f + i26;
                int i28 = dependencyNode8.f1271g;
                int i29 = dependencyNode2.f1270f + i28;
                float f16 = this.f1278b.Z;
                if (dependencyNode7 == dependencyNode8) {
                    f16 = 0.5f;
                } else {
                    i26 = i27;
                    i28 = i29;
                }
                dependencyNode.d((int) ((((i28 - i26) - fVar.f1271g) * f16) + i26 + 0.5f));
                dependencyNode2.d(dependencyNode.f1271g + fVar.f1271g);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void d() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        ConstraintWidget constraintWidget3;
        ConstraintWidget constraintWidget4;
        ConstraintWidget constraintWidget5 = this.f1278b;
        boolean z10 = constraintWidget5.f1220a;
        f fVar = this.f1281e;
        if (z10) {
            fVar.d(constraintWidget5.r());
        }
        boolean z11 = fVar.f1274j;
        DependencyNode dependencyNode = this.f1285i;
        DependencyNode dependencyNode2 = this.f1284h;
        if (z11) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f1280d;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour == dimensionBehaviour2 && (((constraintWidget2 = (constraintWidget = this.f1278b).P) != null && constraintWidget2.O[0] == ConstraintWidget.DimensionBehaviour.FIXED) || constraintWidget2.O[0] == dimensionBehaviour2)) {
                WidgetRun.b(dependencyNode2, constraintWidget2.f1226d.f1284h, constraintWidget.D.e());
                WidgetRun.b(dependencyNode, constraintWidget2.f1226d.f1285i, -this.f1278b.F.e());
                return;
            }
        } else {
            ConstraintWidget constraintWidget6 = this.f1278b;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = constraintWidget6.O[0];
            this.f1280d = dimensionBehaviour3;
            if (dimensionBehaviour3 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (dimensionBehaviour3 == dimensionBehaviour4 && (((constraintWidget4 = constraintWidget6.P) != null && constraintWidget4.O[0] == ConstraintWidget.DimensionBehaviour.FIXED) || constraintWidget4.O[0] == dimensionBehaviour4)) {
                    int iR = (constraintWidget4.r() - this.f1278b.D.e()) - this.f1278b.F.e();
                    WidgetRun.b(dependencyNode2, constraintWidget4.f1226d.f1284h, this.f1278b.D.e());
                    WidgetRun.b(dependencyNode, constraintWidget4.f1226d.f1285i, -this.f1278b.F.e());
                    fVar.d(iR);
                    return;
                }
                if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED) {
                    fVar.d(constraintWidget6.r());
                }
            }
        }
        if (fVar.f1274j) {
            ConstraintWidget constraintWidget7 = this.f1278b;
            if (constraintWidget7.f1220a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget7.L;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[0];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f1215f;
                if (constraintAnchor2 != null && constraintAnchorArr[1].f1215f != null) {
                    if (constraintWidget7.x()) {
                        dependencyNode2.f1270f = this.f1278b.L[0].e();
                        dependencyNode.f1270f = -this.f1278b.L[1].e();
                        return;
                    }
                    DependencyNode dependencyNodeH = WidgetRun.h(this.f1278b.L[0]);
                    if (dependencyNodeH != null) {
                        WidgetRun.b(dependencyNode2, dependencyNodeH, this.f1278b.L[0].e());
                    }
                    DependencyNode dependencyNodeH2 = WidgetRun.h(this.f1278b.L[1]);
                    if (dependencyNodeH2 != null) {
                        WidgetRun.b(dependencyNode, dependencyNodeH2, -this.f1278b.L[1].e());
                    }
                    dependencyNode2.f1266b = true;
                    dependencyNode.f1266b = true;
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode dependencyNodeH3 = WidgetRun.h(constraintAnchor);
                    if (dependencyNodeH3 != null) {
                        WidgetRun.b(dependencyNode2, dependencyNodeH3, this.f1278b.L[0].e());
                        WidgetRun.b(dependencyNode, dependencyNode2, fVar.f1271g);
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[1];
                if (constraintAnchor3.f1215f != null) {
                    DependencyNode dependencyNodeH4 = WidgetRun.h(constraintAnchor3);
                    if (dependencyNodeH4 != null) {
                        WidgetRun.b(dependencyNode, dependencyNodeH4, -this.f1278b.L[1].e());
                        WidgetRun.b(dependencyNode2, dependencyNode, -fVar.f1271g);
                        return;
                    }
                    return;
                }
                if ((constraintWidget7 instanceof l1.a) || constraintWidget7.P == null || constraintWidget7.m(ConstraintAnchor.Type.CENTER).f1215f != null) {
                    return;
                }
                ConstraintWidget constraintWidget8 = this.f1278b;
                WidgetRun.b(dependencyNode2, constraintWidget8.P.f1226d.f1284h, constraintWidget8.s());
                WidgetRun.b(dependencyNode, dependencyNode2, fVar.f1271g);
                return;
            }
        }
        if (this.f1280d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget9 = this.f1278b;
            int i10 = constraintWidget9.f1242l;
            if (i10 == 2) {
                ConstraintWidget constraintWidget10 = constraintWidget9.P;
                if (constraintWidget10 != null) {
                    f fVar2 = constraintWidget10.f1228e.f1281e;
                    fVar.f1276l.add(fVar2);
                    fVar2.f1275k.add(fVar);
                    fVar.f1266b = true;
                    fVar.f1275k.add(dependencyNode2);
                    fVar.f1275k.add(dependencyNode);
                }
            } else if (i10 == 3) {
                if (constraintWidget9.f1244m == 3) {
                    dependencyNode2.f1265a = this;
                    dependencyNode.f1265a = this;
                    m mVar = constraintWidget9.f1228e;
                    mVar.f1284h.f1265a = this;
                    mVar.f1285i.f1265a = this;
                    fVar.f1265a = this;
                    if (constraintWidget9.y()) {
                        fVar.f1276l.add(this.f1278b.f1228e.f1281e);
                        this.f1278b.f1228e.f1281e.f1275k.add(fVar);
                        m mVar2 = this.f1278b.f1228e;
                        mVar2.f1281e.f1265a = this;
                        fVar.f1276l.add(mVar2.f1284h);
                        fVar.f1276l.add(this.f1278b.f1228e.f1285i);
                        this.f1278b.f1228e.f1284h.f1275k.add(fVar);
                        this.f1278b.f1228e.f1285i.f1275k.add(fVar);
                    } else if (this.f1278b.x()) {
                        this.f1278b.f1228e.f1281e.f1276l.add(fVar);
                        fVar.f1275k.add(this.f1278b.f1228e.f1281e);
                    } else {
                        this.f1278b.f1228e.f1281e.f1276l.add(fVar);
                    }
                } else {
                    f fVar3 = constraintWidget9.f1228e.f1281e;
                    fVar.f1276l.add(fVar3);
                    fVar3.f1275k.add(fVar);
                    this.f1278b.f1228e.f1284h.f1275k.add(fVar);
                    this.f1278b.f1228e.f1285i.f1275k.add(fVar);
                    fVar.f1266b = true;
                    fVar.f1275k.add(dependencyNode2);
                    fVar.f1275k.add(dependencyNode);
                    dependencyNode2.f1276l.add(fVar);
                    dependencyNode.f1276l.add(fVar);
                }
            }
        }
        ConstraintWidget constraintWidget11 = this.f1278b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget11.L;
        ConstraintAnchor constraintAnchor4 = constraintAnchorArr2[0];
        ConstraintAnchor constraintAnchor5 = constraintAnchor4.f1215f;
        if (constraintAnchor5 != null && constraintAnchorArr2[1].f1215f != null) {
            if (constraintWidget11.x()) {
                dependencyNode2.f1270f = this.f1278b.L[0].e();
                dependencyNode.f1270f = -this.f1278b.L[1].e();
                return;
            }
            DependencyNode dependencyNodeH5 = WidgetRun.h(this.f1278b.L[0]);
            DependencyNode dependencyNodeH6 = WidgetRun.h(this.f1278b.L[1]);
            dependencyNodeH5.b(this);
            dependencyNodeH6.b(this);
            this.f1286j = WidgetRun.RunType.CENTER;
            return;
        }
        if (constraintAnchor5 != null) {
            DependencyNode dependencyNodeH7 = WidgetRun.h(constraintAnchor4);
            if (dependencyNodeH7 != null) {
                WidgetRun.b(dependencyNode2, dependencyNodeH7, this.f1278b.L[0].e());
                c(dependencyNode, dependencyNode2, 1, fVar);
                return;
            }
            return;
        }
        ConstraintAnchor constraintAnchor6 = constraintAnchorArr2[1];
        if (constraintAnchor6.f1215f != null) {
            DependencyNode dependencyNodeH8 = WidgetRun.h(constraintAnchor6);
            if (dependencyNodeH8 != null) {
                WidgetRun.b(dependencyNode, dependencyNodeH8, -this.f1278b.L[1].e());
                c(dependencyNode2, dependencyNode, -1, fVar);
                return;
            }
            return;
        }
        if ((constraintWidget11 instanceof l1.a) || (constraintWidget3 = constraintWidget11.P) == null) {
            return;
        }
        WidgetRun.b(dependencyNode2, constraintWidget3.f1226d.f1284h, constraintWidget11.s());
        c(dependencyNode, dependencyNode2, 1, fVar);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void e() {
        DependencyNode dependencyNode = this.f1284h;
        if (dependencyNode.f1274j) {
            this.f1278b.U = dependencyNode.f1271g;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void f() {
        this.f1279c = null;
        this.f1284h.c();
        this.f1285i.c();
        this.f1281e.c();
        this.f1283g = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final boolean k() {
        return this.f1280d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f1278b.f1242l == 0;
    }

    public final void n() {
        this.f1283g = false;
        DependencyNode dependencyNode = this.f1284h;
        dependencyNode.c();
        dependencyNode.f1274j = false;
        DependencyNode dependencyNode2 = this.f1285i;
        dependencyNode2.c();
        dependencyNode2.f1274j = false;
        this.f1281e.f1274j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f1278b.f1227d0;
    }
}
