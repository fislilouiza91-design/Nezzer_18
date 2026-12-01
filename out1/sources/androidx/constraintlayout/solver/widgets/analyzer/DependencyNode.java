package androidx.constraintlayout.solver.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DependencyNode implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WidgetRun f1268d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1271g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WidgetRun f1265a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1266b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1267c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Type f1269e = Type.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1272h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f1273i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1274j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f1275k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f1276l = new ArrayList();

    public enum Type {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public DependencyNode(WidgetRun widgetRun) {
        this.f1268d = widgetRun;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.d
    public final void a(d dVar) {
        ArrayList<DependencyNode> arrayList = this.f1276l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((DependencyNode) it.next()).f1274j) {
                return;
            }
        }
        this.f1267c = true;
        WidgetRun widgetRun = this.f1265a;
        if (widgetRun != null) {
            widgetRun.a(this);
        }
        if (this.f1266b) {
            this.f1268d.a(this);
            return;
        }
        DependencyNode dependencyNode = null;
        int i10 = 0;
        for (DependencyNode dependencyNode2 : arrayList) {
            if (!(dependencyNode2 instanceof f)) {
                i10++;
                dependencyNode = dependencyNode2;
            }
        }
        if (dependencyNode != null && i10 == 1 && dependencyNode.f1274j) {
            f fVar = this.f1273i;
            if (fVar != null) {
                if (!fVar.f1274j) {
                    return;
                } else {
                    this.f1270f = this.f1272h * fVar.f1271g;
                }
            }
            d(dependencyNode.f1271g + this.f1270f);
        }
        WidgetRun widgetRun2 = this.f1265a;
        if (widgetRun2 != null) {
            widgetRun2.a(this);
        }
    }

    public final void b(WidgetRun widgetRun) {
        this.f1275k.add(widgetRun);
        if (this.f1274j) {
            widgetRun.a(widgetRun);
        }
    }

    public final void c() {
        this.f1276l.clear();
        this.f1275k.clear();
        this.f1274j = false;
        this.f1271g = 0;
        this.f1267c = false;
        this.f1266b = false;
    }

    public void d(int i10) {
        if (this.f1274j) {
            return;
        }
        this.f1274j = true;
        this.f1271g = i10;
        for (d dVar : this.f1275k) {
            dVar.a(dVar);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f1268d.f1278b.f1227d0);
        sb2.append(":");
        sb2.append(this.f1269e);
        sb2.append("(");
        sb2.append(this.f1274j ? Integer.valueOf(this.f1271g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f1276l.size());
        sb2.append(":d=");
        sb2.append(this.f1275k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
