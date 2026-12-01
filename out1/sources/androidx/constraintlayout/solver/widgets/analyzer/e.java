package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.constraintlayout.solver.widgets.d f1303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.constraintlayout.solver.widgets.d f1306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<WidgetRun> f1307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b.InterfaceC0010b f1308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b.a f1309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<l> f1310h;

    public final void a(DependencyNode dependencyNode, int i10, ArrayList arrayList, l lVar) {
        WidgetRun widgetRun = dependencyNode.f1268d;
        if (widgetRun.f1279c == null) {
            androidx.constraintlayout.solver.widgets.d dVar = this.f1303a;
            if (widgetRun == dVar.f1226d || widgetRun == dVar.f1228e) {
                return;
            }
            if (lVar == null) {
                lVar = new l();
                lVar.f1315a = null;
                lVar.f1316b = new ArrayList<>();
                lVar.f1315a = widgetRun;
                arrayList.add(lVar);
            }
            widgetRun.f1279c = lVar;
            lVar.f1316b.add(widgetRun);
            DependencyNode dependencyNode2 = widgetRun.f1284h;
            for (d dVar2 : dependencyNode2.f1275k) {
                if (dVar2 instanceof DependencyNode) {
                    a((DependencyNode) dVar2, i10, arrayList, lVar);
                }
            }
            DependencyNode dependencyNode3 = widgetRun.f1285i;
            for (d dVar3 : dependencyNode3.f1275k) {
                if (dVar3 instanceof DependencyNode) {
                    a((DependencyNode) dVar3, i10, arrayList, lVar);
                }
            }
            if (i10 == 1 && (widgetRun instanceof m)) {
                for (d dVar4 : ((m) widgetRun).f1317k.f1275k) {
                    if (dVar4 instanceof DependencyNode) {
                        a((DependencyNode) dVar4, i10, arrayList, lVar);
                    }
                }
            }
            Iterator it = dependencyNode2.f1276l.iterator();
            while (it.hasNext()) {
                a((DependencyNode) it.next(), i10, arrayList, lVar);
            }
            Iterator it2 = dependencyNode3.f1276l.iterator();
            while (it2.hasNext()) {
                a((DependencyNode) it2.next(), i10, arrayList, lVar);
            }
            if (i10 == 1 && (widgetRun instanceof m)) {
                Iterator it3 = ((m) widgetRun).f1317k.f1276l.iterator();
                while (it3.hasNext()) {
                    a((DependencyNode) it3.next(), i10, arrayList, lVar);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:169:0x01b0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x01a6  */
    public final void b(androidx.constraintlayout.solver.widgets.d dVar) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        int i10;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour4;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour6;
        for (ConstraintWidget constraintWidget : dVar.f14494n0) {
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = constraintWidget.O;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = dimensionBehaviourArr2[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = dimensionBehaviourArr2[1];
            if (constraintWidget.f1225c0 == 8) {
                constraintWidget.f1220a = true;
            } else {
                float f10 = constraintWidget.f1249q;
                if (f10 < 1.0f && dimensionBehaviour7 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    constraintWidget.f1242l = 2;
                }
                float f11 = constraintWidget.f1252t;
                if (f11 < 1.0f && dimensionBehaviour8 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    constraintWidget.f1244m = 2;
                }
                if (constraintWidget.S > 0.0f) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour9 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour7 == dimensionBehaviour9 && (dimensionBehaviour8 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour8 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        constraintWidget.f1242l = 3;
                    } else if (dimensionBehaviour8 == dimensionBehaviour9 && (dimensionBehaviour7 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour7 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        constraintWidget.f1244m = 3;
                    } else if (dimensionBehaviour7 == dimensionBehaviour9 && dimensionBehaviour8 == dimensionBehaviour9) {
                        if (constraintWidget.f1242l == 0) {
                            constraintWidget.f1242l = 3;
                        }
                        if (constraintWidget.f1244m == 0) {
                            constraintWidget.f1244m = 3;
                        }
                    }
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour10 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                ConstraintAnchor constraintAnchor = constraintWidget.F;
                ConstraintAnchor constraintAnchor2 = constraintWidget.D;
                if (dimensionBehaviour7 == dimensionBehaviour10 && constraintWidget.f1242l == 1 && (constraintAnchor2.f1215f == null || constraintAnchor.f1215f == null)) {
                    dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                ConstraintAnchor constraintAnchor3 = constraintWidget.G;
                ConstraintAnchor constraintAnchor4 = constraintWidget.E;
                if (dimensionBehaviour8 == dimensionBehaviour10 && constraintWidget.f1244m == 1 && (constraintAnchor4.f1215f == null || constraintAnchor3.f1215f == null)) {
                    dimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                k kVar = constraintWidget.f1226d;
                kVar.f1280d = dimensionBehaviour7;
                int i11 = constraintWidget.f1242l;
                kVar.f1277a = i11;
                m mVar = constraintWidget.f1228e;
                mVar.f1280d = dimensionBehaviour8;
                int i12 = constraintWidget.f1244m;
                mVar.f1277a = i12;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour11 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if ((dimensionBehaviour7 == dimensionBehaviour11 || dimensionBehaviour7 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour7 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && (dimensionBehaviour8 == dimensionBehaviour11 || dimensionBehaviour8 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour8 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour12 = dimensionBehaviour8;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour13 = dimensionBehaviour7;
                    int iR = constraintWidget.r();
                    if (dimensionBehaviour13 == dimensionBehaviour11) {
                        iR = (dVar.r() - constraintAnchor2.f1216g) - constraintAnchor.f1216g;
                        dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
                    } else {
                        dimensionBehaviour = dimensionBehaviour13;
                    }
                    int i13 = iR;
                    int iO = constraintWidget.o();
                    if (dimensionBehaviour12 == dimensionBehaviour11) {
                        int iO2 = (dVar.o() - constraintAnchor4.f1216g) - constraintAnchor3.f1216g;
                        dimensionBehaviour12 = ConstraintWidget.DimensionBehaviour.FIXED;
                        i10 = iO2;
                    } else {
                        i10 = iO;
                    }
                    f(constraintWidget, dimensionBehaviour, i13, dimensionBehaviour12, i10);
                    constraintWidget.f1226d.f1281e.d(constraintWidget.r());
                    constraintWidget.f1228e.f1281e.d(constraintWidget.o());
                    constraintWidget.f1220a = true;
                } else {
                    ConstraintAnchor[] constraintAnchorArr = constraintWidget.L;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour14 = dimensionBehaviour7;
                    if (dimensionBehaviour7 != dimensionBehaviour10 || (dimensionBehaviour8 != (dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && dimensionBehaviour8 != ConstraintWidget.DimensionBehaviour.FIXED)) {
                        dimensionBehaviour2 = dimensionBehaviour8;
                        if (dimensionBehaviour2 != dimensionBehaviour10 && (dimensionBehaviour14 == (dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviour14 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                            if (i12 == 3) {
                                if (dimensionBehaviour14 == dimensionBehaviour5) {
                                    f(constraintWidget, dimensionBehaviour5, 0, dimensionBehaviour5, 0);
                                }
                                int iR2 = constraintWidget.r();
                                float f12 = constraintWidget.S;
                                if (constraintWidget.T == -1) {
                                    f12 = 1.0f / f12;
                                }
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour15 = ConstraintWidget.DimensionBehaviour.FIXED;
                                f(constraintWidget, dimensionBehaviour15, iR2, dimensionBehaviour15, (int) ((iR2 * f12) + 0.5f));
                                constraintWidget.f1226d.f1281e.d(constraintWidget.r());
                                constraintWidget.f1228e.f1281e.d(constraintWidget.o());
                                constraintWidget.f1220a = true;
                            } else {
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour16 = dimensionBehaviour2;
                                if (i12 == 1) {
                                    f(constraintWidget, dimensionBehaviour14, 0, dimensionBehaviour5, 0);
                                    constraintWidget.f1228e.f1281e.f1311m = constraintWidget.o();
                                } else if (i12 == 2) {
                                    ConstraintWidget.DimensionBehaviour dimensionBehaviour17 = dVar.O[1];
                                    ConstraintWidget.DimensionBehaviour dimensionBehaviour18 = ConstraintWidget.DimensionBehaviour.FIXED;
                                    if (dimensionBehaviour17 == dimensionBehaviour18 || dimensionBehaviour17 == dimensionBehaviour11) {
                                        f(constraintWidget, dimensionBehaviour14, constraintWidget.r(), dimensionBehaviour18, (int) ((f11 * dVar.o()) + 0.5f));
                                        constraintWidget.f1226d.f1281e.d(constraintWidget.r());
                                        constraintWidget.f1228e.f1281e.d(constraintWidget.o());
                                        constraintWidget.f1220a = true;
                                    } else {
                                        dimensionBehaviour2 = dimensionBehaviour16;
                                    }
                                } else if (constraintAnchorArr[2].f1215f == null || constraintAnchorArr[3].f1215f == null) {
                                    f(constraintWidget, dimensionBehaviour5, 0, dimensionBehaviour16, 0);
                                    constraintWidget.f1226d.f1281e.d(constraintWidget.r());
                                    constraintWidget.f1228e.f1281e.d(constraintWidget.o());
                                    constraintWidget.f1220a = true;
                                } else {
                                    dimensionBehaviour2 = dimensionBehaviour16;
                                }
                            }
                        }
                        if (dimensionBehaviour14 != dimensionBehaviour10 && dimensionBehaviour2 == dimensionBehaviour10) {
                            if (i11 == 1 || i12 == 1) {
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour19 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                                f(constraintWidget, dimensionBehaviour19, 0, dimensionBehaviour19, 0);
                                constraintWidget.f1226d.f1281e.f1311m = constraintWidget.r();
                                constraintWidget.f1228e.f1281e.f1311m = constraintWidget.o();
                            } else if (i12 == 2 && i11 == 2 && ((dimensionBehaviour3 = (dimensionBehaviourArr = dVar.O)[0]) == (dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED) || dimensionBehaviour3 == dimensionBehaviour4)) {
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour20 = dimensionBehaviourArr[1];
                                if (dimensionBehaviour20 == dimensionBehaviour4 || dimensionBehaviour20 == dimensionBehaviour4) {
                                    f(constraintWidget, dimensionBehaviour4, (int) ((f10 * dVar.r()) + 0.5f), dimensionBehaviour4, (int) ((f11 * dVar.o()) + 0.5f));
                                    constraintWidget.f1226d.f1281e.d(constraintWidget.r());
                                    constraintWidget.f1228e.f1281e.d(constraintWidget.o());
                                    constraintWidget.f1220a = true;
                                }
                            }
                        }
                    } else if (i11 == 3) {
                        if (dimensionBehaviour8 == dimensionBehaviour6) {
                            f(constraintWidget, dimensionBehaviour6, 0, dimensionBehaviour6, 0);
                        }
                        int iO3 = constraintWidget.o();
                        int i14 = (int) ((iO3 * constraintWidget.S) + 0.5f);
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour21 = ConstraintWidget.DimensionBehaviour.FIXED;
                        f(constraintWidget, dimensionBehaviour21, i14, dimensionBehaviour21, iO3);
                        constraintWidget.f1226d.f1281e.d(constraintWidget.r());
                        constraintWidget.f1228e.f1281e.d(constraintWidget.o());
                        constraintWidget.f1220a = true;
                    } else if (i11 == 1) {
                        f(constraintWidget, dimensionBehaviour6, 0, dimensionBehaviour8, 0);
                        constraintWidget.f1226d.f1281e.f1311m = constraintWidget.r();
                    } else {
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour22 = dimensionBehaviour8;
                        if (i11 == 2) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour23 = dVar.O[0];
                            dimensionBehaviour2 = dimensionBehaviour22;
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour24 = ConstraintWidget.DimensionBehaviour.FIXED;
                            if (dimensionBehaviour23 == dimensionBehaviour24 || dimensionBehaviour23 == dimensionBehaviour11) {
                                f(constraintWidget, dimensionBehaviour24, (int) ((f10 * dVar.r()) + 0.5f), dimensionBehaviour2, constraintWidget.o());
                                constraintWidget.f1226d.f1281e.d(constraintWidget.r());
                                constraintWidget.f1228e.f1281e.d(constraintWidget.o());
                                constraintWidget.f1220a = true;
                            } else {
                                if (dimensionBehaviour2 != dimensionBehaviour10) {
                                }
                                if (dimensionBehaviour14 != dimensionBehaviour10) {
                                }
                            }
                        } else {
                            dimensionBehaviour2 = dimensionBehaviour22;
                            if (constraintAnchorArr[0].f1215f == null || constraintAnchorArr[1].f1215f == null) {
                                f(constraintWidget, dimensionBehaviour6, 0, dimensionBehaviour2, 0);
                                constraintWidget.f1226d.f1281e.d(constraintWidget.r());
                                constraintWidget.f1228e.f1281e.d(constraintWidget.o());
                                constraintWidget.f1220a = true;
                            } else {
                                if (dimensionBehaviour2 != dimensionBehaviour10) {
                                }
                                if (dimensionBehaviour14 != dimensionBehaviour10) {
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void c() {
        ArrayList<WidgetRun> arrayList = this.f1307e;
        arrayList.clear();
        androidx.constraintlayout.solver.widgets.d dVar = this.f1306d;
        dVar.f1226d.f();
        dVar.f1228e.f();
        arrayList.add(dVar.f1226d);
        arrayList.add(dVar.f1228e);
        HashSet hashSet = null;
        for (ConstraintWidget constraintWidget : dVar.f14494n0) {
            if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.f) {
                i iVar = new i(constraintWidget);
                constraintWidget.f1226d.f();
                constraintWidget.f1228e.f();
                iVar.f1282f = ((androidx.constraintlayout.solver.widgets.f) constraintWidget).f1377r0;
                arrayList.add(iVar);
            } else {
                if (constraintWidget.x()) {
                    if (constraintWidget.f1222b == null) {
                        constraintWidget.f1222b = new c(constraintWidget, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.f1222b);
                } else {
                    arrayList.add(constraintWidget.f1226d);
                }
                if (constraintWidget.y()) {
                    if (constraintWidget.f1224c == null) {
                        constraintWidget.f1224c = new c(constraintWidget, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.f1224c);
                } else {
                    arrayList.add(constraintWidget.f1228e);
                }
                if (constraintWidget instanceof l1.b) {
                    arrayList.add(new j(constraintWidget));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<WidgetRun> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
        for (WidgetRun widgetRun : arrayList) {
            if (widgetRun.f1278b != dVar) {
                widgetRun.d();
            }
        }
        ArrayList<l> arrayList2 = this.f1310h;
        arrayList2.clear();
        androidx.constraintlayout.solver.widgets.d dVar2 = this.f1303a;
        e(dVar2.f1226d, 0, arrayList2);
        e(dVar2.f1228e, 1, arrayList2);
        this.f1304b = false;
    }

    public final int d(androidx.constraintlayout.solver.widgets.d dVar, int i10) {
        ArrayList<l> arrayList;
        int i11;
        int i12;
        long j10;
        float f10;
        long j11;
        ArrayList<l> arrayList2 = this.f1310h;
        int size = arrayList2.size();
        int i13 = 0;
        long jMax = 0;
        while (i13 < size) {
            WidgetRun widgetRun = arrayList2.get(i13).f1315a;
            if (!(widgetRun instanceof c) ? !(i10 != 0 ? (widgetRun instanceof m) : (widgetRun instanceof k)) : ((c) widgetRun).f1282f != i10) {
                DependencyNode dependencyNode = (i10 == 0 ? dVar.f1226d : dVar.f1228e).f1284h;
                DependencyNode dependencyNode2 = (i10 == 0 ? dVar.f1226d : dVar.f1228e).f1285i;
                boolean zContains = widgetRun.f1284h.f1276l.contains(dependencyNode);
                DependencyNode dependencyNode3 = widgetRun.f1285i;
                boolean zContains2 = dependencyNode3.f1276l.contains(dependencyNode2);
                long j12 = widgetRun.j();
                DependencyNode dependencyNode4 = widgetRun.f1284h;
                if (zContains && zContains2) {
                    long jB = l.b(dependencyNode4, 0L);
                    ArrayList<l> arrayList3 = arrayList2;
                    i11 = size;
                    long jA = l.a(dependencyNode3, 0L);
                    long j13 = jB - j12;
                    int i14 = dependencyNode3.f1270f;
                    arrayList = arrayList3;
                    i12 = i13;
                    if (j13 >= (-i14)) {
                        j13 += (long) i14;
                    }
                    long j14 = (-jA) - j12;
                    long j15 = dependencyNode4.f1270f;
                    long j16 = j14 - j15;
                    if (j16 >= j15) {
                        j16 -= j15;
                    }
                    ConstraintWidget constraintWidget = widgetRun.f1278b;
                    if (i10 == 0) {
                        f10 = constraintWidget.Z;
                    } else if (i10 == 1) {
                        f10 = constraintWidget.f1221a0;
                    } else {
                        constraintWidget.getClass();
                        f10 = -1.0f;
                    }
                    if (f10 > 0.0f) {
                        j11 = (long) ((j13 / (1.0f - f10)) + (j16 / f10));
                    } else {
                        j11 = 0;
                    }
                    float f11 = j11;
                    j10 = (((long) dependencyNode4.f1270f) + ((((long) ((f11 * f10) + 0.5f)) + j12) + ((long) androidx.appcompat.graphics.drawable.a.a(1.0f, f10, f11, 0.5f)))) - ((long) dependencyNode3.f1270f);
                } else {
                    arrayList = arrayList2;
                    i11 = size;
                    i12 = i13;
                    if (zContains) {
                        j10 = Math.max(l.b(dependencyNode4, dependencyNode4.f1270f), ((long) dependencyNode4.f1270f) + j12);
                    } else if (zContains2) {
                        j10 = Math.max(-l.a(dependencyNode3, dependencyNode3.f1270f), ((long) (-dependencyNode3.f1270f)) + j12);
                    } else {
                        j10 = (widgetRun.j() + ((long) dependencyNode4.f1270f)) - ((long) dependencyNode3.f1270f);
                    }
                }
            } else {
                arrayList = arrayList2;
                i11 = size;
                i12 = i13;
                j10 = 0;
            }
            jMax = Math.max(jMax, j10);
            i13 = i12 + 1;
            size = i11;
            arrayList2 = arrayList;
        }
        return (int) jMax;
    }

    public final void e(WidgetRun widgetRun, int i10, ArrayList<l> arrayList) {
        DependencyNode dependencyNode;
        Iterator it = widgetRun.f1284h.f1275k.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            dependencyNode = widgetRun.f1285i;
            if (!zHasNext) {
                break;
            }
            d dVar = (d) it.next();
            if (dVar instanceof DependencyNode) {
                a((DependencyNode) dVar, i10, arrayList, null);
            } else if (dVar instanceof WidgetRun) {
                a(((WidgetRun) dVar).f1284h, i10, arrayList, null);
            }
        }
        for (d dVar2 : dependencyNode.f1275k) {
            if (dVar2 instanceof DependencyNode) {
                a((DependencyNode) dVar2, i10, arrayList, null);
            } else if (dVar2 instanceof WidgetRun) {
                a(((WidgetRun) dVar2).f1285i, i10, arrayList, null);
            }
        }
        if (i10 == 1) {
            for (d dVar3 : ((m) widgetRun).f1317k.f1275k) {
                if (dVar3 instanceof DependencyNode) {
                    a((DependencyNode) dVar3, i10, arrayList, null);
                }
            }
        }
    }

    public final void f(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i10, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i11) {
        b.a aVar = this.f1309g;
        aVar.f1291a = dimensionBehaviour;
        aVar.f1292b = dimensionBehaviour2;
        aVar.f1293c = i10;
        aVar.f1294d = i11;
        ((ConstraintLayout.b) this.f1308f).b(constraintWidget, aVar);
        constraintWidget.L(aVar.f1295e);
        constraintWidget.I(aVar.f1296f);
        constraintWidget.f1257y = aVar.f1298h;
        constraintWidget.F(aVar.f1297g);
    }

    public final void g() {
        a aVar;
        for (ConstraintWidget constraintWidget : this.f1303a.f14494n0) {
            if (!constraintWidget.f1220a) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.O;
                boolean z10 = false;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                int i10 = constraintWidget.f1242l;
                int i11 = constraintWidget.f1244m;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                boolean z11 = dimensionBehaviour == dimensionBehaviour3 || (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i10 == 1);
                if (dimensionBehaviour2 == dimensionBehaviour3 || (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i11 == 1)) {
                    z10 = true;
                }
                f fVar = constraintWidget.f1226d.f1281e;
                boolean z12 = fVar.f1274j;
                f fVar2 = constraintWidget.f1228e.f1281e;
                boolean z13 = fVar2.f1274j;
                if (z12 && z13) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                    f(constraintWidget, dimensionBehaviour4, fVar.f1271g, dimensionBehaviour4, fVar2.f1271g);
                    constraintWidget.f1220a = true;
                } else if (z12 && z10) {
                    f(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, fVar.f1271g, dimensionBehaviour3, fVar2.f1271g);
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        constraintWidget.f1228e.f1281e.f1311m = constraintWidget.o();
                    } else {
                        constraintWidget.f1228e.f1281e.d(constraintWidget.o());
                        constraintWidget.f1220a = true;
                    }
                } else if (z13 && z11) {
                    f(constraintWidget, dimensionBehaviour3, fVar.f1271g, ConstraintWidget.DimensionBehaviour.FIXED, fVar2.f1271g);
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        constraintWidget.f1226d.f1281e.f1311m = constraintWidget.r();
                    } else {
                        constraintWidget.f1226d.f1281e.d(constraintWidget.r());
                        constraintWidget.f1220a = true;
                    }
                }
                if (constraintWidget.f1220a && (aVar = constraintWidget.f1228e.f1318l) != null) {
                    aVar.d(constraintWidget.W);
                }
            }
        }
    }
}
