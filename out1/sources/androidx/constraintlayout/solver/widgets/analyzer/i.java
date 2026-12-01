package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends WidgetRun {
    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.d
    public final void a(d dVar) {
        DependencyNode dependencyNode = this.f1284h;
        if (dependencyNode.f1267c && !dependencyNode.f1274j) {
            dependencyNode.d((int) ((((DependencyNode) dependencyNode.f1276l.get(0)).f1271g * ((androidx.constraintlayout.solver.widgets.f) this.f1278b).f1373n0) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void d() {
        ConstraintWidget constraintWidget = this.f1278b;
        androidx.constraintlayout.solver.widgets.f fVar = (androidx.constraintlayout.solver.widgets.f) constraintWidget;
        int i10 = fVar.f1374o0;
        int i11 = fVar.f1375p0;
        int i12 = fVar.f1377r0;
        DependencyNode dependencyNode = this.f1284h;
        if (i12 == 1) {
            if (i10 != -1) {
                dependencyNode.f1276l.add(constraintWidget.P.f1226d.f1284h);
                this.f1278b.P.f1226d.f1284h.f1275k.add(dependencyNode);
                dependencyNode.f1270f = i10;
            } else if (i11 != -1) {
                dependencyNode.f1276l.add(constraintWidget.P.f1226d.f1285i);
                this.f1278b.P.f1226d.f1285i.f1275k.add(dependencyNode);
                dependencyNode.f1270f = -i11;
            } else {
                dependencyNode.f1266b = true;
                dependencyNode.f1276l.add(constraintWidget.P.f1226d.f1285i);
                this.f1278b.P.f1226d.f1285i.f1275k.add(dependencyNode);
            }
            m(this.f1278b.f1226d.f1284h);
            m(this.f1278b.f1226d.f1285i);
            return;
        }
        if (i10 != -1) {
            dependencyNode.f1276l.add(constraintWidget.P.f1228e.f1284h);
            this.f1278b.P.f1228e.f1284h.f1275k.add(dependencyNode);
            dependencyNode.f1270f = i10;
        } else if (i11 != -1) {
            dependencyNode.f1276l.add(constraintWidget.P.f1228e.f1285i);
            this.f1278b.P.f1228e.f1285i.f1275k.add(dependencyNode);
            dependencyNode.f1270f = -i11;
        } else {
            dependencyNode.f1266b = true;
            dependencyNode.f1276l.add(constraintWidget.P.f1228e.f1285i);
            this.f1278b.P.f1228e.f1285i.f1275k.add(dependencyNode);
        }
        m(this.f1278b.f1228e.f1284h);
        m(this.f1278b.f1228e.f1285i);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void e() {
        ConstraintWidget constraintWidget = this.f1278b;
        int i10 = ((androidx.constraintlayout.solver.widgets.f) constraintWidget).f1377r0;
        DependencyNode dependencyNode = this.f1284h;
        if (i10 == 1) {
            constraintWidget.U = dependencyNode.f1271g;
        } else {
            constraintWidget.V = dependencyNode.f1271g;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void f() {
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
