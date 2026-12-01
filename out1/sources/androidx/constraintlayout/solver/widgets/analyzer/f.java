package androidx.constraintlayout.solver.widgets.analyzer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class f extends DependencyNode {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1311m;

    public f(WidgetRun widgetRun) {
        super(widgetRun);
        if (widgetRun instanceof k) {
            this.f1269e = DependencyNode.Type.HORIZONTAL_DIMENSION;
        } else {
            this.f1269e = DependencyNode.Type.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.DependencyNode
    public final void d(int i10) {
        if (this.f1274j) {
            return;
        }
        this.f1274j = true;
        this.f1271g = i10;
        for (d dVar : this.f1275k) {
            dVar.a(dVar);
        }
    }
}
