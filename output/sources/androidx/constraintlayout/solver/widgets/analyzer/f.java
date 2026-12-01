package androidx.constraintlayout.solver.widgets.analyzer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class f extends DependencyNode {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1839m;

    public f(WidgetRun widgetRun) {
        super(widgetRun);
        if (widgetRun instanceof k) {
            this.f1797e = DependencyNode.Type.HORIZONTAL_DIMENSION;
        } else {
            this.f1797e = DependencyNode.Type.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.DependencyNode
    public final void d(int i12) {
        if (this.f1802j) {
            return;
        }
        this.f1802j = true;
        this.f1799g = i12;
        for (d dVar : this.f1803k) {
            dVar.a(dVar);
        }
    }
}
