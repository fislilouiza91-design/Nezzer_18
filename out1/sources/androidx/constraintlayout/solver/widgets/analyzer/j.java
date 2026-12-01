package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j extends WidgetRun {
    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.d
    public final void a(d dVar) {
        androidx.constraintlayout.solver.widgets.a aVar = (androidx.constraintlayout.solver.widgets.a) this.f1278b;
        int i10 = aVar.f1261p0;
        DependencyNode dependencyNode = this.f1284h;
        Iterator it = dependencyNode.f1276l.iterator();
        int i11 = 0;
        int i12 = -1;
        while (it.hasNext()) {
            int i13 = ((DependencyNode) it.next()).f1271g;
            if (i12 == -1 || i13 < i12) {
                i12 = i13;
            }
            if (i11 < i13) {
                i11 = i13;
            }
        }
        if (i10 == 0 || i10 == 2) {
            dependencyNode.d(i12 + aVar.f1263r0);
        } else {
            dependencyNode.d(i11 + aVar.f1263r0);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void d() {
        ConstraintWidget constraintWidget = this.f1278b;
        if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) {
            DependencyNode dependencyNode = this.f1284h;
            dependencyNode.f1266b = true;
            androidx.constraintlayout.solver.widgets.a aVar = (androidx.constraintlayout.solver.widgets.a) constraintWidget;
            int i10 = aVar.f1261p0;
            boolean z10 = aVar.f1262q0;
            int i11 = 0;
            if (i10 == 0) {
                dependencyNode.f1269e = DependencyNode.Type.LEFT;
                while (i11 < aVar.f14493o0) {
                    ConstraintWidget constraintWidget2 = aVar.f14492n0[i11];
                    if (z10 || constraintWidget2.f1225c0 != 8) {
                        DependencyNode dependencyNode2 = constraintWidget2.f1226d.f1284h;
                        dependencyNode2.f1275k.add(dependencyNode);
                        dependencyNode.f1276l.add(dependencyNode2);
                    }
                    i11++;
                }
                m(this.f1278b.f1226d.f1284h);
                m(this.f1278b.f1226d.f1285i);
                return;
            }
            if (i10 == 1) {
                dependencyNode.f1269e = DependencyNode.Type.RIGHT;
                while (i11 < aVar.f14493o0) {
                    ConstraintWidget constraintWidget3 = aVar.f14492n0[i11];
                    if (z10 || constraintWidget3.f1225c0 != 8) {
                        DependencyNode dependencyNode3 = constraintWidget3.f1226d.f1285i;
                        dependencyNode3.f1275k.add(dependencyNode);
                        dependencyNode.f1276l.add(dependencyNode3);
                    }
                    i11++;
                }
                m(this.f1278b.f1226d.f1284h);
                m(this.f1278b.f1226d.f1285i);
                return;
            }
            if (i10 == 2) {
                dependencyNode.f1269e = DependencyNode.Type.TOP;
                while (i11 < aVar.f14493o0) {
                    ConstraintWidget constraintWidget4 = aVar.f14492n0[i11];
                    if (z10 || constraintWidget4.f1225c0 != 8) {
                        DependencyNode dependencyNode4 = constraintWidget4.f1228e.f1284h;
                        dependencyNode4.f1275k.add(dependencyNode);
                        dependencyNode.f1276l.add(dependencyNode4);
                    }
                    i11++;
                }
                m(this.f1278b.f1228e.f1284h);
                m(this.f1278b.f1228e.f1285i);
                return;
            }
            if (i10 != 3) {
                return;
            }
            dependencyNode.f1269e = DependencyNode.Type.BOTTOM;
            while (i11 < aVar.f14493o0) {
                ConstraintWidget constraintWidget5 = aVar.f14492n0[i11];
                if (z10 || constraintWidget5.f1225c0 != 8) {
                    DependencyNode dependencyNode5 = constraintWidget5.f1228e.f1285i;
                    dependencyNode5.f1275k.add(dependencyNode);
                    dependencyNode.f1276l.add(dependencyNode5);
                }
                i11++;
            }
            m(this.f1278b.f1228e.f1284h);
            m(this.f1278b.f1228e.f1285i);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void e() {
        ConstraintWidget constraintWidget = this.f1278b;
        if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) {
            int i10 = ((androidx.constraintlayout.solver.widgets.a) constraintWidget).f1261p0;
            DependencyNode dependencyNode = this.f1284h;
            if (i10 == 0 || i10 == 1) {
                constraintWidget.U = dependencyNode.f1271g;
            } else {
                constraintWidget.V = dependencyNode.f1271g;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void f() {
        this.f1279c = null;
        this.f1284h.c();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final boolean k() {
        return false;
    }

    public final void m(DependencyNode dependencyNode) {
        DependencyNode dependencyNode2 = this.f1284h;
        dependencyNode2.f1275k.add(dependencyNode);
        dependencyNode.f1276l.add(dependencyNode2);
    }
}
