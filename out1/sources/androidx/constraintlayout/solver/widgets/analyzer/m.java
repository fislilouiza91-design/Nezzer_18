package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m extends WidgetRun {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DependencyNode f1317k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.constraintlayout.solver.widgets.analyzer.a f1318l;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1319a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f1319a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1319a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1319a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public m(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        DependencyNode dependencyNode = new DependencyNode(this);
        this.f1317k = dependencyNode;
        this.f1318l = null;
        this.f1284h.f1269e = DependencyNode.Type.TOP;
        this.f1285i.f1269e = DependencyNode.Type.BOTTOM;
        dependencyNode.f1269e = DependencyNode.Type.BASELINE;
        this.f1282f = 1;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.d
    public final void a(d dVar) {
        float f10;
        float f11;
        float f12;
        int i10;
        if (a.f1319a[this.f1286j.ordinal()] == 3) {
            ConstraintWidget constraintWidget = this.f1278b;
            l(constraintWidget.E, constraintWidget.G, 1);
            return;
        }
        f fVar = this.f1281e;
        if (fVar.f1267c && !fVar.f1274j && this.f1280d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = this.f1278b;
            int i11 = constraintWidget2.f1244m;
            if (i11 == 2) {
                ConstraintWidget constraintWidget3 = constraintWidget2.P;
                if (constraintWidget3 != null) {
                    f fVar2 = constraintWidget3.f1228e.f1281e;
                    if (fVar2.f1274j) {
                        fVar.d((int) ((fVar2.f1271g * constraintWidget2.f1252t) + 0.5f));
                    }
                }
            } else if (i11 == 3) {
                f fVar3 = constraintWidget2.f1226d.f1281e;
                if (fVar3.f1274j) {
                    int i12 = constraintWidget2.T;
                    if (i12 != -1) {
                        if (i12 == 0) {
                            f12 = fVar3.f1271g * constraintWidget2.S;
                            i10 = (int) (f12 + 0.5f);
                        } else if (i12 != 1) {
                            i10 = 0;
                        } else {
                            f10 = fVar3.f1271g;
                            f11 = constraintWidget2.S;
                        }
                        fVar.d(i10);
                    } else {
                        f10 = fVar3.f1271g;
                        f11 = constraintWidget2.S;
                    }
                    f12 = f10 / f11;
                    i10 = (int) (f12 + 0.5f);
                    fVar.d(i10);
                }
            }
        }
        DependencyNode dependencyNode = this.f1284h;
        if (dependencyNode.f1267c) {
            DependencyNode dependencyNode2 = this.f1285i;
            if (dependencyNode2.f1267c) {
                if (dependencyNode.f1274j && dependencyNode2.f1274j && fVar.f1274j) {
                    return;
                }
                if (!fVar.f1274j && this.f1280d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget4 = this.f1278b;
                    if (constraintWidget4.f1242l == 0 && !constraintWidget4.y()) {
                        DependencyNode dependencyNode3 = (DependencyNode) dependencyNode.f1276l.get(0);
                        DependencyNode dependencyNode4 = (DependencyNode) dependencyNode2.f1276l.get(0);
                        int i13 = dependencyNode3.f1271g + dependencyNode.f1270f;
                        int i14 = dependencyNode4.f1271g + dependencyNode2.f1270f;
                        dependencyNode.d(i13);
                        dependencyNode2.d(i14);
                        fVar.d(i14 - i13);
                        return;
                    }
                }
                if (!fVar.f1274j && this.f1280d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f1277a == 1 && dependencyNode.f1276l.size() > 0 && dependencyNode2.f1276l.size() > 0) {
                    DependencyNode dependencyNode5 = (DependencyNode) dependencyNode.f1276l.get(0);
                    int i15 = (((DependencyNode) dependencyNode2.f1276l.get(0)).f1271g + dependencyNode2.f1270f) - (dependencyNode5.f1271g + dependencyNode.f1270f);
                    int i16 = fVar.f1311m;
                    if (i15 < i16) {
                        fVar.d(i15);
                    } else {
                        fVar.d(i16);
                    }
                }
                if (fVar.f1274j && dependencyNode.f1276l.size() > 0 && dependencyNode2.f1276l.size() > 0) {
                    DependencyNode dependencyNode6 = (DependencyNode) dependencyNode.f1276l.get(0);
                    DependencyNode dependencyNode7 = (DependencyNode) dependencyNode2.f1276l.get(0);
                    int i17 = dependencyNode6.f1271g;
                    int i18 = dependencyNode.f1270f + i17;
                    int i19 = dependencyNode7.f1271g;
                    int i20 = dependencyNode2.f1270f + i19;
                    float f13 = this.f1278b.f1221a0;
                    if (dependencyNode6 == dependencyNode7) {
                        f13 = 0.5f;
                    } else {
                        i17 = i18;
                        i19 = i20;
                    }
                    dependencyNode.d((int) ((((i19 - i17) - fVar.f1271g) * f13) + i17 + 0.5f));
                    dependencyNode2.d(dependencyNode.f1271g + fVar.f1271g);
                }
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
            fVar.d(constraintWidget5.o());
        }
        boolean z11 = fVar.f1274j;
        DependencyNode dependencyNode = this.f1285i;
        DependencyNode dependencyNode2 = this.f1284h;
        if (!z11) {
            ConstraintWidget constraintWidget6 = this.f1278b;
            this.f1280d = constraintWidget6.O[1];
            if (constraintWidget6.f1257y) {
                this.f1318l = new androidx.constraintlayout.solver.widgets.analyzer.a(this);
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f1280d;
            if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (constraintWidget4 = this.f1278b.P) != null && constraintWidget4.O[1] == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int iO = (constraintWidget4.o() - this.f1278b.E.e()) - this.f1278b.G.e();
                    WidgetRun.b(dependencyNode2, constraintWidget4.f1228e.f1284h, this.f1278b.E.e());
                    WidgetRun.b(dependencyNode, constraintWidget4.f1228e.f1285i, -this.f1278b.G.e());
                    fVar.d(iO);
                    return;
                }
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED) {
                    fVar.d(this.f1278b.o());
                }
            }
        } else if (this.f1280d == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (constraintWidget2 = (constraintWidget = this.f1278b).P) != null && constraintWidget2.O[1] == ConstraintWidget.DimensionBehaviour.FIXED) {
            WidgetRun.b(dependencyNode2, constraintWidget2.f1228e.f1284h, constraintWidget.E.e());
            WidgetRun.b(dependencyNode, constraintWidget2.f1228e.f1285i, -this.f1278b.G.e());
            return;
        }
        boolean z12 = fVar.f1274j;
        DependencyNode dependencyNode3 = this.f1317k;
        if (z12) {
            ConstraintWidget constraintWidget7 = this.f1278b;
            if (constraintWidget7.f1220a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget7.L;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[2];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f1215f;
                if (constraintAnchor2 != null && constraintAnchorArr[3].f1215f != null) {
                    if (constraintWidget7.y()) {
                        dependencyNode2.f1270f = this.f1278b.L[2].e();
                        dependencyNode.f1270f = -this.f1278b.L[3].e();
                    } else {
                        DependencyNode dependencyNodeH = WidgetRun.h(this.f1278b.L[2]);
                        if (dependencyNodeH != null) {
                            WidgetRun.b(dependencyNode2, dependencyNodeH, this.f1278b.L[2].e());
                        }
                        DependencyNode dependencyNodeH2 = WidgetRun.h(this.f1278b.L[3]);
                        if (dependencyNodeH2 != null) {
                            WidgetRun.b(dependencyNode, dependencyNodeH2, -this.f1278b.L[3].e());
                        }
                        dependencyNode2.f1266b = true;
                        dependencyNode.f1266b = true;
                    }
                    ConstraintWidget constraintWidget8 = this.f1278b;
                    if (constraintWidget8.f1257y) {
                        WidgetRun.b(dependencyNode3, dependencyNode2, constraintWidget8.W);
                        return;
                    }
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode dependencyNodeH3 = WidgetRun.h(constraintAnchor);
                    if (dependencyNodeH3 != null) {
                        WidgetRun.b(dependencyNode2, dependencyNodeH3, this.f1278b.L[2].e());
                        WidgetRun.b(dependencyNode, dependencyNode2, fVar.f1271g);
                        ConstraintWidget constraintWidget9 = this.f1278b;
                        if (constraintWidget9.f1257y) {
                            WidgetRun.b(dependencyNode3, dependencyNode2, constraintWidget9.W);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[3];
                if (constraintAnchor3.f1215f != null) {
                    DependencyNode dependencyNodeH4 = WidgetRun.h(constraintAnchor3);
                    if (dependencyNodeH4 != null) {
                        WidgetRun.b(dependencyNode, dependencyNodeH4, -this.f1278b.L[3].e());
                        WidgetRun.b(dependencyNode2, dependencyNode, -fVar.f1271g);
                    }
                    ConstraintWidget constraintWidget10 = this.f1278b;
                    if (constraintWidget10.f1257y) {
                        WidgetRun.b(dependencyNode3, dependencyNode2, constraintWidget10.W);
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor4 = constraintAnchorArr[4];
                if (constraintAnchor4.f1215f != null) {
                    DependencyNode dependencyNodeH5 = WidgetRun.h(constraintAnchor4);
                    if (dependencyNodeH5 != null) {
                        WidgetRun.b(dependencyNode3, dependencyNodeH5, 0);
                        WidgetRun.b(dependencyNode2, dependencyNode3, -this.f1278b.W);
                        WidgetRun.b(dependencyNode, dependencyNode2, fVar.f1271g);
                        return;
                    }
                    return;
                }
                if ((constraintWidget7 instanceof l1.a) || constraintWidget7.P == null || constraintWidget7.m(ConstraintAnchor.Type.CENTER).f1215f != null) {
                    return;
                }
                ConstraintWidget constraintWidget11 = this.f1278b;
                WidgetRun.b(dependencyNode2, constraintWidget11.P.f1228e.f1284h, constraintWidget11.t());
                WidgetRun.b(dependencyNode, dependencyNode2, fVar.f1271g);
                ConstraintWidget constraintWidget12 = this.f1278b;
                if (constraintWidget12.f1257y) {
                    WidgetRun.b(dependencyNode3, dependencyNode2, constraintWidget12.W);
                    return;
                }
                return;
            }
        }
        if (z12 || this.f1280d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            fVar.b(this);
        } else {
            ConstraintWidget constraintWidget13 = this.f1278b;
            int i10 = constraintWidget13.f1244m;
            if (i10 == 2) {
                ConstraintWidget constraintWidget14 = constraintWidget13.P;
                if (constraintWidget14 != null) {
                    f fVar2 = constraintWidget14.f1228e.f1281e;
                    fVar.f1276l.add(fVar2);
                    fVar2.f1275k.add(fVar);
                    fVar.f1266b = true;
                    fVar.f1275k.add(dependencyNode2);
                    fVar.f1275k.add(dependencyNode);
                }
            } else if (i10 == 3 && !constraintWidget13.y()) {
                ConstraintWidget constraintWidget15 = this.f1278b;
                if (constraintWidget15.f1242l != 3) {
                    f fVar3 = constraintWidget15.f1226d.f1281e;
                    fVar.f1276l.add(fVar3);
                    fVar3.f1275k.add(fVar);
                    fVar.f1266b = true;
                    fVar.f1275k.add(dependencyNode2);
                    fVar.f1275k.add(dependencyNode);
                }
            }
        }
        ConstraintWidget constraintWidget16 = this.f1278b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget16.L;
        ConstraintAnchor constraintAnchor5 = constraintAnchorArr2[2];
        ConstraintAnchor constraintAnchor6 = constraintAnchor5.f1215f;
        if (constraintAnchor6 != null && constraintAnchorArr2[3].f1215f != null) {
            if (constraintWidget16.y()) {
                dependencyNode2.f1270f = this.f1278b.L[2].e();
                dependencyNode.f1270f = -this.f1278b.L[3].e();
            } else {
                DependencyNode dependencyNodeH6 = WidgetRun.h(this.f1278b.L[2]);
                DependencyNode dependencyNodeH7 = WidgetRun.h(this.f1278b.L[3]);
                dependencyNodeH6.b(this);
                dependencyNodeH7.b(this);
                this.f1286j = WidgetRun.RunType.CENTER;
            }
            if (this.f1278b.f1257y) {
                c(dependencyNode3, dependencyNode2, 1, this.f1318l);
            }
        } else if (constraintAnchor6 != null) {
            DependencyNode dependencyNodeH8 = WidgetRun.h(constraintAnchor5);
            if (dependencyNodeH8 != null) {
                WidgetRun.b(dependencyNode2, dependencyNodeH8, this.f1278b.L[2].e());
                c(dependencyNode, dependencyNode2, 1, fVar);
                if (this.f1278b.f1257y) {
                    c(dependencyNode3, dependencyNode2, 1, this.f1318l);
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = this.f1280d;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour2 == dimensionBehaviour3) {
                    ConstraintWidget constraintWidget17 = this.f1278b;
                    if (constraintWidget17.S > 0.0f) {
                        k kVar = constraintWidget17.f1226d;
                        if (kVar.f1280d == dimensionBehaviour3) {
                            kVar.f1281e.f1275k.add(fVar);
                            fVar.f1276l.add(this.f1278b.f1226d.f1281e);
                            fVar.f1265a = this;
                        }
                    }
                }
            }
        } else {
            ConstraintAnchor constraintAnchor7 = constraintAnchorArr2[3];
            if (constraintAnchor7.f1215f != null) {
                DependencyNode dependencyNodeH9 = WidgetRun.h(constraintAnchor7);
                if (dependencyNodeH9 != null) {
                    WidgetRun.b(dependencyNode, dependencyNodeH9, -this.f1278b.L[3].e());
                    c(dependencyNode2, dependencyNode, -1, fVar);
                    if (this.f1278b.f1257y) {
                        c(dependencyNode3, dependencyNode2, 1, this.f1318l);
                    }
                }
            } else {
                ConstraintAnchor constraintAnchor8 = constraintAnchorArr2[4];
                if (constraintAnchor8.f1215f != null) {
                    DependencyNode dependencyNodeH10 = WidgetRun.h(constraintAnchor8);
                    if (dependencyNodeH10 != null) {
                        WidgetRun.b(dependencyNode3, dependencyNodeH10, 0);
                        c(dependencyNode2, dependencyNode3, -1, this.f1318l);
                        c(dependencyNode, dependencyNode2, 1, fVar);
                    }
                } else if (!(constraintWidget16 instanceof l1.a) && (constraintWidget3 = constraintWidget16.P) != null) {
                    WidgetRun.b(dependencyNode2, constraintWidget3.f1228e.f1284h, constraintWidget16.t());
                    c(dependencyNode, dependencyNode2, 1, fVar);
                    if (this.f1278b.f1257y) {
                        c(dependencyNode3, dependencyNode2, 1, this.f1318l);
                    }
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = this.f1280d;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour4 == dimensionBehaviour5) {
                        ConstraintWidget constraintWidget18 = this.f1278b;
                        if (constraintWidget18.S > 0.0f) {
                            k kVar2 = constraintWidget18.f1226d;
                            if (kVar2.f1280d == dimensionBehaviour5) {
                                kVar2.f1281e.f1275k.add(fVar);
                                fVar.f1276l.add(this.f1278b.f1226d.f1281e);
                                fVar.f1265a = this;
                            }
                        }
                    }
                }
            }
        }
        if (fVar.f1276l.size() == 0) {
            fVar.f1267c = true;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void e() {
        DependencyNode dependencyNode = this.f1284h;
        if (dependencyNode.f1274j) {
            this.f1278b.V = dependencyNode.f1271g;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void f() {
        this.f1279c = null;
        this.f1284h.c();
        this.f1285i.c();
        this.f1317k.c();
        this.f1281e.c();
        this.f1283g = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final boolean k() {
        return this.f1280d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f1278b.f1244m == 0;
    }

    public final void m() {
        this.f1283g = false;
        DependencyNode dependencyNode = this.f1284h;
        dependencyNode.c();
        dependencyNode.f1274j = false;
        DependencyNode dependencyNode2 = this.f1285i;
        dependencyNode2.c();
        dependencyNode2.f1274j = false;
        DependencyNode dependencyNode3 = this.f1317k;
        dependencyNode3.c();
        dependencyNode3.f1274j = false;
        this.f1281e.f1274j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f1278b.f1227d0;
    }
}
