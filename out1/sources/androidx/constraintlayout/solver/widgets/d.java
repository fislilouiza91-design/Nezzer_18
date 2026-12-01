package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import androidx.constraintlayout.solver.widgets.analyzer.n;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends l1.c {
    public boolean A0;
    public boolean B0;
    public WeakReference<ConstraintAnchor> C0;
    public WeakReference<ConstraintAnchor> D0;
    public WeakReference<ConstraintAnchor> E0;
    public WeakReference<ConstraintAnchor> F0;
    public final androidx.constraintlayout.solver.widgets.analyzer.b.a G0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final androidx.constraintlayout.solver.widgets.analyzer.b f1343o0 = new androidx.constraintlayout.solver.widgets.analyzer.b(this);

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final androidx.constraintlayout.solver.widgets.analyzer.e f1344p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0010b f1345q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f1346r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final androidx.constraintlayout.solver.c f1347s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f1348t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f1349u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f1350v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f1351w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public c[] f1352x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public c[] f1353y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f1354z0;

    public d() {
        androidx.constraintlayout.solver.widgets.analyzer.e eVar = new androidx.constraintlayout.solver.widgets.analyzer.e();
        eVar.f1304b = true;
        eVar.f1305c = true;
        eVar.f1307e = new ArrayList<>();
        new ArrayList();
        eVar.f1308f = null;
        eVar.f1309g = new androidx.constraintlayout.solver.widgets.analyzer.b.a();
        eVar.f1310h = new ArrayList<>();
        eVar.f1303a = this;
        eVar.f1306d = this;
        this.f1344p0 = eVar;
        this.f1345q0 = null;
        this.f1346r0 = false;
        this.f1347s0 = new androidx.constraintlayout.solver.c();
        this.f1350v0 = 0;
        this.f1351w0 = 0;
        this.f1352x0 = new c[4];
        this.f1353y0 = new c[4];
        this.f1354z0 = 257;
        this.A0 = false;
        this.B0 = false;
        this.C0 = null;
        this.D0 = null;
        this.E0 = null;
        this.F0 = null;
        this.G0 = new androidx.constraintlayout.solver.widgets.analyzer.b.a();
    }

    public static void T(ConstraintWidget constraintWidget, androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0010b interfaceC0010b, androidx.constraintlayout.solver.widgets.analyzer.b.a aVar) {
        int i10;
        int i11;
        if (interfaceC0010b == null) {
            return;
        }
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.O;
        aVar.f1291a = dimensionBehaviourArr[0];
        aVar.f1292b = dimensionBehaviourArr[1];
        aVar.f1293c = constraintWidget.r();
        aVar.f1294d = constraintWidget.o();
        aVar.f1299i = false;
        aVar.f1300j = 0;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.f1291a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z10 = dimensionBehaviour == dimensionBehaviour2;
        boolean z11 = aVar.f1292b == dimensionBehaviour2;
        boolean z12 = z10 && constraintWidget.S > 0.0f;
        boolean z13 = z11 && constraintWidget.S > 0.0f;
        if (z10 && constraintWidget.u(0) && constraintWidget.f1242l == 0 && !z12) {
            aVar.f1291a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z11 && constraintWidget.f1244m == 0) {
                aVar.f1291a = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z10 = false;
        }
        if (z11 && constraintWidget.u(1) && constraintWidget.f1244m == 0 && !z13) {
            aVar.f1292b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z10 && constraintWidget.f1242l == 0) {
                aVar.f1292b = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z11 = false;
        }
        if (constraintWidget.A()) {
            aVar.f1291a = ConstraintWidget.DimensionBehaviour.FIXED;
            z10 = false;
        }
        if (constraintWidget.B()) {
            aVar.f1292b = ConstraintWidget.DimensionBehaviour.FIXED;
            z11 = false;
        }
        int[] iArr = constraintWidget.f1246n;
        if (z12) {
            if (iArr[0] == 4) {
                aVar.f1291a = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z11) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = aVar.f1292b;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (dimensionBehaviour3 == dimensionBehaviour4) {
                    i11 = aVar.f1294d;
                } else {
                    aVar.f1291a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    ((ConstraintLayout.b) interfaceC0010b).b(constraintWidget, aVar);
                    i11 = aVar.f1296f;
                }
                aVar.f1291a = dimensionBehaviour4;
                int i12 = constraintWidget.T;
                if (i12 == 0 || i12 == -1) {
                    aVar.f1293c = (int) (constraintWidget.S * i11);
                } else {
                    aVar.f1293c = (int) (constraintWidget.S / i11);
                }
            }
        }
        if (z13) {
            if (iArr[1] == 4) {
                aVar.f1292b = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z10) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = aVar.f1291a;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (dimensionBehaviour5 == dimensionBehaviour6) {
                    i10 = aVar.f1293c;
                } else {
                    aVar.f1292b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    ((ConstraintLayout.b) interfaceC0010b).b(constraintWidget, aVar);
                    i10 = aVar.f1295e;
                }
                aVar.f1292b = dimensionBehaviour6;
                int i13 = constraintWidget.T;
                if (i13 == 0 || i13 == -1) {
                    aVar.f1294d = (int) (i10 / constraintWidget.S);
                } else {
                    aVar.f1294d = (int) (i10 * constraintWidget.S);
                }
            }
        }
        ((ConstraintLayout.b) interfaceC0010b).b(constraintWidget, aVar);
        constraintWidget.L(aVar.f1295e);
        constraintWidget.I(aVar.f1296f);
        constraintWidget.f1257y = aVar.f1298h;
        constraintWidget.F(aVar.f1297g);
        aVar.f1300j = 0;
    }

    @Override // l1.c, androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void C() {
        this.f1347s0.t();
        this.f1348t0 = 0;
        this.f1349u0 = 0;
        super.C();
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void M(boolean z10, boolean z11) {
        super.M(z10, z11);
        int size = this.f14494n0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f14494n0.get(i10).M(z10, z11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:357:0x064b  */
    /* JADX WARN: Code duplicated, block: B:371:0x0682  */
    /* JADX WARN: Code duplicated, block: B:395:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:400:0x06de  */
    /* JADX WARN: Code duplicated, block: B:407:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:410:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:412:0x0704  */
    /* JADX WARN: Code duplicated, block: B:416:0x0715  */
    /* JADX WARN: Code duplicated, block: B:419:0x0727 A[Catch: Exception -> 0x0735, LOOP:14: B:418:0x0725->B:419:0x0727, LOOP_END, TryCatch #4 {Exception -> 0x0735, blocks: (B:417:0x0719, B:419:0x0727, B:422:0x073d), top: B:531:0x0719 }] */
    /* JADX WARN: Code duplicated, block: B:435:0x0774  */
    /* JADX WARN: Code duplicated, block: B:438:0x077c A[Catch: Exception -> 0x0769, TryCatch #1 {Exception -> 0x0769, blocks: (B:429:0x0762, B:436:0x0778, B:438:0x077c, B:440:0x0782, B:441:0x079e, B:443:0x07a2, B:445:0x07a8, B:449:0x07c0, B:452:0x07cb, B:454:0x07cf, B:456:0x07d5), top: B:525:0x0762 }] */
    /* JADX WARN: Code duplicated, block: B:443:0x07a2 A[Catch: Exception -> 0x0769, TryCatch #1 {Exception -> 0x0769, blocks: (B:429:0x0762, B:436:0x0778, B:438:0x077c, B:440:0x0782, B:441:0x079e, B:443:0x07a2, B:445:0x07a8, B:449:0x07c0, B:452:0x07cb, B:454:0x07cf, B:456:0x07d5), top: B:525:0x0762 }] */
    /* JADX WARN: Code duplicated, block: B:452:0x07cb A[Catch: Exception -> 0x0769, PHI: r22
      0x07cb: PHI (r22v7 androidx.constraintlayout.solver.widgets.ConstraintAnchor) = 
      (r22v2 androidx.constraintlayout.solver.widgets.ConstraintAnchor)
      (r22v2 androidx.constraintlayout.solver.widgets.ConstraintAnchor)
      (r22v9 androidx.constraintlayout.solver.widgets.ConstraintAnchor)
     binds: [B:442:0x07a0, B:444:0x07a6, B:449:0x07c0] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x0769, blocks: (B:429:0x0762, B:436:0x0778, B:438:0x077c, B:440:0x0782, B:441:0x079e, B:443:0x07a2, B:445:0x07a8, B:449:0x07c0, B:452:0x07cb, B:454:0x07cf, B:456:0x07d5), top: B:525:0x0762 }] */
    /* JADX WARN: Code duplicated, block: B:454:0x07cf A[Catch: Exception -> 0x0769, TryCatch #1 {Exception -> 0x0769, blocks: (B:429:0x0762, B:436:0x0778, B:438:0x077c, B:440:0x0782, B:441:0x079e, B:443:0x07a2, B:445:0x07a8, B:449:0x07c0, B:452:0x07cb, B:454:0x07cf, B:456:0x07d5), top: B:525:0x0762 }] */
    /* JADX WARN: Code duplicated, block: B:464:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:470:0x0818  */
    /* JADX WARN: Code duplicated, block: B:472:0x0830 A[LOOP:15: B:471:0x082e->B:472:0x0830, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:473:0x0840  */
    /* JADX WARN: Code duplicated, block: B:475:0x0846 A[LOOP:17: B:474:0x0844->B:475:0x0846, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:477:0x0856  */
    /* JADX WARN: Code duplicated, block: B:494:0x08be  */
    /* JADX WARN: Code duplicated, block: B:498:0x08d1  */
    /* JADX WARN: Code duplicated, block: B:501:0x08ee  */
    /* JADX WARN: Code duplicated, block: B:502:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:504:0x08fe  */
    /* JADX WARN: Code duplicated, block: B:506:0x0908 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:512:0x0923 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:516:0x0939 A[PHI: r0 r13
      0x0939: PHI (r0v14 boolean) = (r0v13 boolean), (r0v16 boolean), (r0v16 boolean), (r0v16 boolean) binds: [B:503:0x08fc, B:511:0x0921, B:512:0x0923, B:514:0x0929] A[DONT_GENERATE, DONT_INLINE]
      0x0939: PHI (r13v6 boolean) = (r13v5 boolean), (r13v8 boolean), (r13v8 boolean), (r13v8 boolean) binds: [B:503:0x08fc, B:511:0x0921, B:512:0x0923, B:514:0x0929] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:520:0x0947  */
    /* JADX WARN: Code duplicated, block: B:581:0x0709 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v9 */
    @Override // l1.c
    public final void O() {
        ConstraintAnchor constraintAnchor;
        int i10;
        int i11;
        boolean z10;
        boolean z11;
        char c10;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        boolean z12;
        int i12;
        boolean zU;
        boolean z13;
        int i13;
        boolean z14;
        ConstraintAnchor constraintAnchor2;
        boolean z15;
        boolean[] zArr;
        int i14;
        boolean z16;
        int iMax;
        int iMax2;
        ?? r11;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour4;
        boolean zU2;
        int size;
        int i15;
        int i16;
        WeakReference<ConstraintAnchor> weakReference;
        WeakReference<ConstraintAnchor> weakReference2;
        WeakReference<ConstraintAnchor> weakReference3;
        WeakReference<ConstraintAnchor> weakReference4;
        ConstraintWidget constraintWidget;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5;
        n nVar;
        n nVar2;
        int iB;
        int iB2;
        int i17;
        ArrayList<ConstraintWidget> arrayList;
        n nVar3;
        n nVar4;
        boolean z17;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        boolean z18;
        int i18;
        boolean z19;
        boolean z20 = false;
        this.U = 0;
        this.V = 0;
        this.A0 = false;
        this.B0 = false;
        int size2 = this.f14494n0.size();
        int iMax3 = Math.max(0, r());
        int iMax4 = Math.max(0, o());
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = this.O;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = dimensionBehaviourArr[1];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = dimensionBehaviourArr[0];
        boolean zB = g.b(this.f1354z0, 1);
        ConstraintAnchor constraintAnchor3 = this.E;
        ConstraintAnchor constraintAnchor4 = this.D;
        if (zB) {
            androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0010b interfaceC0010b = this.f1345q0;
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = this.O;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = dimensionBehaviourArr2[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour9 = dimensionBehaviourArr2[1];
            this.f1234h = false;
            this.f1236i = false;
            ArrayList<ConstraintAnchor> arrayList5 = this.M;
            int size3 = arrayList5.size();
            for (int i19 = 0; i19 < size3; i19++) {
                ConstraintAnchor constraintAnchor5 = arrayList5.get(i19);
                constraintAnchor5.f1212c = false;
                constraintAnchor5.f1211b = 0;
            }
            ArrayList<ConstraintWidget> arrayList6 = this.f14494n0;
            int size4 = arrayList6.size();
            int i20 = 0;
            while (i20 < size4) {
                ConstraintWidget constraintWidget2 = arrayList6.get(i20);
                constraintWidget2.f1234h = z20;
                constraintWidget2.f1236i = z20;
                ArrayList<ConstraintAnchor> arrayList7 = constraintWidget2.M;
                int size5 = arrayList7.size();
                int i21 = i20;
                int i22 = 0;
                while (i22 < size5) {
                    int i23 = size5;
                    ConstraintAnchor constraintAnchor6 = arrayList7.get(i22);
                    constraintAnchor6.f1212c = false;
                    constraintAnchor6.f1211b = 0;
                    i22++;
                    size5 = i23;
                }
                i20 = i21 + 1;
                z20 = false;
            }
            boolean z21 = this.f1346r0;
            if (dimensionBehaviour8 == ConstraintWidget.DimensionBehaviour.FIXED) {
                G(0, r());
            } else {
                constraintAnchor4.l(0);
                this.U = 0;
            }
            int i24 = 0;
            boolean z22 = false;
            boolean z23 = false;
            while (true) {
                z18 = z22;
                if (i24 >= size4) {
                    break;
                }
                ConstraintWidget constraintWidget3 = arrayList6.get(i24);
                int i25 = i24;
                if (constraintWidget3 instanceof f) {
                    f fVar = (f) constraintWidget3;
                    z19 = z23;
                    if (fVar.f1377r0 == 1) {
                        int i26 = fVar.f1374o0;
                        if (i26 != -1) {
                            fVar.O(i26);
                        } else if (fVar.f1375p0 != -1 && A()) {
                            fVar.O(r() - fVar.f1375p0);
                        } else if (A()) {
                            fVar.O((int) ((fVar.f1373n0 * r()) + 0.5f));
                        }
                        z19 = true;
                    }
                } else {
                    z19 = z23;
                    if ((constraintWidget3 instanceof a) && ((a) constraintWidget3).Q() == 0) {
                        z23 = z19;
                        z22 = true;
                    }
                    i24 = i25 + 1;
                }
                z22 = z18;
                z23 = z19;
                i24 = i25 + 1;
            }
            if (z23) {
                int i27 = 0;
                while (i27 < size4) {
                    ConstraintWidget constraintWidget4 = arrayList6.get(i27);
                    if (constraintWidget4 instanceof f) {
                        f fVar2 = (f) constraintWidget4;
                        i18 = i27;
                        if (fVar2.f1377r0 == 1) {
                            androidx.constraintlayout.solver.widgets.analyzer.g.b(fVar2, interfaceC0010b, z21);
                        }
                    } else {
                        i18 = i27;
                    }
                    i27 = i18 + 1;
                }
            }
            androidx.constraintlayout.solver.widgets.analyzer.g.b(this, interfaceC0010b, z21);
            if (z18) {
                for (int i28 = 0; i28 < size4; i28++) {
                    ConstraintWidget constraintWidget5 = arrayList6.get(i28);
                    if (constraintWidget5 instanceof a) {
                        a aVar = (a) constraintWidget5;
                        if (aVar.Q() == 0 && aVar.P()) {
                            androidx.constraintlayout.solver.widgets.analyzer.g.b(aVar, interfaceC0010b, z21);
                        }
                    }
                }
            }
            if (dimensionBehaviour9 == ConstraintWidget.DimensionBehaviour.FIXED) {
                H(0, o());
            } else {
                constraintAnchor3.l(0);
                this.V = 0;
            }
            int i29 = 0;
            boolean z24 = false;
            boolean z25 = false;
            while (i29 < size4) {
                ConstraintWidget constraintWidget6 = arrayList6.get(i29);
                int i30 = i29;
                if (constraintWidget6 instanceof f) {
                    f fVar3 = (f) constraintWidget6;
                    if (fVar3.f1377r0 == 0) {
                        int i31 = fVar3.f1374o0;
                        if (i31 != -1) {
                            fVar3.O(i31);
                        } else if (fVar3.f1375p0 != -1 && B()) {
                            fVar3.O(o() - fVar3.f1375p0);
                        } else if (B()) {
                            fVar3.O((int) ((fVar3.f1373n0 * o()) + 0.5f));
                        }
                        z24 = true;
                    }
                } else if ((constraintWidget6 instanceof a) && ((a) constraintWidget6).Q() == 1) {
                    z25 = true;
                }
                i29 = i30 + 1;
            }
            if (z24) {
                for (int i32 = 0; i32 < size4; i32++) {
                    ConstraintWidget constraintWidget7 = arrayList6.get(i32);
                    if (constraintWidget7 instanceof f) {
                        f fVar4 = (f) constraintWidget7;
                        if (fVar4.f1377r0 == 0) {
                            androidx.constraintlayout.solver.widgets.analyzer.g.g(fVar4, interfaceC0010b);
                        }
                    }
                }
            }
            androidx.constraintlayout.solver.widgets.analyzer.g.g(this, interfaceC0010b);
            if (z25) {
                for (int i33 = 0; i33 < size4; i33++) {
                    ConstraintWidget constraintWidget8 = arrayList6.get(i33);
                    if (constraintWidget8 instanceof a) {
                        a aVar2 = (a) constraintWidget8;
                        if (aVar2.Q() == 1 && aVar2.P()) {
                            androidx.constraintlayout.solver.widgets.analyzer.g.g(aVar2, interfaceC0010b);
                        }
                    }
                }
            }
            for (int i34 = 0; i34 < size4; i34++) {
                ConstraintWidget constraintWidget9 = arrayList6.get(i34);
                if (constraintWidget9.z() && androidx.constraintlayout.solver.widgets.analyzer.g.a(constraintWidget9)) {
                    T(constraintWidget9, interfaceC0010b, androidx.constraintlayout.solver.widgets.analyzer.g.f1312a);
                    androidx.constraintlayout.solver.widgets.analyzer.g.b(constraintWidget9, interfaceC0010b, z21);
                    androidx.constraintlayout.solver.widgets.analyzer.g.g(constraintWidget9, interfaceC0010b);
                }
            }
            for (int i35 = 0; i35 < size2; i35++) {
                ConstraintWidget constraintWidget10 = this.f14494n0.get(i35);
                if (constraintWidget10.z() && !(constraintWidget10 instanceof f) && !(constraintWidget10 instanceof a) && !(constraintWidget10 instanceof h) && !constraintWidget10.A) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviourN = constraintWidget10.n(0);
                    ConstraintWidget.DimensionBehaviour dimensionBehaviourN2 = constraintWidget10.n(1);
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour10 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviourN != dimensionBehaviour10 || constraintWidget10.f1242l == 1 || dimensionBehaviourN2 != dimensionBehaviour10 || constraintWidget10.f1244m == 1) {
                        T(constraintWidget10, this.f1345q0, new androidx.constraintlayout.solver.widgets.analyzer.b.a());
                    }
                }
            }
        }
        androidx.constraintlayout.solver.c cVar = this.f1347s0;
        if (size2 > 2 && ((dimensionBehaviour7 == (dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviour6 == dimensionBehaviour5) && g.b(this.f1354z0, 1024))) {
            androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0010b interfaceC0010b2 = this.f1345q0;
            ArrayList<ConstraintWidget> arrayList8 = this.f14494n0;
            int size6 = arrayList8.size();
            int i36 = 0;
            while (true) {
                if (i36 >= size6) {
                    constraintAnchor = constraintAnchor4;
                    int i37 = 0;
                    ArrayList arrayList9 = null;
                    ArrayList arrayList10 = null;
                    ArrayList arrayList11 = null;
                    ArrayList arrayList12 = null;
                    ArrayList arrayList13 = null;
                    ArrayList arrayList14 = null;
                    while (i37 < size6) {
                        int i38 = i37;
                        ConstraintWidget constraintWidget11 = arrayList8.get(i37);
                        ArrayList arrayList15 = arrayList9;
                        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr3 = this.O;
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour11 = dimensionBehaviourArr3[0];
                        ArrayList arrayList16 = arrayList10;
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour12 = dimensionBehaviourArr3[1];
                        ArrayList arrayList17 = arrayList11;
                        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr4 = constraintWidget11.O;
                        ArrayList arrayList18 = arrayList12;
                        if (!androidx.constraintlayout.solver.widgets.analyzer.h.b(dimensionBehaviour11, dimensionBehaviour12, dimensionBehaviourArr4[0], dimensionBehaviourArr4[1])) {
                            T(constraintWidget11, interfaceC0010b2, this.G0);
                        }
                        boolean z26 = constraintWidget11 instanceof f;
                        if (z26) {
                            f fVar5 = (f) constraintWidget11;
                            if (fVar5.f1377r0 == 0) {
                                arrayList11 = arrayList17 == null ? new ArrayList() : arrayList17;
                                arrayList11.add(fVar5);
                            } else {
                                arrayList11 = arrayList17;
                            }
                            z17 = z26;
                            if (fVar5.f1377r0 == 1) {
                                arrayList2 = arrayList15 == null ? new ArrayList() : arrayList15;
                                arrayList2.add(fVar5);
                            } else {
                                arrayList2 = arrayList15;
                            }
                        } else {
                            z17 = z26;
                            arrayList2 = arrayList15;
                            arrayList11 = arrayList17;
                        }
                        if (!(constraintWidget11 instanceof l1.b)) {
                            arrayList10 = arrayList16;
                            arrayList12 = arrayList18;
                        } else if (constraintWidget11 instanceof a) {
                            a aVar3 = (a) constraintWidget11;
                            if (aVar3.Q() == 0) {
                                arrayList3 = arrayList16 == null ? new ArrayList() : arrayList16;
                                arrayList3.add(aVar3);
                            } else {
                                arrayList3 = arrayList16;
                            }
                            if (aVar3.Q() == 1) {
                                arrayList4 = arrayList18 == null ? new ArrayList() : arrayList18;
                                arrayList4.add(aVar3);
                            } else {
                                arrayList4 = arrayList18;
                            }
                            arrayList10 = arrayList3;
                            arrayList12 = arrayList4;
                        } else {
                            l1.b bVar = (l1.b) constraintWidget11;
                            arrayList10 = arrayList16 == null ? new ArrayList() : arrayList16;
                            arrayList10.add(bVar);
                            arrayList12 = arrayList18 == null ? new ArrayList() : arrayList18;
                            arrayList12.add(bVar);
                        }
                        if (constraintWidget11.D.f1215f == null && constraintWidget11.F.f1215f == null && !z17 && !(constraintWidget11 instanceof a)) {
                            if (arrayList13 == null) {
                                arrayList13 = new ArrayList();
                            }
                            ArrayList arrayList19 = arrayList13;
                            arrayList19.add(constraintWidget11);
                            arrayList13 = arrayList19;
                        }
                        if (constraintWidget11.E.f1215f == null && constraintWidget11.G.f1215f == null && constraintWidget11.H.f1215f == null && !z17 && !(constraintWidget11 instanceof a)) {
                            if (arrayList14 == null) {
                                arrayList14 = new ArrayList();
                            }
                            ArrayList arrayList20 = arrayList14;
                            arrayList20.add(constraintWidget11);
                            arrayList14 = arrayList20;
                        }
                        i37 = i38 + 1;
                        arrayList9 = arrayList2;
                        interfaceC0010b2 = interfaceC0010b2;
                    }
                    ArrayList arrayList21 = arrayList9;
                    ArrayList<l1.b> arrayList22 = arrayList10;
                    ArrayList arrayList23 = arrayList11;
                    ArrayList<l1.b> arrayList24 = arrayList12;
                    ArrayList<n> arrayList25 = new ArrayList<>();
                    if (arrayList21 != null) {
                        Iterator it = arrayList21.iterator();
                        while (it.hasNext()) {
                            androidx.constraintlayout.solver.widgets.analyzer.h.a((f) it.next(), 0, arrayList25, null);
                        }
                    }
                    n nVar5 = null;
                    int i39 = 0;
                    if (arrayList22 != null) {
                        for (l1.b bVar2 : arrayList22) {
                            n nVarA = androidx.constraintlayout.solver.widgets.analyzer.h.a(bVar2, i39, arrayList25, nVar5);
                            bVar2.O(i39, nVarA, arrayList25);
                            nVarA.a(arrayList25);
                            nVar5 = null;
                            i39 = 0;
                        }
                    }
                    HashSet<ConstraintAnchor> hashSet = m(ConstraintAnchor.Type.LEFT).f1210a;
                    if (hashSet != null) {
                        Iterator<ConstraintAnchor> it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            androidx.constraintlayout.solver.widgets.analyzer.h.a(it2.next().f1213d, 0, arrayList25, null);
                        }
                    }
                    HashSet<ConstraintAnchor> hashSet2 = m(ConstraintAnchor.Type.RIGHT).f1210a;
                    if (hashSet2 != null) {
                        Iterator<ConstraintAnchor> it3 = hashSet2.iterator();
                        while (it3.hasNext()) {
                            androidx.constraintlayout.solver.widgets.analyzer.h.a(it3.next().f1213d, 0, arrayList25, null);
                        }
                    }
                    HashSet<ConstraintAnchor> hashSet3 = m(ConstraintAnchor.Type.CENTER).f1210a;
                    if (hashSet3 != null) {
                        Iterator<ConstraintAnchor> it4 = hashSet3.iterator();
                        while (it4.hasNext()) {
                            androidx.constraintlayout.solver.widgets.analyzer.h.a(it4.next().f1213d, 0, arrayList25, null);
                        }
                    }
                    n nVar6 = null;
                    if (arrayList13 != null) {
                        Iterator it5 = arrayList13.iterator();
                        while (it5.hasNext()) {
                            androidx.constraintlayout.solver.widgets.analyzer.h.a((ConstraintWidget) it5.next(), 0, arrayList25, null);
                        }
                    }
                    if (arrayList23 != null) {
                        Iterator it6 = arrayList23.iterator();
                        while (it6.hasNext()) {
                            androidx.constraintlayout.solver.widgets.analyzer.h.a((f) it6.next(), 1, arrayList25, null);
                        }
                    }
                    int i40 = 1;
                    if (arrayList24 != null) {
                        for (l1.b bVar3 : arrayList24) {
                            n nVarA2 = androidx.constraintlayout.solver.widgets.analyzer.h.a(bVar3, i40, arrayList25, nVar6);
                            bVar3.O(i40, nVarA2, arrayList25);
                            nVarA2.a(arrayList25);
                            nVar6 = null;
                            i40 = 1;
                        }
                    }
                    HashSet<ConstraintAnchor> hashSet4 = m(ConstraintAnchor.Type.TOP).f1210a;
                    if (hashSet4 != null) {
                        Iterator<ConstraintAnchor> it7 = hashSet4.iterator();
                        while (it7.hasNext()) {
                            androidx.constraintlayout.solver.widgets.analyzer.h.a(it7.next().f1213d, 1, arrayList25, null);
                        }
                    }
                    HashSet<ConstraintAnchor> hashSet5 = m(ConstraintAnchor.Type.BASELINE).f1210a;
                    if (hashSet5 != null) {
                        Iterator<ConstraintAnchor> it8 = hashSet5.iterator();
                        while (it8.hasNext()) {
                            androidx.constraintlayout.solver.widgets.analyzer.h.a(it8.next().f1213d, 1, arrayList25, null);
                        }
                    }
                    HashSet<ConstraintAnchor> hashSet6 = m(ConstraintAnchor.Type.BOTTOM).f1210a;
                    if (hashSet6 != null) {
                        Iterator<ConstraintAnchor> it9 = hashSet6.iterator();
                        while (it9.hasNext()) {
                            androidx.constraintlayout.solver.widgets.analyzer.h.a(it9.next().f1213d, 1, arrayList25, null);
                        }
                    }
                    HashSet<ConstraintAnchor> hashSet7 = m(ConstraintAnchor.Type.CENTER).f1210a;
                    if (hashSet7 != null) {
                        Iterator<ConstraintAnchor> it10 = hashSet7.iterator();
                        while (it10.hasNext()) {
                            androidx.constraintlayout.solver.widgets.analyzer.h.a(it10.next().f1213d, 1, arrayList25, null);
                        }
                    }
                    if (arrayList14 != null) {
                        Iterator it11 = arrayList14.iterator();
                        while (it11.hasNext()) {
                            androidx.constraintlayout.solver.widgets.analyzer.h.a((ConstraintWidget) it11.next(), 1, arrayList25, null);
                        }
                    }
                    int i41 = 0;
                    while (i41 < size6) {
                        ConstraintWidget constraintWidget12 = arrayList8.get(i41);
                        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr5 = constraintWidget12.O;
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour13 = dimensionBehaviourArr5[0];
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour14 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        if (dimensionBehaviour13 == dimensionBehaviour14 && dimensionBehaviourArr5[1] == dimensionBehaviour14) {
                            int i42 = constraintWidget12.f1243l0;
                            int size7 = arrayList25.size();
                            int i43 = 0;
                            while (true) {
                                if (i43 >= size7) {
                                    i17 = i41;
                                    arrayList = arrayList8;
                                    nVar3 = null;
                                    break;
                                }
                                i17 = i41;
                                nVar3 = arrayList25.get(i43);
                                arrayList = arrayList8;
                                if (i42 == nVar3.f1322b) {
                                    break;
                                }
                                i43++;
                                arrayList8 = arrayList;
                                i41 = i17;
                            }
                            int i44 = constraintWidget12.f1245m0;
                            int size8 = arrayList25.size();
                            int i45 = 0;
                            while (true) {
                                if (i45 >= size8) {
                                    nVar4 = null;
                                    break;
                                }
                                nVar4 = arrayList25.get(i45);
                                if (i44 == nVar4.f1322b) {
                                    break;
                                } else {
                                    i45++;
                                }
                            }
                            if (nVar3 != null && nVar4 != null) {
                                nVar3.c(0, nVar4);
                                nVar4.f1323c = 2;
                                arrayList25.remove(nVar3);
                            }
                        } else {
                            i17 = i41;
                            arrayList = arrayList8;
                        }
                        i41 = i17 + 1;
                        arrayList8 = arrayList;
                    }
                    if (arrayList25.size() > 1) {
                        if (this.O[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                            int i46 = 0;
                            nVar = null;
                            for (n nVar7 : arrayList25) {
                                if (nVar7.f1323c != 1 && (iB2 = nVar7.b(cVar, 0)) > i46) {
                                    nVar = nVar7;
                                    i46 = iB2;
                                }
                            }
                            if (nVar != null) {
                                J(ConstraintWidget.DimensionBehaviour.FIXED);
                                L(i46);
                            } else {
                                nVar = null;
                            }
                        } else {
                            nVar = null;
                        }
                        if (this.O[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                            int i47 = 0;
                            nVar2 = null;
                            for (n nVar8 : arrayList25) {
                                if (nVar8.f1323c != 0 && (iB = nVar8.b(cVar, 1)) > i47) {
                                    nVar2 = nVar8;
                                    i47 = iB;
                                }
                            }
                            if (nVar2 != null) {
                                K(ConstraintWidget.DimensionBehaviour.FIXED);
                                I(i47);
                            } else {
                                nVar2 = null;
                            }
                        } else {
                            nVar2 = null;
                        }
                        if (nVar != null || nVar2 != null) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour15 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                            if (dimensionBehaviour7 == dimensionBehaviour15) {
                                if (iMax3 >= r() || iMax3 <= 0) {
                                    iMax3 = r();
                                } else {
                                    L(iMax3);
                                    this.A0 = true;
                                }
                            }
                            if (dimensionBehaviour6 == dimensionBehaviour15) {
                                if (iMax4 >= o() || iMax4 <= 0) {
                                    iMax4 = o();
                                } else {
                                    I(iMax4);
                                    this.B0 = true;
                                }
                            }
                            i10 = iMax4;
                            i11 = iMax3;
                            z10 = true;
                            break;
                        }
                    }
                } else {
                    ConstraintWidget constraintWidget13 = arrayList8.get(i36);
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr6 = this.O;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour16 = dimensionBehaviourArr6[0];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour17 = dimensionBehaviourArr6[1];
                    int i48 = i36;
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr7 = constraintWidget13.O;
                    constraintAnchor = constraintAnchor4;
                    if (androidx.constraintlayout.solver.widgets.analyzer.h.b(dimensionBehaviour16, dimensionBehaviour17, dimensionBehaviourArr7[0], dimensionBehaviourArr7[1]) && !(constraintWidget13 instanceof e)) {
                        i36 = i48 + 1;
                        constraintAnchor4 = constraintAnchor;
                    }
                }
            }
            if (!U(64) || U(128)) {
                z11 = true;
            } else {
                z11 = false;
            }
            cVar.getClass();
            cVar.f1195g = false;
            if (this.f1354z0 == 0 && z11) {
                c10 = 1;
                cVar.f1195g = true;
            } else {
                c10 = 1;
            }
            ArrayList<ConstraintWidget> arrayList26 = this.f14494n0;
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr8 = this.O;
            dimensionBehaviour = dimensionBehaviourArr8[0];
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour != dimensionBehaviour2 || dimensionBehaviourArr8[c10] == dimensionBehaviour2) {
                z12 = true;
            } else {
                z12 = false;
            }
            this.f1350v0 = 0;
            this.f1351w0 = 0;
            for (i12 = 0; i12 < size2; i12++) {
                constraintWidget = this.f14494n0.get(i12);
                if (constraintWidget instanceof l1.c) {
                    ((l1.c) constraintWidget).O();
                }
            }
            zU = U(64);
            z13 = z10;
            i13 = 0;
            z14 = true;
            while (z14) {
                int i49 = i13 + 1;
                try {
                    cVar.t();
                    this.f1350v0 = 0;
                    this.f1351w0 = 0;
                    k(cVar);
                    for (i16 = 0; i16 < size2; i16++) {
                        this.f14494n0.get(i16).k(cVar);
                    }
                    Q(cVar);
                    try {
                        weakReference = this.C0;
                        if (weakReference != null || weakReference.get() == null) {
                            constraintAnchor2 = constraintAnchor3;
                            z15 = z12;
                        } else {
                            ConstraintAnchor constraintAnchor7 = this.C0.get();
                            SolverVariable solverVariableK = cVar.k(constraintAnchor3);
                            androidx.constraintlayout.solver.c cVar2 = this.f1347s0;
                            constraintAnchor2 = constraintAnchor3;
                            z15 = z12;
                            try {
                                cVar2.f(cVar2.k(constraintAnchor7), solverVariableK, 0, 5);
                                this.C0 = null;
                            } catch (Exception e10) {
                                e = e10;
                                z14 = true;
                                e.printStackTrace();
                                System.out.println("EXCEPTION : " + e);
                                zArr = g.f1380a;
                                if (z14) {
                                    zArr[2] = false;
                                    zU2 = U(64);
                                    N(cVar, zU2);
                                    size = this.f14494n0.size();
                                    for (i15 = 0; i15 < size; i15++) {
                                        this.f14494n0.get(i15).N(cVar, zU2);
                                    }
                                } else {
                                    N(cVar, zU);
                                    for (i14 = 0; i14 < size2; i14++) {
                                        this.f14494n0.get(i14).N(cVar, zU);
                                    }
                                }
                                z16 = !z15 ? false : false;
                                iMax = Math.max(this.X, r());
                                if (iMax > r()) {
                                    L(iMax);
                                    this.O[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                                    z16 = true;
                                    z13 = true;
                                }
                                iMax2 = Math.max(this.Y, o());
                                if (iMax2 > o()) {
                                    I(iMax2);
                                    r11 = 1;
                                    this.O[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                                    z16 = true;
                                    z13 = true;
                                } else {
                                    r11 = 1;
                                }
                                if (z13) {
                                    z14 = z16;
                                } else {
                                    dimensionBehaviour3 = this.O[0];
                                    dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                                    if (dimensionBehaviour3 == dimensionBehaviour4) {
                                        this.A0 = r11;
                                        this.O[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                                        L(i11);
                                        z16 = true;
                                        z13 = true;
                                    }
                                    if (this.O[r11] == dimensionBehaviour4) {
                                        z14 = z16;
                                    } else {
                                        z14 = z16;
                                    }
                                }
                                i13 = i49;
                                constraintAnchor3 = constraintAnchor2;
                                z12 = z15;
                            }
                        }
                        weakReference2 = this.E0;
                        if (weakReference2 != null && weakReference2.get() != null) {
                            ConstraintAnchor constraintAnchor8 = this.E0.get();
                            SolverVariable solverVariableK2 = cVar.k(this.G);
                            androidx.constraintlayout.solver.c cVar3 = this.f1347s0;
                            cVar3.f(solverVariableK2, cVar3.k(constraintAnchor8), 0, 5);
                            this.E0 = null;
                        }
                        weakReference3 = this.D0;
                        if (weakReference3 != null || weakReference3.get() == null) {
                            weakReference4 = this.F0;
                            if (weakReference4 == null && weakReference4.get() != null) {
                                ConstraintAnchor constraintAnchor9 = this.F0.get();
                                SolverVariable solverVariableK3 = cVar.k(this.F);
                                try {
                                    androidx.constraintlayout.solver.c cVar4 = this.f1347s0;
                                    cVar4.f(solverVariableK3, cVar4.k(constraintAnchor9), 0, 5);
                                    try {
                                        this.F0 = null;
                                    } catch (Exception e11) {
                                        e = e11;
                                        z14 = true;
                                        e.printStackTrace();
                                        System.out.println("EXCEPTION : " + e);
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    z14 = true;
                                    e.printStackTrace();
                                    System.out.println("EXCEPTION : " + e);
                                    zArr = g.f1380a;
                                    if (z14) {
                                        zArr[2] = false;
                                        zU2 = U(64);
                                        N(cVar, zU2);
                                        size = this.f14494n0.size();
                                        while (i15 < size) {
                                            this.f14494n0.get(i15).N(cVar, zU2);
                                        }
                                    } else {
                                        N(cVar, zU);
                                        while (i14 < size2) {
                                            this.f14494n0.get(i14).N(cVar, zU);
                                        }
                                    }
                                    if (!z15) {
                                    }
                                    iMax = Math.max(this.X, r());
                                    if (iMax > r()) {
                                        L(iMax);
                                        this.O[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                                        z16 = true;
                                        z13 = true;
                                    }
                                    iMax2 = Math.max(this.Y, o());
                                    if (iMax2 > o()) {
                                        I(iMax2);
                                        r11 = 1;
                                        this.O[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                                        z16 = true;
                                        z13 = true;
                                    } else {
                                        r11 = 1;
                                    }
                                    if (z13) {
                                        dimensionBehaviour3 = this.O[0];
                                        dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                                        if (dimensionBehaviour3 == dimensionBehaviour4) {
                                            this.A0 = r11;
                                            this.O[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                                            L(i11);
                                            z16 = true;
                                            z13 = true;
                                        }
                                        if (this.O[r11] == dimensionBehaviour4) {
                                            z14 = z16;
                                        } else {
                                            z14 = z16;
                                        }
                                    } else {
                                        z14 = z16;
                                    }
                                    i13 = i49;
                                    constraintAnchor3 = constraintAnchor2;
                                    z12 = z15;
                                }
                            }
                            cVar.p();
                            z14 = true;
                        } else {
                            ConstraintAnchor constraintAnchor10 = this.D0.get();
                            ConstraintAnchor constraintAnchor11 = constraintAnchor;
                            try {
                                SolverVariable solverVariableK4 = cVar.k(constraintAnchor11);
                                androidx.constraintlayout.solver.c cVar5 = this.f1347s0;
                                constraintAnchor = constraintAnchor11;
                                cVar5.f(cVar5.k(constraintAnchor10), solverVariableK4, 0, 5);
                                this.D0 = null;
                                weakReference4 = this.F0;
                                if (weakReference4 == null) {
                                }
                                cVar.p();
                                z14 = true;
                            } catch (Exception e13) {
                                e = e13;
                                constraintAnchor = constraintAnchor11;
                                z14 = true;
                                e.printStackTrace();
                                System.out.println("EXCEPTION : " + e);
                                zArr = g.f1380a;
                                if (z14) {
                                    zArr[2] = false;
                                    zU2 = U(64);
                                    N(cVar, zU2);
                                    size = this.f14494n0.size();
                                    while (i15 < size) {
                                        this.f14494n0.get(i15).N(cVar, zU2);
                                    }
                                } else {
                                    N(cVar, zU);
                                    while (i14 < size2) {
                                        this.f14494n0.get(i14).N(cVar, zU);
                                    }
                                }
                                if (!z15) {
                                }
                                iMax = Math.max(this.X, r());
                                if (iMax > r()) {
                                    L(iMax);
                                    this.O[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                                    z16 = true;
                                    z13 = true;
                                }
                                iMax2 = Math.max(this.Y, o());
                                if (iMax2 > o()) {
                                    I(iMax2);
                                    r11 = 1;
                                    this.O[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                                    z16 = true;
                                    z13 = true;
                                } else {
                                    r11 = 1;
                                }
                                if (z13) {
                                    dimensionBehaviour3 = this.O[0];
                                    dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                                    if (dimensionBehaviour3 == dimensionBehaviour4) {
                                        this.A0 = r11;
                                        this.O[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                                        L(i11);
                                        z16 = true;
                                        z13 = true;
                                    }
                                    if (this.O[r11] == dimensionBehaviour4) {
                                        z14 = z16;
                                    } else {
                                        z14 = z16;
                                    }
                                } else {
                                    z14 = z16;
                                }
                                i13 = i49;
                                constraintAnchor3 = constraintAnchor2;
                                z12 = z15;
                            }
                        }
                    } catch (Exception e14) {
                        e = e14;
                        constraintAnchor2 = constraintAnchor3;
                        z15 = z12;
                    }
                } catch (Exception e15) {
                    e = e15;
                    constraintAnchor2 = constraintAnchor3;
                    z15 = z12;
                }
                zArr = g.f1380a;
                if (z14) {
                    zArr[2] = false;
                    zU2 = U(64);
                    N(cVar, zU2);
                    size = this.f14494n0.size();
                    while (i15 < size) {
                        this.f14494n0.get(i15).N(cVar, zU2);
                    }
                } else {
                    N(cVar, zU);
                    while (i14 < size2) {
                        this.f14494n0.get(i14).N(cVar, zU);
                    }
                }
                if (!z15 && i49 < 8) {
                    if (zArr[2]) {
                        int iMax5 = 0;
                        int iMax6 = 0;
                        for (int i50 = 0; i50 < size2; i50++) {
                            ConstraintWidget constraintWidget14 = this.f14494n0.get(i50);
                            iMax5 = Math.max(iMax5, constraintWidget14.r() + constraintWidget14.U);
                            iMax6 = Math.max(iMax6, constraintWidget14.o() + constraintWidget14.V);
                        }
                        int iMax7 = Math.max(this.X, iMax5);
                        int iMax8 = Math.max(this.Y, iMax6);
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour18 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                        if (dimensionBehaviour7 != dimensionBehaviour18 || r() >= iMax7) {
                            z16 = false;
                        } else {
                            L(iMax7);
                            this.O[0] = dimensionBehaviour18;
                            z16 = true;
                            z13 = true;
                        }
                        if (dimensionBehaviour6 == dimensionBehaviour18 && o() < iMax8) {
                            I(iMax8);
                            this.O[1] = dimensionBehaviour18;
                            z16 = true;
                            z13 = true;
                        }
                    }
                    iMax = Math.max(this.X, r());
                    if (iMax > r()) {
                        L(iMax);
                        this.O[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                        z16 = true;
                        z13 = true;
                    }
                    iMax2 = Math.max(this.Y, o());
                    if (iMax2 > o()) {
                        I(iMax2);
                        r11 = 1;
                        this.O[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                        z16 = true;
                        z13 = true;
                    } else {
                        r11 = 1;
                    }
                    if (z13) {
                        dimensionBehaviour3 = this.O[0];
                        dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                        if (dimensionBehaviour3 == dimensionBehaviour4 && i11 > 0 && r() > i11) {
                            this.A0 = r11;
                            this.O[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                            L(i11);
                            z16 = true;
                            z13 = true;
                        }
                        if (this.O[r11] == dimensionBehaviour4 || i10 <= 0 || o() <= i10) {
                            z14 = z16;
                        } else {
                            this.B0 = r11;
                            this.O[r11] = ConstraintWidget.DimensionBehaviour.FIXED;
                            I(i10);
                            z13 = true;
                            z14 = true;
                        }
                    } else {
                        z14 = z16;
                    }
                    i13 = i49;
                    constraintAnchor3 = constraintAnchor2;
                    z12 = z15;
                }
                iMax = Math.max(this.X, r());
                if (iMax > r()) {
                    L(iMax);
                    this.O[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                    z16 = true;
                    z13 = true;
                }
                iMax2 = Math.max(this.Y, o());
                if (iMax2 > o()) {
                    I(iMax2);
                    r11 = 1;
                    this.O[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                    z16 = true;
                    z13 = true;
                } else {
                    r11 = 1;
                }
                if (z13) {
                    dimensionBehaviour3 = this.O[0];
                    dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour3 == dimensionBehaviour4) {
                        this.A0 = r11;
                        this.O[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                        L(i11);
                        z16 = true;
                        z13 = true;
                    }
                    if (this.O[r11] == dimensionBehaviour4) {
                        z14 = z16;
                    } else {
                        z14 = z16;
                    }
                } else {
                    z14 = z16;
                }
                i13 = i49;
                constraintAnchor3 = constraintAnchor2;
                z12 = z15;
            }
            this.f14494n0 = arrayList26;
            if (z13) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr9 = this.O;
                dimensionBehaviourArr9[0] = dimensionBehaviour7;
                dimensionBehaviourArr9[1] = dimensionBehaviour6;
            }
            E(cVar.f1200l);
        }
        constraintAnchor = constraintAnchor4;
        i10 = iMax4;
        i11 = iMax3;
        z10 = false;
        if (U(64)) {
            z11 = true;
        } else {
            z11 = true;
        }
        cVar.getClass();
        cVar.f1195g = false;
        if (this.f1354z0 == 0) {
            c10 = 1;
        } else {
            c10 = 1;
        }
        ArrayList<ConstraintWidget> arrayList27 = this.f14494n0;
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr10 = this.O;
        dimensionBehaviour = dimensionBehaviourArr10[0];
        dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour != dimensionBehaviour2) {
            z12 = true;
        } else {
            z12 = true;
        }
        this.f1350v0 = 0;
        this.f1351w0 = 0;
        while (i12 < size2) {
            constraintWidget = this.f14494n0.get(i12);
            if (constraintWidget instanceof l1.c) {
                ((l1.c) constraintWidget).O();
            }
        }
        zU = U(64);
        z13 = z10;
        i13 = 0;
        z14 = true;
        while (z14) {
            int i410 = i13 + 1;
            cVar.t();
            this.f1350v0 = 0;
            this.f1351w0 = 0;
            k(cVar);
            while (i16 < size2) {
                this.f14494n0.get(i16).k(cVar);
            }
            Q(cVar);
            weakReference = this.C0;
            if (weakReference != null) {
                constraintAnchor2 = constraintAnchor3;
                z15 = z12;
                weakReference2 = this.E0;
                if (weakReference2 != null) {
                    ConstraintAnchor constraintAnchor12 = this.E0.get();
                    SolverVariable solverVariableK5 = cVar.k(this.G);
                    androidx.constraintlayout.solver.c cVar6 = this.f1347s0;
                    cVar6.f(solverVariableK5, cVar6.k(constraintAnchor12), 0, 5);
                    this.E0 = null;
                }
                weakReference3 = this.D0;
                if (weakReference3 != null) {
                    weakReference4 = this.F0;
                    if (weakReference4 == null) {
                    }
                    cVar.p();
                    z14 = true;
                } else {
                    weakReference4 = this.F0;
                    if (weakReference4 == null) {
                    }
                    cVar.p();
                    z14 = true;
                }
            } else {
                constraintAnchor2 = constraintAnchor3;
                z15 = z12;
                weakReference2 = this.E0;
                if (weakReference2 != null) {
                    ConstraintAnchor constraintAnchor13 = this.E0.get();
                    SolverVariable solverVariableK6 = cVar.k(this.G);
                    androidx.constraintlayout.solver.c cVar7 = this.f1347s0;
                    cVar7.f(solverVariableK6, cVar7.k(constraintAnchor13), 0, 5);
                    this.E0 = null;
                }
                weakReference3 = this.D0;
                if (weakReference3 != null) {
                    weakReference4 = this.F0;
                    if (weakReference4 == null) {
                    }
                    cVar.p();
                    z14 = true;
                } else {
                    weakReference4 = this.F0;
                    if (weakReference4 == null) {
                    }
                    cVar.p();
                    z14 = true;
                }
            }
            zArr = g.f1380a;
            if (z14) {
                zArr[2] = false;
                zU2 = U(64);
                N(cVar, zU2);
                size = this.f14494n0.size();
                while (i15 < size) {
                    this.f14494n0.get(i15).N(cVar, zU2);
                }
            } else {
                N(cVar, zU);
                while (i14 < size2) {
                    this.f14494n0.get(i14).N(cVar, zU);
                }
            }
            if (!z15) {
            }
            iMax = Math.max(this.X, r());
            if (iMax > r()) {
                L(iMax);
                this.O[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                z16 = true;
                z13 = true;
            }
            iMax2 = Math.max(this.Y, o());
            if (iMax2 > o()) {
                I(iMax2);
                r11 = 1;
                this.O[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                z16 = true;
                z13 = true;
            } else {
                r11 = 1;
            }
            if (z13) {
                dimensionBehaviour3 = this.O[0];
                dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour3 == dimensionBehaviour4) {
                    this.A0 = r11;
                    this.O[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                    L(i11);
                    z16 = true;
                    z13 = true;
                }
                if (this.O[r11] == dimensionBehaviour4) {
                    z14 = z16;
                } else {
                    z14 = z16;
                }
            } else {
                z14 = z16;
            }
            i13 = i410;
            constraintAnchor3 = constraintAnchor2;
            z12 = z15;
        }
        this.f14494n0 = arrayList27;
        if (z13) {
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr11 = this.O;
            dimensionBehaviourArr11[0] = dimensionBehaviour7;
            dimensionBehaviourArr11[1] = dimensionBehaviour6;
        }
        E(cVar.f1200l);
    }

    public final void P(ConstraintWidget constraintWidget, int i10) {
        if (i10 == 0) {
            int i11 = this.f1350v0 + 1;
            c[] cVarArr = this.f1353y0;
            if (i11 >= cVarArr.length) {
                this.f1353y0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
            }
            c[] cVarArr2 = this.f1353y0;
            int i12 = this.f1350v0;
            cVarArr2[i12] = new c(constraintWidget, 0, this.f1346r0);
            this.f1350v0 = i12 + 1;
            return;
        }
        if (i10 == 1) {
            int i13 = this.f1351w0 + 1;
            c[] cVarArr3 = this.f1352x0;
            if (i13 >= cVarArr3.length) {
                this.f1352x0 = (c[]) Arrays.copyOf(cVarArr3, cVarArr3.length * 2);
            }
            c[] cVarArr4 = this.f1352x0;
            int i14 = this.f1351w0;
            cVarArr4[i14] = new c(constraintWidget, 1, this.f1346r0);
            this.f1351w0 = i14 + 1;
        }
    }

    public final void Q(androidx.constraintlayout.solver.c cVar) {
        d dVar;
        androidx.constraintlayout.solver.c cVar2;
        boolean zU = U(64);
        e(cVar, zU);
        int size = this.f14494n0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = this.f14494n0.get(i10);
            boolean[] zArr = constraintWidget.N;
            zArr[0] = false;
            zArr[1] = false;
            if (constraintWidget instanceof a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                ConstraintWidget constraintWidget2 = this.f14494n0.get(i11);
                if (constraintWidget2 instanceof a) {
                    a aVar = (a) constraintWidget2;
                    for (int i12 = 0; i12 < aVar.f14493o0; i12++) {
                        ConstraintWidget constraintWidget3 = aVar.f14492n0[i12];
                        int i13 = aVar.f1261p0;
                        if (i13 == 0 || i13 == 1) {
                            constraintWidget3.N[0] = true;
                        } else if (i13 == 2 || i13 == 3) {
                            constraintWidget3.N[1] = true;
                        }
                    }
                }
            }
        }
        for (int i14 = 0; i14 < size; i14++) {
            ConstraintWidget constraintWidget4 = this.f14494n0.get(i14);
            constraintWidget4.getClass();
            if ((constraintWidget4 instanceof h) || (constraintWidget4 instanceof f)) {
                constraintWidget4.e(cVar, zU);
            }
        }
        if (androidx.constraintlayout.solver.c.f1187p) {
            HashSet<ConstraintWidget> hashSet = new HashSet<>();
            for (int i15 = 0; i15 < size; i15++) {
                ConstraintWidget constraintWidget5 = this.f14494n0.get(i15);
                constraintWidget5.getClass();
                if (!(constraintWidget5 instanceof h) && !(constraintWidget5 instanceof f)) {
                    hashSet.add(constraintWidget5);
                }
            }
            dVar = this;
            cVar2 = cVar;
            dVar.d(this, cVar2, hashSet, this.O[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT ? 0 : 1, false);
            for (ConstraintWidget constraintWidget6 : hashSet) {
                g.a(this, cVar2, constraintWidget6);
                constraintWidget6.e(cVar2, zU);
            }
        } else {
            dVar = this;
            cVar2 = cVar;
            for (int i16 = 0; i16 < size; i16++) {
                ConstraintWidget constraintWidget7 = dVar.f14494n0.get(i16);
                if (constraintWidget7 instanceof d) {
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget7.O;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget7.J(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget7.K(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    constraintWidget7.e(cVar2, zU);
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget7.J(dimensionBehaviour);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget7.K(dimensionBehaviour2);
                    }
                } else {
                    g.a(this, cVar2, constraintWidget7);
                    if (!(constraintWidget7 instanceof h) && !(constraintWidget7 instanceof f)) {
                        constraintWidget7.e(cVar2, zU);
                    }
                }
            }
        }
        if (dVar.f1350v0 > 0) {
            b.a(this, cVar2, null, 0);
        }
        if (dVar.f1351w0 > 0) {
            b.a(this, cVar2, null, 1);
        }
    }

    public final void R(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.C0;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.d() > this.C0.get().d()) {
            this.C0 = new WeakReference<>(constraintAnchor);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    public final boolean S(int i10, boolean z10) {
        boolean z11;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        androidx.constraintlayout.solver.widgets.analyzer.e eVar = this.f1344p0;
        d dVar = eVar.f1303a;
        boolean z12 = false;
        ConstraintWidget.DimensionBehaviour dimensionBehaviourN = dVar.n(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourN2 = dVar.n(1);
        int iS = dVar.s();
        int iT = dVar.t();
        ArrayList<WidgetRun> arrayList = eVar.f1307e;
        if (z10 && (dimensionBehaviourN == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviourN2 == dimensionBehaviour)) {
            for (WidgetRun widgetRun : arrayList) {
                if (widgetRun.f1282f == i10 && !widgetRun.k()) {
                    z10 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z10 && dimensionBehaviourN == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    dVar.J(ConstraintWidget.DimensionBehaviour.FIXED);
                    dVar.L(eVar.d(dVar, 0));
                    dVar.f1226d.f1281e.d(dVar.r());
                }
            } else if (z10 && dimensionBehaviourN2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                dVar.K(ConstraintWidget.DimensionBehaviour.FIXED);
                dVar.I(eVar.d(dVar, 1));
                dVar.f1228e.f1281e.d(dVar.o());
            }
        }
        if (i10 == 0) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dVar.O[0];
            if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int iR = dVar.r() + iS;
                dVar.f1226d.f1285i.d(iR);
                dVar.f1226d.f1281e.d(iR - iS);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = dVar.O[1];
            if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int iO = dVar.o() + iT;
                dVar.f1228e.f1285i.d(iO);
                dVar.f1228e.f1281e.d(iO - iT);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        eVar.g();
        for (WidgetRun widgetRun2 : arrayList) {
            if (widgetRun2.f1282f == i10 && (widgetRun2.f1278b != dVar || widgetRun2.f1283g)) {
                widgetRun2.e();
            }
        }
        for (WidgetRun widgetRun3 : arrayList) {
            if (widgetRun3.f1282f == i10 && (z11 || widgetRun3.f1278b != dVar)) {
                if (!widgetRun3.f1284h.f1274j || !widgetRun3.f1285i.f1274j || (!(widgetRun3 instanceof androidx.constraintlayout.solver.widgets.analyzer.c) && !widgetRun3.f1281e.f1274j)) {
                    dVar.J(dimensionBehaviourN);
                    dVar.K(dimensionBehaviourN2);
                    return z12;
                }
            }
        }
        z12 = true;
        dVar.J(dimensionBehaviourN);
        dVar.K(dimensionBehaviourN2);
        return z12;
    }

    public final boolean U(int i10) {
        return (this.f1354z0 & i10) == i10;
    }
}
