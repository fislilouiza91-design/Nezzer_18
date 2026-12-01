package androidx.constraintlayout.solver.widgets.analyzer;

import com.taobao.analysis.v3.Constants;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DependencyNode implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WidgetRun f1796d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1799g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WidgetRun f1793a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1794b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1795c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Type f1797e = Type.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1800h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f1801i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1802j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f1803k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f1804l = new ArrayList();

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
        this.f1796d = widgetRun;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.d
    public final void a(d dVar) {
        ArrayList<DependencyNode> arrayList = this.f1804l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((DependencyNode) it.next()).f1802j) {
                return;
            }
        }
        this.f1795c = true;
        WidgetRun widgetRun = this.f1793a;
        if (widgetRun != null) {
            widgetRun.a(this);
        }
        if (this.f1794b) {
            this.f1796d.a(this);
            return;
        }
        DependencyNode dependencyNode = null;
        int i12 = 0;
        for (DependencyNode dependencyNode2 : arrayList) {
            if (!(dependencyNode2 instanceof f)) {
                i12++;
                dependencyNode = dependencyNode2;
            }
        }
        if (dependencyNode != null && i12 == 1 && dependencyNode.f1802j) {
            f fVar = this.f1801i;
            if (fVar != null) {
                if (!fVar.f1802j) {
                    return;
                } else {
                    this.f1798f = this.f1800h * fVar.f1799g;
                }
            }
            d(dependencyNode.f1799g + this.f1798f);
        }
        WidgetRun widgetRun2 = this.f1793a;
        if (widgetRun2 != null) {
            widgetRun2.a(this);
        }
    }

    public final void b(WidgetRun widgetRun) {
        this.f1803k.add(widgetRun);
        if (this.f1802j) {
            widgetRun.a(widgetRun);
        }
    }

    public final void c() {
        this.f1804l.clear();
        this.f1803k.clear();
        this.f1802j = false;
        this.f1799g = 0;
        this.f1795c = false;
        this.f1794b = false;
    }

    public void d(int i12) {
        if (this.f1802j) {
            return;
        }
        this.f1802j = true;
        this.f1799g = i12;
        for (d dVar : this.f1803k) {
            dVar.a(dVar);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f1796d.f1806b.f1755d0);
        sb2.append(Constants.Symbol.COLON);
        sb2.append(this.f1797e);
        sb2.append("(");
        sb2.append(this.f1802j ? Integer.valueOf(this.f1799g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f1804l.size());
        sb2.append(":d=");
        sb2.append(this.f1803k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
