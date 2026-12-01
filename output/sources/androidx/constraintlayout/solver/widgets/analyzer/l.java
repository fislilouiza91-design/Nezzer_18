package androidx.constraintlayout.solver.widgets.analyzer;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WidgetRun f1843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<WidgetRun> f1844b;

    public static long a(DependencyNode dependencyNode, long j12) {
        WidgetRun widgetRun = dependencyNode.f1796d;
        if (widgetRun instanceof j) {
            return j12;
        }
        ArrayList arrayList = dependencyNode.f1803k;
        int size = arrayList.size();
        long jMin = j12;
        for (int i12 = 0; i12 < size; i12++) {
            d dVar = (d) arrayList.get(i12);
            if (dVar instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dVar;
                if (dependencyNode2.f1796d != widgetRun) {
                    jMin = Math.min(jMin, a(dependencyNode2, ((long) dependencyNode2.f1798f) + j12));
                }
            }
        }
        if (dependencyNode != widgetRun.f1813i) {
            return jMin;
        }
        long j13 = widgetRun.j();
        DependencyNode dependencyNode3 = widgetRun.f1812h;
        long j14 = j12 - j13;
        return Math.min(Math.min(jMin, a(dependencyNode3, j14)), j14 - ((long) dependencyNode3.f1798f));
    }

    public static long b(DependencyNode dependencyNode, long j12) {
        WidgetRun widgetRun = dependencyNode.f1796d;
        if (widgetRun instanceof j) {
            return j12;
        }
        ArrayList arrayList = dependencyNode.f1803k;
        int size = arrayList.size();
        long jMax = j12;
        for (int i12 = 0; i12 < size; i12++) {
            d dVar = (d) arrayList.get(i12);
            if (dVar instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dVar;
                if (dependencyNode2.f1796d != widgetRun) {
                    jMax = Math.max(jMax, b(dependencyNode2, ((long) dependencyNode2.f1798f) + j12));
                }
            }
        }
        if (dependencyNode != widgetRun.f1812h) {
            return jMax;
        }
        long j13 = widgetRun.j();
        DependencyNode dependencyNode3 = widgetRun.f1813i;
        long j14 = j12 + j13;
        return Math.max(Math.max(jMax, b(dependencyNode3, j14)), j14 - ((long) dependencyNode3.f1798f));
    }
}
