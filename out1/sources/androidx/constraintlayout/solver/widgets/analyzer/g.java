package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b.a f1312a = new b.a();

    public static boolean a(ConstraintWidget constraintWidget) {
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.O;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
        ConstraintWidget constraintWidget2 = constraintWidget.P;
        androidx.constraintlayout.solver.widgets.d dVar = constraintWidget2 != null ? (androidx.constraintlayout.solver.widgets.d) constraintWidget2 : null;
        if (dVar != null) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = dVar.O[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (dVar != null) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = dVar.O[1];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.FIXED;
        boolean z10 = dimensionBehaviour == dimensionBehaviour7 || dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f1242l == 0 && constraintWidget.S == 0.0f && constraintWidget.u(0)) || constraintWidget.A();
        boolean z11 = dimensionBehaviour2 == dimensionBehaviour7 || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f1244m == 0 && constraintWidget.S == 0.0f && constraintWidget.u(1)) || constraintWidget.B();
        return (constraintWidget.S > 0.0f && (z10 || z11)) || (z10 && z11);
    }

    public static void b(ConstraintWidget constraintWidget, b.InterfaceC0010b interfaceC0010b, boolean z10) {
        HashSet<ConstraintAnchor> hashSet;
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        ConstraintAnchor constraintAnchor5;
        if (!(constraintWidget instanceof androidx.constraintlayout.solver.widgets.d) && constraintWidget.z() && a(constraintWidget)) {
            androidx.constraintlayout.solver.widgets.d.T(constraintWidget, interfaceC0010b, new b.a());
        }
        ConstraintAnchor constraintAnchorM = constraintWidget.m(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor constraintAnchorM2 = constraintWidget.m(ConstraintAnchor.Type.RIGHT);
        int iD = constraintAnchorM.d();
        int iD2 = constraintAnchorM2.d();
        HashSet<ConstraintAnchor> hashSet2 = constraintAnchorM.f1210a;
        char c10 = 0;
        if (hashSet2 != null && constraintAnchorM.f1212c) {
            for (ConstraintAnchor constraintAnchor6 : hashSet2) {
                ConstraintWidget constraintWidget2 = constraintAnchor6.f1213d;
                boolean zA = a(constraintWidget2);
                if (constraintWidget2.z() && zA) {
                    androidx.constraintlayout.solver.widgets.d.T(constraintWidget2, interfaceC0010b, new b.a());
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = constraintWidget2.O[c10];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                ConstraintAnchor constraintAnchor7 = constraintWidget2.D;
                ConstraintAnchor constraintAnchor8 = constraintWidget2.F;
                if (dimensionBehaviour != dimensionBehaviour2 || zA) {
                    if (!constraintWidget2.z()) {
                        if (constraintAnchor6 == constraintAnchor7 && constraintAnchor8.f1215f == null) {
                            int iE = constraintAnchor7.e() + iD;
                            constraintWidget2.G(iE, constraintWidget2.r() + iE);
                            b(constraintWidget2, interfaceC0010b, z10);
                        } else if (constraintAnchor6 == constraintAnchor8 && constraintAnchor7.f1215f == null) {
                            int iE2 = iD - constraintAnchor8.e();
                            constraintWidget2.G(iE2 - constraintWidget2.r(), iE2);
                            b(constraintWidget2, interfaceC0010b, z10);
                        } else if (constraintAnchor6 == constraintAnchor7 && (constraintAnchor3 = constraintAnchor8.f1215f) != null && constraintAnchor3.f1212c && !constraintWidget2.x()) {
                            c(constraintWidget2, interfaceC0010b, z10);
                        }
                    }
                } else if (dimensionBehaviour == dimensionBehaviour2 && constraintWidget2.f1248p >= 0 && constraintWidget2.f1247o >= 0 && ((constraintWidget2.f1225c0 == 8 || (constraintWidget2.f1242l == 0 && constraintWidget2.S == 0.0f)) && !constraintWidget2.x() && !constraintWidget2.A && (((constraintAnchor6 == constraintAnchor7 && (constraintAnchor5 = constraintAnchor8.f1215f) != null && constraintAnchor5.f1212c) || (constraintAnchor6 == constraintAnchor8 && (constraintAnchor4 = constraintAnchor7.f1215f) != null && constraintAnchor4.f1212c)) && !constraintWidget2.x()))) {
                    d(constraintWidget, interfaceC0010b, constraintWidget2, z10);
                }
                c10 = 0;
            }
        }
        if ((constraintWidget instanceof androidx.constraintlayout.solver.widgets.f) || (hashSet = constraintAnchorM2.f1210a) == null || !constraintAnchorM2.f1212c) {
            return;
        }
        Iterator<ConstraintAnchor> it = hashSet.iterator();
        while (it.hasNext()) {
            ConstraintAnchor next = it.next();
            ConstraintWidget constraintWidget3 = next.f1213d;
            boolean zA2 = a(constraintWidget3);
            if (constraintWidget3.z() && zA2) {
                androidx.constraintlayout.solver.widgets.d.T(constraintWidget3, interfaceC0010b, new b.a());
            }
            ConstraintAnchor constraintAnchor9 = constraintWidget3.D;
            ConstraintAnchor constraintAnchor10 = constraintWidget3.F;
            boolean z11 = (next == constraintAnchor9 && (constraintAnchor2 = constraintAnchor10.f1215f) != null && constraintAnchor2.f1212c) || (next == constraintAnchor10 && (constraintAnchor = constraintAnchor9.f1215f) != null && constraintAnchor.f1212c);
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = constraintWidget3.O[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (dimensionBehaviour3 != dimensionBehaviour4 || zA2) {
                if (!constraintWidget3.z()) {
                    if (next == constraintAnchor9 && constraintAnchor10.f1215f == null) {
                        int iE3 = constraintAnchor9.e() + iD2;
                        constraintWidget3.G(iE3, constraintWidget3.r() + iE3);
                        b(constraintWidget3, interfaceC0010b, z10);
                    } else if (next == constraintAnchor10 && constraintAnchor9.f1215f == null) {
                        int iE4 = iD2 - constraintAnchor10.e();
                        constraintWidget3.G(iE4 - constraintWidget3.r(), iE4);
                        b(constraintWidget3, interfaceC0010b, z10);
                    } else if (z11 && !constraintWidget3.x()) {
                        c(constraintWidget3, interfaceC0010b, z10);
                    }
                }
            } else if (dimensionBehaviour3 == dimensionBehaviour4 && constraintWidget3.f1248p >= 0 && constraintWidget3.f1247o >= 0 && (constraintWidget3.f1225c0 == 8 || (constraintWidget3.f1242l == 0 && constraintWidget3.S == 0.0f))) {
                if (!constraintWidget3.x() && !constraintWidget3.A && z11 && !constraintWidget3.x()) {
                    d(constraintWidget, interfaceC0010b, constraintWidget3, z10);
                }
            }
        }
    }

    public static void c(ConstraintWidget constraintWidget, b.InterfaceC0010b interfaceC0010b, boolean z10) {
        float f10 = constraintWidget.Z;
        ConstraintAnchor constraintAnchor = constraintWidget.D;
        int iD = constraintAnchor.f1215f.d();
        ConstraintAnchor constraintAnchor2 = constraintWidget.F;
        int iD2 = constraintAnchor2.f1215f.d();
        int iE = constraintAnchor.e() + iD;
        int iE2 = iD2 - constraintAnchor2.e();
        if (iD == iD2) {
            f10 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iR = constraintWidget.r();
        int i10 = (iD2 - iD) - iR;
        if (iD > iD2) {
            i10 = (iD - iD2) - iR;
        }
        int i11 = ((int) ((f10 * i10) + 0.5f)) + iD;
        int i12 = i11 + iR;
        if (iD > iD2) {
            i12 = i11 - iR;
        }
        constraintWidget.G(i11, i12);
        b(constraintWidget, interfaceC0010b, z10);
    }

    public static void d(ConstraintWidget constraintWidget, b.InterfaceC0010b interfaceC0010b, ConstraintWidget constraintWidget2, boolean z10) {
        float f10 = constraintWidget2.Z;
        ConstraintAnchor constraintAnchor = constraintWidget2.D;
        int iE = constraintAnchor.e() + constraintAnchor.f1215f.d();
        ConstraintAnchor constraintAnchor2 = constraintWidget2.F;
        int iD = constraintAnchor2.f1215f.d() - constraintAnchor2.e();
        if (iD >= iE) {
            int iR = constraintWidget2.r();
            if (constraintWidget2.f1225c0 != 8) {
                int i10 = constraintWidget2.f1242l;
                if (i10 == 2) {
                    iR = (int) (constraintWidget2.Z * 0.5f * (constraintWidget instanceof androidx.constraintlayout.solver.widgets.d ? constraintWidget.r() : constraintWidget.P.r()));
                } else if (i10 == 0) {
                    iR = iD - iE;
                }
                iR = Math.max(constraintWidget2.f1247o, iR);
                int i11 = constraintWidget2.f1248p;
                if (i11 > 0) {
                    iR = Math.min(i11, iR);
                }
            }
            int i12 = iE + ((int) ((f10 * ((iD - iE) - iR)) + 0.5f));
            constraintWidget2.G(i12, iR + i12);
            b(constraintWidget2, interfaceC0010b, z10);
        }
    }

    public static void e(ConstraintWidget constraintWidget, b.InterfaceC0010b interfaceC0010b) {
        float f10 = constraintWidget.f1221a0;
        ConstraintAnchor constraintAnchor = constraintWidget.E;
        int iD = constraintAnchor.f1215f.d();
        ConstraintAnchor constraintAnchor2 = constraintWidget.G;
        int iD2 = constraintAnchor2.f1215f.d();
        int iE = constraintAnchor.e() + iD;
        int iE2 = iD2 - constraintAnchor2.e();
        if (iD == iD2) {
            f10 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iO = constraintWidget.o();
        int i10 = (iD2 - iD) - iO;
        if (iD > iD2) {
            i10 = (iD - iD2) - iO;
        }
        int i11 = (int) ((f10 * i10) + 0.5f);
        int i12 = iD + i11;
        int i13 = i12 + iO;
        if (iD > iD2) {
            i12 = iD - i11;
            i13 = i12 - iO;
        }
        constraintWidget.H(i12, i13);
        g(constraintWidget, interfaceC0010b);
    }

    public static void f(ConstraintWidget constraintWidget, b.InterfaceC0010b interfaceC0010b, ConstraintWidget constraintWidget2) {
        float f10 = constraintWidget2.f1221a0;
        ConstraintAnchor constraintAnchor = constraintWidget2.E;
        int iE = constraintAnchor.e() + constraintAnchor.f1215f.d();
        ConstraintAnchor constraintAnchor2 = constraintWidget2.G;
        int iD = constraintAnchor2.f1215f.d() - constraintAnchor2.e();
        if (iD >= iE) {
            int iO = constraintWidget2.o();
            if (constraintWidget2.f1225c0 != 8) {
                int i10 = constraintWidget2.f1244m;
                if (i10 == 2) {
                    iO = (int) (f10 * 0.5f * (constraintWidget instanceof androidx.constraintlayout.solver.widgets.d ? constraintWidget.o() : constraintWidget.P.o()));
                } else if (i10 == 0) {
                    iO = iD - iE;
                }
                iO = Math.max(constraintWidget2.f1250r, iO);
                int i11 = constraintWidget2.f1251s;
                if (i11 > 0) {
                    iO = Math.min(i11, iO);
                }
            }
            int i12 = iE + ((int) ((f10 * ((iD - iE) - iO)) + 0.5f));
            constraintWidget2.H(i12, iO + i12);
            g(constraintWidget2, interfaceC0010b);
        }
    }

    public static void g(ConstraintWidget constraintWidget, b.InterfaceC0010b interfaceC0010b) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        ConstraintAnchor constraintAnchor5;
        ConstraintAnchor constraintAnchor6;
        if (!(constraintWidget instanceof androidx.constraintlayout.solver.widgets.d) && constraintWidget.z() && a(constraintWidget)) {
            androidx.constraintlayout.solver.widgets.d.T(constraintWidget, interfaceC0010b, new b.a());
        }
        ConstraintAnchor constraintAnchorM = constraintWidget.m(ConstraintAnchor.Type.TOP);
        ConstraintAnchor constraintAnchorM2 = constraintWidget.m(ConstraintAnchor.Type.BOTTOM);
        int iD = constraintAnchorM.d();
        int iD2 = constraintAnchorM2.d();
        HashSet<ConstraintAnchor> hashSet = constraintAnchorM.f1210a;
        if (hashSet != null && constraintAnchorM.f1212c) {
            for (ConstraintAnchor constraintAnchor7 : hashSet) {
                ConstraintWidget constraintWidget2 = constraintAnchor7.f1213d;
                boolean zA = a(constraintWidget2);
                if (constraintWidget2.z() && zA) {
                    androidx.constraintlayout.solver.widgets.d.T(constraintWidget2, interfaceC0010b, new b.a());
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = constraintWidget2.O[1];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                ConstraintAnchor constraintAnchor8 = constraintWidget2.E;
                ConstraintAnchor constraintAnchor9 = constraintWidget2.G;
                if (dimensionBehaviour != dimensionBehaviour2 || zA) {
                    if (!constraintWidget2.z()) {
                        if (constraintAnchor7 == constraintAnchor8 && constraintAnchor9.f1215f == null) {
                            int iE = constraintAnchor8.e() + iD;
                            constraintWidget2.H(iE, constraintWidget2.o() + iE);
                            g(constraintWidget2, interfaceC0010b);
                        } else if (constraintAnchor7 == constraintAnchor9 && constraintAnchor9.f1215f == null) {
                            int iE2 = iD - constraintAnchor9.e();
                            constraintWidget2.H(iE2 - constraintWidget2.o(), iE2);
                            g(constraintWidget2, interfaceC0010b);
                        } else if (constraintAnchor7 == constraintAnchor8 && (constraintAnchor4 = constraintAnchor9.f1215f) != null && constraintAnchor4.f1212c) {
                            e(constraintWidget2, interfaceC0010b);
                        }
                    }
                } else if (dimensionBehaviour == dimensionBehaviour2 && constraintWidget2.f1251s >= 0 && constraintWidget2.f1250r >= 0 && (constraintWidget2.f1225c0 == 8 || (constraintWidget2.f1244m == 0 && constraintWidget2.S == 0.0f))) {
                    if (!constraintWidget2.y() && !constraintWidget2.A && ((constraintAnchor7 == constraintAnchor8 && (constraintAnchor6 = constraintAnchor9.f1215f) != null && constraintAnchor6.f1212c) || (constraintAnchor7 == constraintAnchor9 && (constraintAnchor5 = constraintAnchor8.f1215f) != null && constraintAnchor5.f1212c))) {
                        if (!constraintWidget2.y()) {
                            f(constraintWidget, interfaceC0010b, constraintWidget2);
                        }
                    }
                }
            }
        }
        if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.f) {
            return;
        }
        HashSet<ConstraintAnchor> hashSet2 = constraintAnchorM2.f1210a;
        if (hashSet2 != null && constraintAnchorM2.f1212c) {
            Iterator<ConstraintAnchor> it = hashSet2.iterator();
            while (it.hasNext()) {
                ConstraintAnchor next = it.next();
                ConstraintWidget constraintWidget3 = next.f1213d;
                boolean zA2 = a(constraintWidget3);
                if (constraintWidget3.z() && zA2) {
                    androidx.constraintlayout.solver.widgets.d.T(constraintWidget3, interfaceC0010b, new b.a());
                }
                ConstraintAnchor constraintAnchor10 = constraintWidget3.E;
                ConstraintAnchor constraintAnchor11 = constraintWidget3.G;
                boolean z10 = (next == constraintAnchor10 && (constraintAnchor3 = constraintAnchor11.f1215f) != null && constraintAnchor3.f1212c) || (next == constraintAnchor11 && (constraintAnchor2 = constraintAnchor10.f1215f) != null && constraintAnchor2.f1212c);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = constraintWidget3.O[1];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour3 != dimensionBehaviour4 || zA2) {
                    if (!constraintWidget3.z()) {
                        if (next == constraintAnchor10 && constraintAnchor11.f1215f == null) {
                            int iE3 = constraintAnchor10.e() + iD2;
                            constraintWidget3.H(iE3, constraintWidget3.o() + iE3);
                            g(constraintWidget3, interfaceC0010b);
                        } else if (next == constraintAnchor11 && constraintAnchor10.f1215f == null) {
                            int iE4 = iD2 - constraintAnchor11.e();
                            constraintWidget3.H(iE4 - constraintWidget3.o(), iE4);
                            g(constraintWidget3, interfaceC0010b);
                        } else if (z10 && !constraintWidget3.y()) {
                            e(constraintWidget3, interfaceC0010b);
                        }
                    }
                } else if (dimensionBehaviour3 == dimensionBehaviour4 && constraintWidget3.f1251s >= 0 && constraintWidget3.f1250r >= 0 && (constraintWidget3.f1225c0 == 8 || (constraintWidget3.f1244m == 0 && constraintWidget3.S == 0.0f))) {
                    if (!constraintWidget3.y() && !constraintWidget3.A && z10 && !constraintWidget3.y()) {
                        f(constraintWidget, interfaceC0010b, constraintWidget3);
                    }
                }
            }
        }
        ConstraintAnchor constraintAnchorM3 = constraintWidget.m(ConstraintAnchor.Type.BASELINE);
        if (constraintAnchorM3.f1210a == null || !constraintAnchorM3.f1212c) {
            return;
        }
        int iD3 = constraintAnchorM3.d();
        for (ConstraintAnchor constraintAnchor12 : constraintAnchorM3.f1210a) {
            ConstraintWidget constraintWidget4 = constraintAnchor12.f1213d;
            boolean zA3 = a(constraintWidget4);
            if (constraintWidget4.z() && zA3) {
                androidx.constraintlayout.solver.widgets.d.T(constraintWidget4, interfaceC0010b, new b.a());
            }
            if (constraintWidget4.O[1] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || zA3) {
                if (!constraintWidget4.z() && constraintAnchor12 == (constraintAnchor = constraintWidget4.H)) {
                    if (constraintWidget4.f1257y) {
                        int i10 = iD3 - constraintWidget4.W;
                        int i11 = constraintWidget4.R + i10;
                        constraintWidget4.V = i10;
                        constraintWidget4.E.l(i10);
                        constraintWidget4.G.l(i11);
                        constraintAnchor.l(iD3);
                        constraintWidget4.f1236i = true;
                    }
                    g(constraintWidget4, interfaceC0010b);
                }
            }
        }
    }
}
