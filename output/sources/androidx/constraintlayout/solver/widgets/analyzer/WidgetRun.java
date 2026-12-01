package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class WidgetRun implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ConstraintWidget f1806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f1807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ConstraintWidget.DimensionBehaviour f1808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f1809e = new f(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1810f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1811g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DependencyNode f1812h = new DependencyNode(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DependencyNode f1813i = new DependencyNode(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RunType f1814j = RunType.NONE;

    public enum RunType {
        NONE,
        START,
        END,
        CENTER
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1815a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f1815a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1815a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1815a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1815a[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1815a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.f1806b = constraintWidget;
    }

    public static void b(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i12) {
        dependencyNode.f1804l.add(dependencyNode2);
        dependencyNode.f1798f = i12;
        dependencyNode2.f1803k.add(dependencyNode);
    }

    public static DependencyNode h(ConstraintAnchor constraintAnchor) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f1743f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f1741d;
        int i12 = a.f1815a[constraintAnchor2.f1742e.ordinal()];
        if (i12 == 1) {
            return constraintWidget.f1754d.f1812h;
        }
        if (i12 == 2) {
            return constraintWidget.f1754d.f1813i;
        }
        if (i12 == 3) {
            return constraintWidget.f1756e.f1812h;
        }
        if (i12 == 4) {
            return constraintWidget.f1756e.f1845k;
        }
        if (i12 != 5) {
            return null;
        }
        return constraintWidget.f1756e.f1813i;
    }

    public static DependencyNode i(ConstraintAnchor constraintAnchor, int i12) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f1743f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f1741d;
        WidgetRun widgetRun = i12 == 0 ? constraintWidget.f1754d : constraintWidget.f1756e;
        int i13 = a.f1815a[constraintAnchor2.f1742e.ordinal()];
        if (i13 != 1) {
            if (i13 != 2) {
                if (i13 != 3) {
                    if (i13 != 5) {
                        return null;
                    }
                }
            }
            return widgetRun.f1813i;
        }
        return widgetRun.f1812h;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.d
    public void a(d dVar) {
    }

    public final void c(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i12, f fVar) {
        dependencyNode.f1804l.add(dependencyNode2);
        dependencyNode.f1804l.add(this.f1809e);
        dependencyNode.f1800h = i12;
        dependencyNode.f1801i = fVar;
        dependencyNode2.f1803k.add(dependencyNode);
        fVar.f1803k.add(dependencyNode);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i12, int i13) {
        if (i13 == 0) {
            ConstraintWidget constraintWidget = this.f1806b;
            int i14 = constraintWidget.f1776p;
            int iMax = Math.max(constraintWidget.f1775o, i12);
            if (i14 > 0) {
                iMax = Math.min(i14, i12);
            }
            if (iMax != i12) {
                return iMax;
            }
        } else {
            ConstraintWidget constraintWidget2 = this.f1806b;
            int i15 = constraintWidget2.f1779s;
            int iMax2 = Math.max(constraintWidget2.f1778r, i12);
            if (i15 > 0) {
                iMax2 = Math.min(i15, i12);
            }
            if (iMax2 != i12) {
                return iMax2;
            }
        }
        return i12;
    }

    public long j() {
        f fVar = this.f1809e;
        if (fVar.f1802j) {
            return fVar.f1799g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code duplicated, block: B:29:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    public final void l(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i12) {
        f fVar;
        float f12;
        int i13;
        DependencyNode dependencyNodeH = h(constraintAnchor);
        DependencyNode dependencyNodeH2 = h(constraintAnchor2);
        if (dependencyNodeH.f1802j && dependencyNodeH2.f1802j) {
            int iE = constraintAnchor.e() + dependencyNodeH.f1799g;
            int iE2 = dependencyNodeH2.f1799g - constraintAnchor2.e();
            int i14 = iE2 - iE;
            f fVar2 = this.f1809e;
            if (!fVar2.f1802j) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f1808d;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour == dimensionBehaviour2) {
                    int i15 = this.f1805a;
                    if (i15 == 0) {
                        fVar2.d(g(i14, i12));
                    } else if (i15 == 1) {
                        fVar2.d(Math.min(g(fVar2.f1839m, i12), i14));
                    } else if (i15 == 2) {
                        ConstraintWidget constraintWidget = this.f1806b;
                        ConstraintWidget constraintWidget2 = constraintWidget.P;
                        if (constraintWidget2 != null) {
                            f fVar3 = (i12 == 0 ? constraintWidget2.f1754d : constraintWidget2.f1756e).f1809e;
                            if (fVar3.f1802j) {
                                fVar2.d(g((int) ((fVar3.f1799g * (i12 == 0 ? constraintWidget.f1777q : constraintWidget.f1780t)) + 0.5f), i12));
                            }
                        }
                    } else if (i15 == 3) {
                        ConstraintWidget constraintWidget3 = this.f1806b;
                        WidgetRun widgetRun = constraintWidget3.f1754d;
                        if (widgetRun.f1808d == dimensionBehaviour2 && widgetRun.f1805a == 3) {
                            m mVar = constraintWidget3.f1756e;
                            if (mVar.f1808d != dimensionBehaviour2 || mVar.f1805a != 3) {
                                if (i12 == 0) {
                                    widgetRun = constraintWidget3.f1756e;
                                }
                                fVar = widgetRun.f1809e;
                                if (fVar.f1802j) {
                                    f12 = constraintWidget3.S;
                                    if (i12 == 1) {
                                        i13 = (int) ((fVar.f1799g / f12) + 0.5f);
                                    } else {
                                        i13 = (int) ((f12 * fVar.f1799g) + 0.5f);
                                    }
                                    fVar2.d(i13);
                                }
                            }
                        } else {
                            if (i12 == 0) {
                                widgetRun = constraintWidget3.f1756e;
                            }
                            fVar = widgetRun.f1809e;
                            if (fVar.f1802j) {
                                f12 = constraintWidget3.S;
                                if (i12 == 1) {
                                    i13 = (int) ((fVar.f1799g / f12) + 0.5f);
                                } else {
                                    i13 = (int) ((f12 * fVar.f1799g) + 0.5f);
                                }
                                fVar2.d(i13);
                            }
                        }
                    }
                }
            }
            if (fVar2.f1802j) {
                int i16 = fVar2.f1799g;
                DependencyNode dependencyNode = this.f1813i;
                DependencyNode dependencyNode2 = this.f1812h;
                if (i16 == i14) {
                    dependencyNode2.d(iE);
                    dependencyNode.d(iE2);
                    return;
                }
                ConstraintWidget constraintWidget4 = this.f1806b;
                float f13 = i12 == 0 ? constraintWidget4.Z : constraintWidget4.f1749a0;
                if (dependencyNodeH == dependencyNodeH2) {
                    iE = dependencyNodeH.f1799g;
                    iE2 = dependencyNodeH2.f1799g;
                    f13 = 0.5f;
                }
                dependencyNode2.d((int) ((((iE2 - iE) - i16) * f13) + iE + 0.5f));
                dependencyNode.d(dependencyNode2.f1799g + fVar2.f1799g);
            }
        }
    }
}
