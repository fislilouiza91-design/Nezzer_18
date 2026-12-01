package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class WidgetRun implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ConstraintWidget f1278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f1279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ConstraintWidget.DimensionBehaviour f1280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f1281e = new f(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1282f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1283g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DependencyNode f1284h = new DependencyNode(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DependencyNode f1285i = new DependencyNode(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RunType f1286j = RunType.NONE;

    public enum RunType {
        NONE,
        START,
        END,
        CENTER
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1287a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f1287a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1287a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1287a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1287a[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1287a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.f1278b = constraintWidget;
    }

    public static void b(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i10) {
        dependencyNode.f1276l.add(dependencyNode2);
        dependencyNode.f1270f = i10;
        dependencyNode2.f1275k.add(dependencyNode);
    }

    public static DependencyNode h(ConstraintAnchor constraintAnchor) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f1215f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f1213d;
        int i10 = a.f1287a[constraintAnchor2.f1214e.ordinal()];
        if (i10 == 1) {
            return constraintWidget.f1226d.f1284h;
        }
        if (i10 == 2) {
            return constraintWidget.f1226d.f1285i;
        }
        if (i10 == 3) {
            return constraintWidget.f1228e.f1284h;
        }
        if (i10 == 4) {
            return constraintWidget.f1228e.f1317k;
        }
        if (i10 != 5) {
            return null;
        }
        return constraintWidget.f1228e.f1285i;
    }

    public static DependencyNode i(ConstraintAnchor constraintAnchor, int i10) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f1215f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f1213d;
        WidgetRun widgetRun = i10 == 0 ? constraintWidget.f1226d : constraintWidget.f1228e;
        int i11 = a.f1287a[constraintAnchor2.f1214e.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return widgetRun.f1285i;
        }
        return widgetRun.f1284h;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.d
    public void a(d dVar) {
    }

    public final void c(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i10, f fVar) {
        dependencyNode.f1276l.add(dependencyNode2);
        dependencyNode.f1276l.add(this.f1281e);
        dependencyNode.f1272h = i10;
        dependencyNode.f1273i = fVar;
        dependencyNode2.f1275k.add(dependencyNode);
        fVar.f1275k.add(dependencyNode);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i10, int i11) {
        if (i11 == 0) {
            ConstraintWidget constraintWidget = this.f1278b;
            int i12 = constraintWidget.f1248p;
            int iMax = Math.max(constraintWidget.f1247o, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax != i10) {
                return iMax;
            }
        } else {
            ConstraintWidget constraintWidget2 = this.f1278b;
            int i13 = constraintWidget2.f1251s;
            int iMax2 = Math.max(constraintWidget2.f1250r, i10);
            if (i13 > 0) {
                iMax2 = Math.min(i13, i10);
            }
            if (iMax2 != i10) {
                return iMax2;
            }
        }
        return i10;
    }

    public long j() {
        f fVar = this.f1281e;
        if (fVar.f1274j) {
            return fVar.f1271g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code duplicated, block: B:29:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    public final void l(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i10) {
        f fVar;
        float f10;
        int i11;
        DependencyNode dependencyNodeH = h(constraintAnchor);
        DependencyNode dependencyNodeH2 = h(constraintAnchor2);
        if (dependencyNodeH.f1274j && dependencyNodeH2.f1274j) {
            int iE = constraintAnchor.e() + dependencyNodeH.f1271g;
            int iE2 = dependencyNodeH2.f1271g - constraintAnchor2.e();
            int i12 = iE2 - iE;
            f fVar2 = this.f1281e;
            if (!fVar2.f1274j) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f1280d;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour == dimensionBehaviour2) {
                    int i13 = this.f1277a;
                    if (i13 == 0) {
                        fVar2.d(g(i12, i10));
                    } else if (i13 == 1) {
                        fVar2.d(Math.min(g(fVar2.f1311m, i10), i12));
                    } else if (i13 == 2) {
                        ConstraintWidget constraintWidget = this.f1278b;
                        ConstraintWidget constraintWidget2 = constraintWidget.P;
                        if (constraintWidget2 != null) {
                            f fVar3 = (i10 == 0 ? constraintWidget2.f1226d : constraintWidget2.f1228e).f1281e;
                            if (fVar3.f1274j) {
                                fVar2.d(g((int) ((fVar3.f1271g * (i10 == 0 ? constraintWidget.f1249q : constraintWidget.f1252t)) + 0.5f), i10));
                            }
                        }
                    } else if (i13 == 3) {
                        ConstraintWidget constraintWidget3 = this.f1278b;
                        WidgetRun widgetRun = constraintWidget3.f1226d;
                        if (widgetRun.f1280d == dimensionBehaviour2 && widgetRun.f1277a == 3) {
                            m mVar = constraintWidget3.f1228e;
                            if (mVar.f1280d != dimensionBehaviour2 || mVar.f1277a != 3) {
                                if (i10 == 0) {
                                    widgetRun = constraintWidget3.f1228e;
                                }
                                fVar = widgetRun.f1281e;
                                if (fVar.f1274j) {
                                    f10 = constraintWidget3.S;
                                    if (i10 == 1) {
                                        i11 = (int) ((fVar.f1271g / f10) + 0.5f);
                                    } else {
                                        i11 = (int) ((f10 * fVar.f1271g) + 0.5f);
                                    }
                                    fVar2.d(i11);
                                }
                            }
                        } else {
                            if (i10 == 0) {
                                widgetRun = constraintWidget3.f1228e;
                            }
                            fVar = widgetRun.f1281e;
                            if (fVar.f1274j) {
                                f10 = constraintWidget3.S;
                                if (i10 == 1) {
                                    i11 = (int) ((fVar.f1271g / f10) + 0.5f);
                                } else {
                                    i11 = (int) ((f10 * fVar.f1271g) + 0.5f);
                                }
                                fVar2.d(i11);
                            }
                        }
                    }
                }
            }
            if (fVar2.f1274j) {
                int i14 = fVar2.f1271g;
                DependencyNode dependencyNode = this.f1285i;
                DependencyNode dependencyNode2 = this.f1284h;
                if (i14 == i12) {
                    dependencyNode2.d(iE);
                    dependencyNode.d(iE2);
                    return;
                }
                ConstraintWidget constraintWidget4 = this.f1278b;
                float f11 = i10 == 0 ? constraintWidget4.Z : constraintWidget4.f1221a0;
                if (dependencyNodeH == dependencyNodeH2) {
                    iE = dependencyNodeH.f1271g;
                    iE2 = dependencyNodeH2.f1271g;
                    f11 = 0.5f;
                }
                dependencyNode2.d((int) ((((iE2 - iE) - i14) * f11) + iE + 0.5f));
                dependencyNode.d(dependencyNode2.f1271g + fVar2.f1271g);
            }
        }
    }
}
