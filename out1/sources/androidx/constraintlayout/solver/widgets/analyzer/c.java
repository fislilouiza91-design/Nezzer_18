package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends WidgetRun {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<WidgetRun> f1301k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1302l;

    public c(ConstraintWidget constraintWidget, int i10) {
        ConstraintWidget constraintWidget2;
        super(constraintWidget);
        this.f1301k = new ArrayList<>();
        this.f1282f = i10;
        ConstraintWidget constraintWidget3 = this.f1278b;
        ConstraintWidget constraintWidgetQ = constraintWidget3.q(i10);
        while (true) {
            ConstraintWidget constraintWidget4 = constraintWidgetQ;
            constraintWidget2 = constraintWidget3;
            constraintWidget3 = constraintWidget4;
            if (constraintWidget3 == null) {
                break;
            } else {
                constraintWidgetQ = constraintWidget3.q(this.f1282f);
            }
        }
        this.f1278b = constraintWidget2;
        int i11 = this.f1282f;
        WidgetRun widgetRun = i11 == 0 ? constraintWidget2.f1226d : i11 == 1 ? constraintWidget2.f1228e : null;
        ArrayList<WidgetRun> arrayList = this.f1301k;
        arrayList.add(widgetRun);
        ConstraintWidget constraintWidgetP = constraintWidget2.p(this.f1282f);
        while (constraintWidgetP != null) {
            int i12 = this.f1282f;
            arrayList.add(i12 == 0 ? constraintWidgetP.f1226d : i12 == 1 ? constraintWidgetP.f1228e : null);
            constraintWidgetP = constraintWidgetP.p(this.f1282f);
        }
        for (WidgetRun widgetRun2 : arrayList) {
            int i13 = this.f1282f;
            if (i13 == 0) {
                widgetRun2.f1278b.f1222b = this;
            } else if (i13 == 1) {
                widgetRun2.f1278b.f1224c = this;
            }
        }
        if (this.f1282f == 0 && ((androidx.constraintlayout.solver.widgets.d) this.f1278b.P).f1346r0 && arrayList.size() > 1) {
            this.f1278b = ((WidgetRun) ah1.c.a(1, arrayList)).f1278b;
        }
        this.f1302l = this.f1282f == 0 ? this.f1278b.f1229e0 : this.f1278b.f1231f0;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x01c2 A[PHI: r1 r25
      0x01c2: PHI (r1v56 int) = (r1v54 int), (r1v59 int) binds: [B:122:0x01c0, B:113:0x01a0] A[DONT_GENERATE, DONT_INLINE]
      0x01c2: PHI (r25v1 int) = (r25v0 int), (r25v3 int) binds: [B:122:0x01c0, B:113:0x01a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:303:0x00ec A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:66:0x00db  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x0155  */
    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.d
    public final void a(d dVar) {
        int i10;
        int i11;
        boolean z10;
        float f10;
        int i12;
        int i13;
        int i14;
        float f11;
        int i15;
        int i16;
        float f12;
        int i17;
        int iMax;
        int i18;
        float f13;
        DependencyNode dependencyNode = this.f1284h;
        if (dependencyNode.f1274j) {
            DependencyNode dependencyNode2 = this.f1285i;
            if (dependencyNode2.f1274j) {
                ConstraintWidget constraintWidget = this.f1278b.P;
                boolean z11 = (constraintWidget == null || !(constraintWidget instanceof androidx.constraintlayout.solver.widgets.d)) ? false : ((androidx.constraintlayout.solver.widgets.d) constraintWidget).f1346r0;
                int i19 = dependencyNode2.f1271g - dependencyNode.f1271g;
                ArrayList<WidgetRun> arrayList = this.f1301k;
                int size = arrayList.size();
                int i20 = 0;
                while (true) {
                    i10 = -1;
                    i11 = 8;
                    if (i20 >= size) {
                        i20 = -1;
                        break;
                    } else if (arrayList.get(i20).f1278b.f1225c0 != 8) {
                        break;
                    } else {
                        i20++;
                    }
                }
                int i21 = size - 1;
                for (int i22 = i21; i22 >= 0; i22--) {
                    if (arrayList.get(i22).f1278b.f1225c0 != 8) {
                        i10 = i22;
                        break;
                    }
                }
                int i23 = 0;
                while (true) {
                    if (i23 >= 2) {
                        z10 = z11;
                        f10 = 0.0f;
                        i12 = 0;
                        i13 = 0;
                        i14 = 0;
                        f11 = 0.0f;
                        break;
                    }
                    f10 = 0.0f;
                    i13 = 0;
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = 0;
                    f11 = 0.0f;
                    while (i24 < size) {
                        WidgetRun widgetRun = arrayList.get(i24);
                        ConstraintWidget constraintWidget2 = widgetRun.f1278b;
                        boolean z12 = z11;
                        if (constraintWidget2.f1225c0 != i11) {
                            i26++;
                            if (i24 > 0 && i24 >= i20) {
                                i13 += widgetRun.f1284h.f1270f;
                            }
                            f fVar = widgetRun.f1281e;
                            int i27 = fVar.f1271g;
                            int i28 = i13;
                            boolean z13 = widgetRun.f1280d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                            if (z13) {
                                int i29 = this.f1282f;
                                if (i29 == 0 && !constraintWidget2.f1226d.f1281e.f1274j) {
                                    return;
                                }
                                if (i29 == 1 && !constraintWidget2.f1228e.f1281e.f1274j) {
                                    return;
                                }
                            } else {
                                if (widgetRun.f1277a == 1 && i23 == 0) {
                                    i18 = fVar.f1311m;
                                    i25++;
                                } else {
                                    if (fVar.f1274j) {
                                        i18 = i27;
                                    }
                                    if (z13) {
                                        i13 = i28 + i18;
                                    } else {
                                        i25++;
                                        f13 = constraintWidget2.f1233g0[this.f1282f];
                                        if (f13 >= 0.0f) {
                                            f11 += f13;
                                        }
                                        i13 = i28;
                                    }
                                    if (i24 >= i21 && i24 < i10) {
                                        i13 += -widgetRun.f1285i.f1270f;
                                    }
                                }
                                z13 = true;
                                if (z13) {
                                    i25++;
                                    f13 = constraintWidget2.f1233g0[this.f1282f];
                                    if (f13 >= 0.0f) {
                                        f11 += f13;
                                    }
                                    i13 = i28;
                                } else {
                                    i13 = i28 + i18;
                                }
                                if (i24 >= i21) {
                                }
                            }
                            i18 = i27;
                            if (z13) {
                                i25++;
                                f13 = constraintWidget2.f1233g0[this.f1282f];
                                if (f13 >= 0.0f) {
                                    f11 += f13;
                                }
                                i13 = i28;
                            } else {
                                i13 = i28 + i18;
                            }
                            if (i24 >= i21) {
                            }
                        }
                        i24++;
                        z11 = z12;
                        i11 = 8;
                    }
                    z10 = z11;
                    if (i13 < i19 || i25 == 0) {
                        i12 = i25;
                        i14 = i26;
                        break;
                    } else {
                        i23++;
                        z11 = z10;
                        i11 = 8;
                    }
                }
                int i30 = dependencyNode.f1271g;
                if (z10) {
                    i30 = dependencyNode2.f1271g;
                }
                if (i13 > i19) {
                    i30 = z10 ? i30 + ((int) (((i13 - i19) / 2.0f) + 0.5f)) : i30 - ((int) (((i13 - i19) / 2.0f) + 0.5f));
                }
                if (i12 > 0) {
                    float f14 = i19 - i13;
                    int i31 = (int) ((f14 / i12) + 0.5f);
                    int i32 = 0;
                    int i33 = 0;
                    while (i32 < size) {
                        WidgetRun widgetRun2 = arrayList.get(i32);
                        int i34 = i30;
                        ConstraintWidget constraintWidget3 = widgetRun2.f1278b;
                        int i35 = i12;
                        int i36 = i13;
                        if (constraintWidget3.f1225c0 != 8 && widgetRun2.f1280d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                            f fVar2 = widgetRun2.f1281e;
                            if (fVar2.f1274j) {
                                i17 = i31;
                            } else {
                                int i37 = f11 > f10 ? (int) (((constraintWidget3.f1233g0[this.f1282f] * f14) / f11) + 0.5f) : i31;
                                if (this.f1282f == 0) {
                                    int i38 = constraintWidget3.f1248p;
                                    i17 = i31;
                                    iMax = Math.max(constraintWidget3.f1247o, widgetRun2.f1277a == 1 ? Math.min(i37, fVar2.f1311m) : i37);
                                    if (i38 > 0) {
                                        iMax = Math.min(i38, iMax);
                                    }
                                    if (iMax != i37) {
                                        i33++;
                                        i37 = iMax;
                                    }
                                } else {
                                    i17 = i31;
                                    int i39 = constraintWidget3.f1251s;
                                    iMax = Math.max(constraintWidget3.f1250r, widgetRun2.f1277a == 1 ? Math.min(i37, fVar2.f1311m) : i37);
                                    if (i39 > 0) {
                                        iMax = Math.min(i39, iMax);
                                    }
                                    if (iMax != i37) {
                                        i33++;
                                        i37 = iMax;
                                    }
                                }
                                fVar2.d(i37);
                            }
                        } else {
                            i17 = i31;
                        }
                        i32++;
                        i30 = i34;
                        i12 = i35;
                        i13 = i36;
                        f14 = f14;
                        i31 = i17;
                    }
                    i15 = i30;
                    int i40 = i12;
                    int i41 = i13;
                    f12 = 0.5f;
                    if (i33 > 0) {
                        i12 = i40 - i33;
                        i13 = 0;
                        for (int i42 = 0; i42 < size; i42++) {
                            WidgetRun widgetRun3 = arrayList.get(i42);
                            if (widgetRun3.f1278b.f1225c0 != 8) {
                                if (i42 > 0 && i42 >= i20) {
                                    i13 += widgetRun3.f1284h.f1270f;
                                }
                                i13 += widgetRun3.f1281e.f1271g;
                                if (i42 < i21 && i42 < i10) {
                                    i13 += -widgetRun3.f1285i.f1270f;
                                }
                            }
                        }
                    } else {
                        i12 = i40;
                        i13 = i41;
                    }
                    i16 = 2;
                    if (this.f1302l == 2 && i33 == 0) {
                        this.f1302l = 0;
                    }
                } else {
                    i15 = i30;
                    i16 = 2;
                    f12 = 0.5f;
                }
                if (i13 > i19) {
                    this.f1302l = i16;
                }
                if (i14 > 0 && i12 == 0 && i20 == i10) {
                    this.f1302l = i16;
                }
                int i43 = this.f1302l;
                if (i43 == 1) {
                    int i44 = i14 > 1 ? (i19 - i13) / (i14 - 1) : i14 == 1 ? (i19 - i13) / 2 : 0;
                    if (i12 > 0) {
                        i44 = 0;
                    }
                    int i45 = i15;
                    for (int i46 = 0; i46 < size; i46++) {
                        WidgetRun widgetRun4 = arrayList.get(z10 ? size - (i46 + 1) : i46);
                        int i47 = widgetRun4.f1278b.f1225c0;
                        DependencyNode dependencyNode3 = widgetRun4.f1285i;
                        DependencyNode dependencyNode4 = widgetRun4.f1284h;
                        if (i47 == 8) {
                            dependencyNode4.d(i45);
                            dependencyNode3.d(i45);
                        } else {
                            if (i46 > 0) {
                                i45 = z10 ? i45 - i44 : i45 + i44;
                            }
                            if (i46 > 0 && i46 >= i20) {
                                i45 = z10 ? i45 - dependencyNode4.f1270f : i45 + dependencyNode4.f1270f;
                            }
                            if (z10) {
                                dependencyNode3.d(i45);
                            } else {
                                dependencyNode4.d(i45);
                            }
                            f fVar3 = widgetRun4.f1281e;
                            int i48 = fVar3.f1271g;
                            if (widgetRun4.f1280d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun4.f1277a == 1) {
                                i48 = fVar3.f1311m;
                            }
                            i45 = z10 ? i45 - i48 : i45 + i48;
                            if (z10) {
                                dependencyNode4.d(i45);
                            } else {
                                dependencyNode3.d(i45);
                            }
                            widgetRun4.f1283g = true;
                            if (i46 < i21 && i46 < i10) {
                                i45 = z10 ? i45 - (-dependencyNode3.f1270f) : i45 + (-dependencyNode3.f1270f);
                            }
                        }
                    }
                    return;
                }
                if (i43 == 0) {
                    int i49 = (i19 - i13) / (i14 + 1);
                    if (i12 > 0) {
                        i49 = 0;
                    }
                    int i50 = i15;
                    for (int i51 = 0; i51 < size; i51++) {
                        WidgetRun widgetRun5 = arrayList.get(z10 ? size - (i51 + 1) : i51);
                        int i52 = widgetRun5.f1278b.f1225c0;
                        DependencyNode dependencyNode5 = widgetRun5.f1285i;
                        DependencyNode dependencyNode6 = widgetRun5.f1284h;
                        if (i52 == 8) {
                            dependencyNode6.d(i50);
                            dependencyNode5.d(i50);
                        } else {
                            int i53 = z10 ? i50 - i49 : i50 + i49;
                            if (i51 > 0 && i51 >= i20) {
                                i53 = z10 ? i53 - dependencyNode6.f1270f : i53 + dependencyNode6.f1270f;
                            }
                            if (z10) {
                                dependencyNode5.d(i53);
                            } else {
                                dependencyNode6.d(i53);
                            }
                            f fVar4 = widgetRun5.f1281e;
                            int iMin = fVar4.f1271g;
                            if (widgetRun5.f1280d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun5.f1277a == 1) {
                                iMin = Math.min(iMin, fVar4.f1311m);
                            }
                            i50 = z10 ? i53 - iMin : i53 + iMin;
                            if (z10) {
                                dependencyNode6.d(i50);
                            } else {
                                dependencyNode5.d(i50);
                            }
                            if (i51 < i21 && i51 < i10) {
                                i50 = z10 ? i50 - (-dependencyNode5.f1270f) : i50 + (-dependencyNode5.f1270f);
                            }
                        }
                    }
                    return;
                }
                if (i43 == 2) {
                    float f15 = this.f1282f == 0 ? this.f1278b.Z : this.f1278b.f1221a0;
                    if (z10) {
                        f15 = 1.0f - f15;
                    }
                    int i54 = (int) (((i19 - i13) * f15) + f12);
                    if (i54 < 0 || i12 > 0) {
                        i54 = 0;
                    }
                    int i55 = z10 ? i15 - i54 : i15 + i54;
                    for (int i56 = 0; i56 < size; i56++) {
                        WidgetRun widgetRun6 = arrayList.get(z10 ? size - (i56 + 1) : i56);
                        int i57 = widgetRun6.f1278b.f1225c0;
                        DependencyNode dependencyNode7 = widgetRun6.f1285i;
                        DependencyNode dependencyNode8 = widgetRun6.f1284h;
                        if (i57 == 8) {
                            dependencyNode8.d(i55);
                            dependencyNode7.d(i55);
                        } else {
                            if (i56 > 0 && i56 >= i20) {
                                i55 = z10 ? i55 - dependencyNode8.f1270f : i55 + dependencyNode8.f1270f;
                            }
                            if (z10) {
                                dependencyNode7.d(i55);
                            } else {
                                dependencyNode8.d(i55);
                            }
                            f fVar5 = widgetRun6.f1281e;
                            int i58 = fVar5.f1271g;
                            if (widgetRun6.f1280d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun6.f1277a == 1) {
                                i58 = fVar5.f1311m;
                            }
                            i55 = z10 ? i55 - i58 : i55 + i58;
                            if (z10) {
                                dependencyNode8.d(i55);
                            } else {
                                dependencyNode7.d(i55);
                            }
                            if (i56 < i21 && i56 < i10) {
                                i55 = z10 ? i55 - (-dependencyNode7.f1270f) : i55 + (-dependencyNode7.f1270f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void d() {
        ArrayList<WidgetRun> arrayList = this.f1301k;
        Iterator<WidgetRun> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        ConstraintWidget constraintWidget = arrayList.get(0).f1278b;
        ConstraintWidget constraintWidget2 = arrayList.get(size - 1).f1278b;
        int i10 = this.f1282f;
        DependencyNode dependencyNode = this.f1285i;
        DependencyNode dependencyNode2 = this.f1284h;
        if (i10 == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.D;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.F;
            DependencyNode dependencyNodeI = WidgetRun.i(constraintAnchor, 0);
            int iE = constraintAnchor.e();
            ConstraintWidget constraintWidgetM = m();
            if (constraintWidgetM != null) {
                iE = constraintWidgetM.D.e();
            }
            if (dependencyNodeI != null) {
                WidgetRun.b(dependencyNode2, dependencyNodeI, iE);
            }
            DependencyNode dependencyNodeI2 = WidgetRun.i(constraintAnchor2, 0);
            int iE2 = constraintAnchor2.e();
            ConstraintWidget constraintWidgetN = n();
            if (constraintWidgetN != null) {
                iE2 = constraintWidgetN.F.e();
            }
            if (dependencyNodeI2 != null) {
                WidgetRun.b(dependencyNode, dependencyNodeI2, -iE2);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.E;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.G;
            DependencyNode dependencyNodeI3 = WidgetRun.i(constraintAnchor3, 1);
            int iE3 = constraintAnchor3.e();
            ConstraintWidget constraintWidgetM2 = m();
            if (constraintWidgetM2 != null) {
                iE3 = constraintWidgetM2.E.e();
            }
            if (dependencyNodeI3 != null) {
                WidgetRun.b(dependencyNode2, dependencyNodeI3, iE3);
            }
            DependencyNode dependencyNodeI4 = WidgetRun.i(constraintAnchor4, 1);
            int iE4 = constraintAnchor4.e();
            ConstraintWidget constraintWidgetN2 = n();
            if (constraintWidgetN2 != null) {
                iE4 = constraintWidgetN2.G.e();
            }
            if (dependencyNodeI4 != null) {
                WidgetRun.b(dependencyNode, dependencyNodeI4, -iE4);
            }
        }
        dependencyNode2.f1265a = this;
        dependencyNode.f1265a = this;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void e() {
        int i10 = 0;
        while (true) {
            ArrayList<WidgetRun> arrayList = this.f1301k;
            if (i10 >= arrayList.size()) {
                return;
            }
            arrayList.get(i10).e();
            i10++;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void f() {
        this.f1279c = null;
        Iterator<WidgetRun> it = this.f1301k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final long j() {
        ArrayList<WidgetRun> arrayList = this.f1301k;
        int size = arrayList.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            WidgetRun widgetRun = arrayList.get(i10);
            j10 = ((long) widgetRun.f1285i.f1270f) + widgetRun.j() + j10 + ((long) widgetRun.f1284h.f1270f);
        }
        return j10;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final boolean k() {
        ArrayList<WidgetRun> arrayList = this.f1301k;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!arrayList.get(i10).k()) {
                return false;
            }
        }
        return true;
    }

    public final ConstraintWidget m() {
        int i10 = 0;
        while (true) {
            ArrayList<WidgetRun> arrayList = this.f1301k;
            if (i10 >= arrayList.size()) {
                return null;
            }
            ConstraintWidget constraintWidget = arrayList.get(i10).f1278b;
            if (constraintWidget.f1225c0 != 8) {
                return constraintWidget;
            }
            i10++;
        }
    }

    public final ConstraintWidget n() {
        ArrayList<WidgetRun> arrayList = this.f1301k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ConstraintWidget constraintWidget = arrayList.get(size).f1278b;
            if (constraintWidget.f1225c0 != 8) {
                return constraintWidget;
            }
        }
        return null;
    }

    public final String toString() {
        String strConcat = "ChainRun ".concat(this.f1282f == 0 ? "horizontal : " : "vertical : ");
        for (WidgetRun widgetRun : this.f1301k) {
            strConcat = android.taobao.windvane.jsbridge.api.d.b(android.taobao.windvane.jsbridge.api.d.b(strConcat, "<") + widgetRun, "> ");
        }
        return strConcat;
    }
}
