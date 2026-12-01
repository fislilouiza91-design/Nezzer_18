package androidx.constraintlayout.solver.widgets.analyzer;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WidgetRun f1315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<WidgetRun> f1316b;

    public static long a(DependencyNode dependencyNode, long j10) {
        WidgetRun widgetRun = dependencyNode.f1268d;
        if (widgetRun instanceof j) {
            return j10;
        }
        ArrayList arrayList = dependencyNode.f1275k;
        int size = arrayList.size();
        long jMin = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) arrayList.get(i10);
            if (dVar instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dVar;
                if (dependencyNode2.f1268d != widgetRun) {
                    jMin = Math.min(jMin, a(dependencyNode2, ((long) dependencyNode2.f1270f) + j10));
                }
            }
        }
        if (dependencyNode != widgetRun.f1285i) {
            return jMin;
        }
        long j11 = widgetRun.j();
        DependencyNode dependencyNode3 = widgetRun.f1284h;
        long j12 = j10 - j11;
        return Math.min(Math.min(jMin, a(dependencyNode3, j12)), j12 - ((long) dependencyNode3.f1270f));
    }

    public static long b(DependencyNode dependencyNode, long j10) {
        WidgetRun widgetRun = dependencyNode.f1268d;
        if (widgetRun instanceof j) {
            return j10;
        }
        ArrayList arrayList = dependencyNode.f1275k;
        int size = arrayList.size();
        long jMax = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) arrayList.get(i10);
            if (dVar instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dVar;
                if (dependencyNode2.f1268d != widgetRun) {
                    jMax = Math.max(jMax, b(dependencyNode2, ((long) dependencyNode2.f1270f) + j10));
                }
            }
        }
        if (dependencyNode != widgetRun.f1284h) {
            return jMax;
        }
        long j11 = widgetRun.j();
        DependencyNode dependencyNode3 = widgetRun.f1285i;
        long j12 = j10 + j11;
        return Math.max(Math.max(jMax, b(dependencyNode3, j12)), j12 - ((long) dependencyNode3.f1270f));
    }
}
