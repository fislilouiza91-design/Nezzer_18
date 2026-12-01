package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j extends WidgetRun {
    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.d
    public final void a(d dVar) {
        androidx.constraintlayout.solver.widgets.a aVar = (androidx.constraintlayout.solver.widgets.a) this.f1806b;
        int i12 = aVar.f1789p0;
        DependencyNode dependencyNode = this.f1812h;
        Iterator it = dependencyNode.f1804l.iterator();
        int i13 = 0;
        int i14 = -1;
        while (it.hasNext()) {
            int i15 = ((DependencyNode) it.next()).f1799g;
            if (i14 == -1 || i15 < i14) {
                i14 = i15;
            }
            if (i13 < i15) {
                i13 = i15;
            }
        }
        if (i12 == 0 || i12 == 2) {
            dependencyNode.d(i14 + aVar.f1791r0);
        } else {
            dependencyNode.d(i13 + aVar.f1791r0);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void d() {
        ConstraintWidget constraintWidget = this.f1806b;
        if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) {
            DependencyNode dependencyNode = this.f1812h;
            dependencyNode.f1794b = true;
            androidx.constraintlayout.solver.widgets.a aVar = (androidx.constraintlayout.solver.widgets.a) constraintWidget;
            int i12 = aVar.f1789p0;
            boolean z12 = aVar.f1790q0;
            int i13 = 0;
            if (i12 == 0) {
                dependencyNode.f1797e = DependencyNode.Type.LEFT;
                while (i13 < aVar.f60429o0) {
                    ConstraintWidget constraintWidget2 = aVar.f60428n0[i13];
                    if (z12 || constraintWidget2.f1753c0 != 8) {
                        DependencyNode dependencyNode2 = constraintWidget2.f1754d.f1812h;
                        dependencyNode2.f1803k.add(dependencyNode);
                        dependencyNode.f1804l.add(dependencyNode2);
                    }
                    i13++;
                }
                m(this.f1806b.f1754d.f1812h);
                m(this.f1806b.f1754d.f1813i);
                return;
            }
            if (i12 == 1) {
                dependencyNode.f1797e = DependencyNode.Type.RIGHT;
                while (i13 < aVar.f60429o0) {
                    ConstraintWidget constraintWidget3 = aVar.f60428n0[i13];
                    if (z12 || constraintWidget3.f1753c0 != 8) {
                        DependencyNode dependencyNode3 = constraintWidget3.f1754d.f1813i;
                        dependencyNode3.f1803k.add(dependencyNode);
                        dependencyNode.f1804l.add(dependencyNode3);
                    }
                    i13++;
                }
                m(this.f1806b.f1754d.f1812h);
                m(this.f1806b.f1754d.f1813i);
                return;
            }
            if (i12 == 2) {
                dependencyNode.f1797e = DependencyNode.Type.TOP;
                while (i13 < aVar.f60429o0) {
                    ConstraintWidget constraintWidget4 = aVar.f60428n0[i13];
                    if (z12 || constraintWidget4.f1753c0 != 8) {
                        DependencyNode dependencyNode4 = constraintWidget4.f1756e.f1812h;
                        dependencyNode4.f1803k.add(dependencyNode);
                        dependencyNode.f1804l.add(dependencyNode4);
                    }
                    i13++;
                }
                m(this.f1806b.f1756e.f1812h);
                m(this.f1806b.f1756e.f1813i);
                return;
            }
            if (i12 != 3) {
                return;
            }
            dependencyNode.f1797e = DependencyNode.Type.BOTTOM;
            while (i13 < aVar.f60429o0) {
                ConstraintWidget constraintWidget5 = aVar.f60428n0[i13];
                if (z12 || constraintWidget5.f1753c0 != 8) {
                    DependencyNode dependencyNode5 = constraintWidget5.f1756e.f1813i;
                    dependencyNode5.f1803k.add(dependencyNode);
                    dependencyNode.f1804l.add(dependencyNode5);
                }
                i13++;
            }
            m(this.f1806b.f1756e.f1812h);
            m(this.f1806b.f1756e.f1813i);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void e() {
        ConstraintWidget constraintWidget = this.f1806b;
        if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) {
            int i12 = ((androidx.constraintlayout.solver.widgets.a) constraintWidget).f1789p0;
            DependencyNode dependencyNode = this.f1812h;
            if (i12 == 0 || i12 == 1) {
                constraintWidget.U = dependencyNode.f1799g;
            } else {
                constraintWidget.V = dependencyNode.f1799g;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void f() {
        this.f1807c = null;
        this.f1812h.c();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final boolean k() {
        return false;
    }

    public final void m(DependencyNode dependencyNode) {
        DependencyNode dependencyNode2 = this.f1812h;
        dependencyNode2.f1803k.add(dependencyNode);
        dependencyNode.f1804l.add(dependencyNode2);
    }
}
