package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    /* JADX WARN: Code duplicated, block: B:184:0x0294  */
    /* JADX WARN: Code duplicated, block: B:201:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:203:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:205:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:207:0x030b  */
    /* JADX WARN: Code duplicated, block: B:229:0x0374  */
    /* JADX WARN: Code duplicated, block: B:231:0x038c  */
    /* JADX WARN: Code duplicated, block: B:233:0x0390  */
    /* JADX WARN: Code duplicated, block: B:237:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:248:0x0420  */
    /* JADX WARN: Code duplicated, block: B:293:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:401:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:402:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:405:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:406:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:408:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:410:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:413:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:415:0x06c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:425:0x06e4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:74:0x0113  */
    public static void a(d dVar, androidx.constraintlayout.solver.c cVar, ArrayList<ConstraintWidget> arrayList, int i10) {
        int i11;
        c[] cVarArr;
        int i12;
        int i13;
        float f10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        ConstraintAnchor[] constraintAnchorArr;
        int i14;
        c[] cVarArr2;
        ConstraintWidget constraintWidget;
        androidx.constraintlayout.solver.c cVar2;
        SolverVariable solverVariable;
        ConstraintAnchor constraintAnchor;
        SolverVariable solverVariable2;
        ConstraintAnchor constraintAnchor2;
        SolverVariable solverVariable3;
        SolverVariable solverVariable4;
        ConstraintWidget constraintWidget2;
        int i15;
        ConstraintAnchor[] constraintAnchorArr2;
        int i16;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        SolverVariable solverVariable5;
        ConstraintAnchor constraintAnchor5;
        SolverVariable solverVariable6;
        int size;
        ArrayList<ConstraintWidget> arrayList2;
        SolverVariable solverVariable7;
        SolverVariable solverVariable8;
        SolverVariable solverVariable9;
        SolverVariable solverVariable10;
        androidx.constraintlayout.solver.b bVarL;
        ConstraintAnchor constraintAnchor6;
        ConstraintWidget constraintWidget3;
        int i17;
        int i18;
        int i19;
        ConstraintWidget constraintWidget4;
        float f11;
        d dVar2 = dVar;
        if (i10 == 0) {
            i11 = dVar2.f1350v0;
            cVarArr = dVar2.f1353y0;
            i12 = 0;
        } else {
            i11 = dVar2.f1351w0;
            cVarArr = dVar2.f1352x0;
            i12 = 2;
        }
        int i20 = i11;
        c[] cVarArr3 = cVarArr;
        int i21 = 0;
        while (i21 < i20) {
            c cVar3 = cVarArr3[i21];
            boolean z14 = cVar3.f1342q;
            ConstraintWidget constraintWidget5 = cVar3.f1326a;
            int i22 = 8;
            if (z14) {
                i13 = i21;
                f10 = 0.0f;
            } else {
                int i23 = cVar3.f1337l;
                int i24 = i23 * 2;
                ConstraintWidget constraintWidget6 = constraintWidget5;
                ConstraintWidget constraintWidget7 = constraintWidget6;
                boolean z15 = false;
                f10 = 0.0f;
                while (!z15) {
                    cVar3.f1334i++;
                    constraintWidget6.f1237i0[i23] = null;
                    constraintWidget6.f1235h0[i23] = null;
                    int i25 = constraintWidget6.f1225c0;
                    ConstraintAnchor[] constraintAnchorArr3 = constraintWidget6.L;
                    if (i25 != i22) {
                        constraintWidget6.n(i23);
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        constraintAnchorArr3[i24].e();
                        int i26 = i24 + 1;
                        constraintAnchorArr3[i26].e();
                        constraintAnchorArr3[i24].e();
                        constraintAnchorArr3[i26].e();
                        if (cVar3.f1327b == null) {
                            cVar3.f1327b = constraintWidget6;
                        }
                        cVar3.f1329d = constraintWidget6;
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = constraintWidget6.O[i23];
                        if (dimensionBehaviour2 == dimensionBehaviour) {
                            i18 = i21;
                            int i27 = constraintWidget6.f1246n[i23];
                            i19 = i23;
                            if (i27 == 0 || i27 == 3 || i27 == 2) {
                                cVar3.f1335j++;
                                float f12 = constraintWidget6.f1233g0[i19];
                                if (f12 > 0.0f) {
                                    f11 = f12;
                                    cVar3.f1336k += f11;
                                } else {
                                    f11 = f12;
                                }
                                if (constraintWidget6.f1225c0 != 8 && dimensionBehaviour2 == dimensionBehaviour && (i27 == 0 || i27 == 3)) {
                                    if (f11 < 0.0f) {
                                        cVar3.f1339n = true;
                                    } else {
                                        cVar3.f1340o = true;
                                    }
                                    if (cVar3.f1333h == null) {
                                        cVar3.f1333h = new ArrayList<>();
                                    }
                                    cVar3.f1333h.add(constraintWidget6);
                                }
                                if (cVar3.f1331f == null) {
                                    cVar3.f1331f = constraintWidget6;
                                }
                                ConstraintWidget constraintWidget8 = cVar3.f1332g;
                                if (constraintWidget8 != null) {
                                    constraintWidget8.f1235h0[i19] = constraintWidget6;
                                }
                                cVar3.f1332g = constraintWidget6;
                            }
                            if (i19 == 0) {
                                if (constraintWidget6.f1242l == 0 && constraintWidget6.f1247o == 0) {
                                    int i28 = constraintWidget6.f1248p;
                                }
                            } else if (constraintWidget6.f1244m == 0 && constraintWidget6.f1250r == 0) {
                                int i29 = constraintWidget6.f1251s;
                            }
                        } else {
                            i18 = i21;
                            i19 = i23;
                            i24 = i24;
                        }
                    } else {
                        i18 = i21;
                        i19 = i23;
                        i24 = i24;
                    }
                    if (constraintWidget7 != constraintWidget6) {
                        constraintWidget7.f1237i0[i19] = constraintWidget6;
                    }
                    ConstraintAnchor constraintAnchor7 = constraintAnchorArr3[i24 + 1].f1215f;
                    if (constraintAnchor7 != null) {
                        constraintWidget4 = constraintAnchor7.f1213d;
                        ConstraintAnchor constraintAnchor8 = constraintWidget4.L[i24].f1215f;
                        if (constraintAnchor8 == null || constraintAnchor8.f1213d != constraintWidget6) {
                            constraintWidget4 = null;
                        }
                    } else {
                        constraintWidget4 = null;
                    }
                    if (constraintWidget4 == null) {
                        constraintWidget4 = constraintWidget6;
                        z15 = true;
                    }
                    constraintWidget7 = constraintWidget6;
                    i23 = i19;
                    i24 = i24;
                    i22 = 8;
                    constraintWidget6 = constraintWidget4;
                    i21 = i18;
                }
                i13 = i21;
                int i30 = i23;
                int i31 = i24;
                ConstraintWidget constraintWidget9 = cVar3.f1327b;
                if (constraintWidget9 != null) {
                    constraintWidget9.L[i31].e();
                }
                ConstraintWidget constraintWidget10 = cVar3.f1329d;
                if (constraintWidget10 != null) {
                    constraintWidget10.L[i31 + 1].e();
                }
                cVar3.f1328c = constraintWidget6;
                if (i30 == 0 && cVar3.f1338m) {
                    cVar3.f1330e = constraintWidget6;
                } else {
                    cVar3.f1330e = constraintWidget5;
                }
                cVar3.f1341p = cVar3.f1340o && cVar3.f1339n;
            }
            cVar3.f1342q = true;
            if (arrayList == 0 || arrayList.contains(constraintWidget5)) {
                ConstraintWidget constraintWidget11 = cVar3.f1328c;
                ConstraintWidget constraintWidget12 = cVar3.f1327b;
                ConstraintWidget constraintWidget13 = cVar3.f1329d;
                ConstraintWidget constraintWidget14 = cVar3.f1330e;
                float f13 = cVar3.f1336k;
                boolean z16 = dVar2.O[i10] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (i10 == 0) {
                    int i32 = constraintWidget14.f1229e0;
                    boolean z17 = i32 == 0;
                    boolean z18 = i32 == 1;
                    z10 = i32 == 2;
                    z12 = z18;
                    z11 = z17;
                    z13 = false;
                } else {
                    int i33 = constraintWidget14.f1231f0;
                    boolean z19 = i33 == 0;
                    boolean z20 = i33 == 1;
                    z10 = i33 == 2;
                    z11 = z19;
                    z12 = z20;
                    z13 = false;
                }
                while (true) {
                    constraintAnchorArr = dVar2.L;
                    if (z13) {
                        break;
                    }
                    ConstraintAnchor constraintAnchor9 = constraintWidget5.L[i12];
                    int i34 = z10 ? 1 : 4;
                    int iE = constraintAnchor9.e();
                    boolean z21 = z10;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = constraintWidget5.O[i10];
                    boolean z22 = z13;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    boolean z23 = dimensionBehaviour3 == dimensionBehaviour4 && constraintWidget5.f1246n[i10] == 0;
                    ConstraintAnchor constraintAnchor10 = constraintAnchor9.f1215f;
                    if (constraintAnchor10 != null && constraintWidget5 != constraintWidget5) {
                        iE = constraintAnchor10.e() + iE;
                    }
                    int i35 = iE;
                    if (z21 && constraintWidget5 != constraintWidget5 && constraintWidget5 != constraintWidget12) {
                        i34 = 8;
                    }
                    ConstraintAnchor constraintAnchor11 = constraintAnchor9.f1215f;
                    if (constraintAnchor11 != null) {
                        if (constraintWidget5 == constraintWidget12) {
                            cVar.f(constraintAnchor9.f1218i, constraintAnchor11.f1218i, i35, 6);
                        } else {
                            cVar.f(constraintAnchor9.f1218i, constraintAnchor11.f1218i, i35, 8);
                        }
                        cVar.e(constraintAnchor9.f1218i, constraintAnchor9.f1215f.f1218i, i35, (!z23 || z21) ? i34 : 5);
                    } else {
                        i20 = i20;
                        cVarArr3 = cVarArr3;
                    }
                    ConstraintAnchor[] constraintAnchorArr4 = constraintWidget5.L;
                    if (z16) {
                        if (constraintWidget5.f1225c0 == 8 || constraintWidget5.O[i10] != dimensionBehaviour4) {
                            i17 = 0;
                        } else {
                            i17 = 0;
                            cVar.f(constraintAnchorArr4[i12 + 1].f1218i, constraintAnchorArr4[i12].f1218i, 0, 5);
                        }
                        cVar.f(constraintAnchorArr4[i12].f1218i, constraintAnchorArr[i12].f1218i, i17, 8);
                    }
                    ConstraintAnchor constraintAnchor12 = constraintAnchorArr4[i12 + 1].f1215f;
                    if (constraintAnchor12 != null) {
                        constraintWidget3 = constraintAnchor12.f1213d;
                        ConstraintAnchor constraintAnchor13 = constraintWidget3.L[i12].f1215f;
                        if (constraintAnchor13 == null || constraintAnchor13.f1213d != constraintWidget5) {
                            constraintWidget3 = null;
                        }
                    } else {
                        constraintWidget3 = null;
                    }
                    if (constraintWidget3 != null) {
                        constraintWidget5 = constraintWidget3;
                        z13 = z22;
                    } else {
                        z13 = true;
                    }
                    i20 = i20;
                    z10 = z21;
                    cVarArr3 = cVarArr3;
                }
                boolean z24 = z10;
                i14 = i20;
                cVarArr2 = cVarArr3;
                if (constraintWidget13 != null) {
                    int i36 = i12 + 1;
                    if (constraintWidget11.L[i36].f1215f != null) {
                        ConstraintAnchor constraintAnchor14 = constraintWidget13.L[i36];
                        if (constraintWidget13.O[i10] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget13.f1246n[i10] == 0 && !z24) {
                            ConstraintAnchor constraintAnchor15 = constraintAnchor14.f1215f;
                            if (constraintAnchor15.f1213d == dVar2) {
                                cVar.e(constraintAnchor14.f1218i, constraintAnchor15.f1218i, -constraintAnchor14.e(), 5);
                            } else if (z24) {
                                constraintAnchor6 = constraintAnchor14.f1215f;
                                if (constraintAnchor6.f1213d == dVar2) {
                                    cVar.e(constraintAnchor14.f1218i, constraintAnchor6.f1218i, -constraintAnchor14.e(), 4);
                                }
                            }
                        } else if (z24) {
                            constraintAnchor6 = constraintAnchor14.f1215f;
                            if (constraintAnchor6.f1213d == dVar2) {
                                cVar.e(constraintAnchor14.f1218i, constraintAnchor6.f1218i, -constraintAnchor14.e(), 4);
                            }
                        }
                        cVar.g(constraintAnchor14.f1218i, constraintWidget11.L[i36].f1215f.f1218i, -constraintAnchor14.e(), 6);
                    }
                }
                if (z16 != 0) {
                    int i37 = i12 + 1;
                    SolverVariable solverVariable11 = constraintAnchorArr[i37].f1218i;
                    ConstraintAnchor constraintAnchor16 = constraintWidget11.L[i37];
                    cVar.f(solverVariable11, constraintAnchor16.f1218i, constraintAnchor16.e(), 8);
                }
                ArrayList<ConstraintWidget> arrayList3 = cVar3.f1333h;
                if (arrayList3 != null && (size = arrayList3.size()) > 1) {
                    if (cVar3.f1339n && !cVar3.f1341p) {
                        f13 = cVar3.f1335j;
                    }
                    ConstraintWidget constraintWidget15 = null;
                    int i38 = 0;
                    float f14 = 0.0f;
                    while (i38 < size) {
                        ConstraintWidget constraintWidget16 = arrayList3.get(i38);
                        float f15 = constraintWidget16.f1233g0[i10];
                        ConstraintAnchor[] constraintAnchorArr5 = constraintWidget16.L;
                        if (f15 >= f10) {
                            arrayList2 = arrayList3;
                            if (f15 == f10) {
                                cVar.e(constraintAnchorArr5[i12 + 1].f1218i, constraintAnchorArr5[i12].f1218i, 0, 8);
                                size = size;
                                i38 = i38;
                            } else {
                                if (constraintWidget15 != null) {
                                    ConstraintAnchor[] constraintAnchorArr6 = constraintWidget15.L;
                                    solverVariable7 = constraintAnchorArr6[i12].f1218i;
                                    int i39 = i12 + 1;
                                    solverVariable8 = constraintAnchorArr6[i39].f1218i;
                                    solverVariable9 = constraintAnchorArr5[i12].f1218i;
                                    solverVariable10 = constraintAnchorArr5[i39].f1218i;
                                    bVarL = cVar.l();
                                    bVarL.f1183b = 0.0f;
                                    f10 = 0.0f;
                                    if (f13 != 0.0f || f14 == f15) {
                                        bVarL.f1185d.f(solverVariable7, 1.0f);
                                        bVarL.f1185d.f(solverVariable8, -1.0f);
                                        bVarL.f1185d.f(solverVariable10, 1.0f);
                                        bVarL.f1185d.f(solverVariable9, -1.0f);
                                    } else if (f14 == 0.0f) {
                                        bVarL.f1185d.f(solverVariable7, 1.0f);
                                        bVarL.f1185d.f(solverVariable8, -1.0f);
                                    } else if (f15 == f10) {
                                        bVarL.f1185d.f(solverVariable9, 1.0f);
                                        bVarL.f1185d.f(solverVariable10, -1.0f);
                                    } else {
                                        float f16 = (f14 / f13) / (f15 / f13);
                                        bVarL.f1185d.f(solverVariable7, 1.0f);
                                        bVarL.f1185d.f(solverVariable8, -1.0f);
                                        bVarL.f1185d.f(solverVariable10, f16);
                                        bVarL.f1185d.f(solverVariable9, -f16);
                                    }
                                    cVar.c(bVarL);
                                } else {
                                    f15 = f15;
                                }
                                constraintWidget15 = constraintWidget16;
                                f14 = f15;
                            }
                        } else {
                            if (cVar3.f1341p) {
                                arrayList2 = arrayList3;
                                cVar.e(constraintAnchorArr5[i12 + 1].f1218i, constraintAnchorArr5[i12].f1218i, 0, 4);
                            } else {
                                f15 = 1.0f;
                                arrayList2 = arrayList3;
                                if (f15 == f10) {
                                    cVar.e(constraintAnchorArr5[i12 + 1].f1218i, constraintAnchorArr5[i12].f1218i, 0, 8);
                                } else {
                                    if (constraintWidget15 != null) {
                                        ConstraintAnchor[] constraintAnchorArr7 = constraintWidget15.L;
                                        solverVariable7 = constraintAnchorArr7[i12].f1218i;
                                        int i310 = i12 + 1;
                                        solverVariable8 = constraintAnchorArr7[i310].f1218i;
                                        solverVariable9 = constraintAnchorArr5[i12].f1218i;
                                        solverVariable10 = constraintAnchorArr5[i310].f1218i;
                                        bVarL = cVar.l();
                                        bVarL.f1183b = 0.0f;
                                        f10 = 0.0f;
                                        if (f13 != 0.0f) {
                                            bVarL.f1185d.f(solverVariable7, 1.0f);
                                            bVarL.f1185d.f(solverVariable8, -1.0f);
                                            bVarL.f1185d.f(solverVariable10, 1.0f);
                                            bVarL.f1185d.f(solverVariable9, -1.0f);
                                        } else {
                                            bVarL.f1185d.f(solverVariable7, 1.0f);
                                            bVarL.f1185d.f(solverVariable8, -1.0f);
                                            bVarL.f1185d.f(solverVariable10, 1.0f);
                                            bVarL.f1185d.f(solverVariable9, -1.0f);
                                        }
                                        cVar.c(bVarL);
                                    } else {
                                        f15 = f15;
                                    }
                                    constraintWidget15 = constraintWidget16;
                                    f14 = f15;
                                }
                            }
                            size = size;
                            i38 = i38;
                        }
                        i38++;
                        arrayList3 = arrayList2;
                        size = size;
                    }
                }
                if (constraintWidget12 == null || !(constraintWidget12 == constraintWidget13 || z24)) {
                    constraintWidget = constraintWidget13;
                    if (!z11 || constraintWidget12 == null) {
                        if (z12 && constraintWidget12 != null) {
                            int i40 = cVar3.f1335j;
                            boolean z25 = i40 > 0 && cVar3.f1334i == i40;
                            ConstraintWidget constraintWidget17 = constraintWidget12;
                            ConstraintWidget constraintWidget18 = constraintWidget17;
                            while (constraintWidget17 != null) {
                                ConstraintWidget constraintWidget19 = constraintWidget17.f1237i0[i10];
                                while (constraintWidget19 != null && constraintWidget19.f1225c0 == 8) {
                                    constraintWidget19 = constraintWidget19.f1237i0[i10];
                                }
                                if (constraintWidget17 != constraintWidget12 && constraintWidget17 != constraintWidget && constraintWidget19 != null) {
                                    if (constraintWidget19 == constraintWidget) {
                                        constraintWidget19 = null;
                                    }
                                    ConstraintAnchor[] constraintAnchorArr8 = constraintWidget17.L;
                                    ConstraintAnchor constraintAnchor17 = constraintAnchorArr8[i12];
                                    SolverVariable solverVariable12 = constraintAnchor17.f1218i;
                                    int i41 = i12 + 1;
                                    SolverVariable solverVariable13 = constraintWidget18.L[i41].f1218i;
                                    int iE2 = constraintAnchor17.e();
                                    int iE3 = constraintAnchorArr8[i41].e();
                                    if (constraintWidget19 != null) {
                                        constraintAnchor = constraintWidget19.L[i12];
                                        solverVariable2 = constraintAnchor.f1218i;
                                        ConstraintAnchor constraintAnchor18 = constraintAnchor.f1215f;
                                        solverVariable = constraintAnchor18 != null ? constraintAnchor18.f1218i : null;
                                    } else {
                                        ConstraintAnchor constraintAnchor19 = constraintWidget.L[i12];
                                        SolverVariable solverVariable14 = constraintAnchor19 != null ? constraintAnchor19.f1218i : null;
                                        solverVariable = constraintAnchorArr8[i41].f1218i;
                                        constraintAnchor = constraintAnchor19;
                                        solverVariable2 = solverVariable14;
                                    }
                                    if (constraintAnchor != null) {
                                        iE3 += constraintAnchor.e();
                                    }
                                    int iE4 = constraintWidget18.L[i41].e() + iE2;
                                    SolverVariable solverVariable15 = solverVariable2;
                                    int i42 = iE3;
                                    SolverVariable solverVariable16 = solverVariable;
                                    int i43 = z25 ? 8 : 4;
                                    if (solverVariable12 != null && solverVariable13 != null && solverVariable15 != null && solverVariable16 != null) {
                                        cVar.b(solverVariable12, solverVariable13, iE4, 0.5f, solverVariable15, solverVariable16, i42, i43);
                                    }
                                    constraintWidget19 = constraintWidget19;
                                }
                                if (constraintWidget17.f1225c0 != 8) {
                                    constraintWidget18 = constraintWidget17;
                                }
                                constraintWidget17 = constraintWidget19;
                            }
                            ConstraintAnchor constraintAnchor20 = constraintWidget12.L[i12];
                            ConstraintAnchor constraintAnchor21 = constraintWidget5.L[i12].f1215f;
                            int i44 = i12 + 1;
                            ConstraintAnchor constraintAnchor22 = constraintWidget.L[i44];
                            ConstraintAnchor constraintAnchor23 = constraintWidget11.L[i44].f1215f;
                            if (constraintAnchor21 == null) {
                                cVar2 = cVar;
                            } else {
                                if (constraintWidget12 != constraintWidget) {
                                    cVar.e(constraintAnchor20.f1218i, constraintAnchor21.f1218i, constraintAnchor20.e(), 5);
                                } else if (constraintAnchor23 != null) {
                                    cVar2 = cVar;
                                    cVar2.b(constraintAnchor20.f1218i, constraintAnchor21.f1218i, constraintAnchor20.e(), 0.5f, constraintAnchor22.f1218i, constraintAnchor23.f1218i, constraintAnchor22.e(), 5);
                                }
                                cVar2 = cVar;
                            }
                            if (constraintAnchor23 != null && constraintWidget12 != constraintWidget) {
                                cVar2.e(constraintAnchor22.f1218i, constraintAnchor23.f1218i, -constraintAnchor22.e(), 5);
                            }
                        }
                        if ((z11 || z12) && constraintWidget12 != null && constraintWidget12 != constraintWidget) {
                            constraintAnchorArr2 = constraintWidget12.L;
                            ConstraintAnchor constraintAnchor24 = constraintAnchorArr2[i12];
                            i16 = i12 + 1;
                            constraintAnchor3 = constraintWidget.L[i16];
                            constraintAnchor4 = constraintAnchor24.f1215f;
                            if (constraintAnchor4 != null) {
                                solverVariable5 = constraintAnchor4.f1218i;
                            } else {
                                solverVariable5 = null;
                            }
                            constraintAnchor5 = constraintAnchor3.f1215f;
                            if (constraintAnchor5 != null) {
                                solverVariable6 = constraintAnchor5.f1218i;
                            } else {
                                solverVariable6 = null;
                            }
                            if (constraintWidget11 != constraintWidget) {
                                ConstraintAnchor constraintAnchor25 = constraintWidget11.L[i16].f1215f;
                                solverVariable6 = constraintAnchor25 != null ? constraintAnchor25.f1218i : null;
                            }
                            if (constraintWidget12 == constraintWidget) {
                                constraintAnchor3 = constraintAnchorArr2[i16];
                            }
                            if (solverVariable5 == null && solverVariable6 != null) {
                                cVar2.b(constraintAnchor24.f1218i, solverVariable5, constraintAnchor24.e(), 0.5f, solverVariable6, constraintAnchor3.f1218i, constraintWidget.L[i16].e(), 5);
                            }
                        }
                    } else {
                        int i45 = cVar3.f1335j;
                        boolean z26 = i45 > 0 && cVar3.f1334i == i45;
                        ConstraintWidget constraintWidget20 = constraintWidget12;
                        ConstraintWidget constraintWidget21 = constraintWidget20;
                        while (constraintWidget20 != null) {
                            ConstraintWidget constraintWidget22 = constraintWidget20.f1237i0[i10];
                            while (constraintWidget22 != null && constraintWidget22.f1225c0 == 8) {
                                constraintWidget22 = constraintWidget22.f1237i0[i10];
                            }
                            if (constraintWidget22 != null || constraintWidget20 == constraintWidget) {
                                ConstraintAnchor[] constraintAnchorArr9 = constraintWidget20.L;
                                ConstraintAnchor constraintAnchor26 = constraintAnchorArr9[i12];
                                SolverVariable solverVariable17 = constraintAnchor26.f1218i;
                                ConstraintAnchor constraintAnchor27 = constraintAnchor26.f1215f;
                                SolverVariable solverVariable18 = constraintAnchor27 != null ? constraintAnchor27.f1218i : null;
                                if (constraintWidget21 != constraintWidget20) {
                                    solverVariable18 = constraintWidget21.L[i12 + 1].f1218i;
                                } else if (constraintWidget20 == constraintWidget12 && constraintWidget21 == constraintWidget20) {
                                    ConstraintAnchor constraintAnchor28 = constraintWidget5.L[i12].f1215f;
                                    solverVariable18 = constraintAnchor28 != null ? constraintAnchor28.f1218i : null;
                                }
                                int iE5 = constraintAnchor26.e();
                                int i46 = i12 + 1;
                                int iE6 = constraintAnchorArr9[i46].e();
                                if (constraintWidget22 != null) {
                                    constraintAnchor2 = constraintWidget22.L[i12];
                                    solverVariable3 = constraintAnchor2.f1218i;
                                    solverVariable4 = constraintAnchorArr9[i46].f1218i;
                                } else {
                                    constraintAnchor2 = constraintWidget11.L[i46].f1215f;
                                    solverVariable3 = constraintAnchor2 != null ? constraintAnchor2.f1218i : null;
                                    solverVariable4 = constraintAnchorArr9[i46].f1218i;
                                }
                                if (constraintAnchor2 != null) {
                                    iE6 += constraintAnchor2.e();
                                }
                                if (constraintWidget21 != null) {
                                    iE5 += constraintWidget21.L[i46].e();
                                }
                                if (solverVariable17 == null || solverVariable18 == null || solverVariable3 == null || solverVariable4 == null) {
                                    constraintWidget2 = constraintWidget5;
                                    i15 = 8;
                                } else {
                                    if (constraintWidget20 == constraintWidget12) {
                                        iE5 = constraintWidget12.L[i12].e();
                                    }
                                    if (constraintWidget20 == constraintWidget) {
                                        iE6 = constraintWidget.L[i46].e();
                                    }
                                    constraintWidget2 = constraintWidget5;
                                    i15 = 8;
                                    cVar.b(solverVariable17, solverVariable18, iE5, 0.5f, solverVariable3, solverVariable4, iE6, z26 ? 8 : 5);
                                }
                            } else {
                                constraintWidget2 = constraintWidget5;
                                i15 = 8;
                            }
                            if (constraintWidget20.f1225c0 != i15) {
                                constraintWidget21 = constraintWidget20;
                            }
                            constraintWidget20 = constraintWidget22;
                            constraintWidget21 = constraintWidget21;
                            constraintWidget5 = constraintWidget2;
                        }
                    }
                } else {
                    ConstraintAnchor constraintAnchor29 = constraintWidget5.L[i12];
                    int i47 = i12 + 1;
                    ConstraintAnchor constraintAnchor30 = constraintWidget11.L[i47];
                    ConstraintAnchor constraintAnchor31 = constraintAnchor29.f1215f;
                    SolverVariable solverVariable19 = constraintAnchor31 != null ? constraintAnchor31.f1218i : null;
                    ConstraintAnchor constraintAnchor32 = constraintAnchor30.f1215f;
                    SolverVariable solverVariable20 = constraintAnchor32 != null ? constraintAnchor32.f1218i : null;
                    ConstraintAnchor constraintAnchor33 = constraintWidget12.L[i12];
                    ConstraintAnchor constraintAnchor34 = constraintWidget13.L[i47];
                    if (solverVariable19 == null || solverVariable20 == null) {
                        constraintWidget = constraintWidget13;
                    } else {
                        SolverVariable solverVariable21 = solverVariable19;
                        constraintWidget = constraintWidget13;
                        cVar.b(constraintAnchor33.f1218i, solverVariable21, constraintAnchor33.e(), i10 == 0 ? constraintWidget14.Z : constraintWidget14.f1221a0, solverVariable20, constraintAnchor34.f1218i, constraintAnchor34.e(), 7);
                    }
                }
                cVar2 = cVar;
                if (z11) {
                    constraintAnchorArr2 = constraintWidget12.L;
                    ConstraintAnchor constraintAnchor210 = constraintAnchorArr2[i12];
                    i16 = i12 + 1;
                    constraintAnchor3 = constraintWidget.L[i16];
                    constraintAnchor4 = constraintAnchor210.f1215f;
                    if (constraintAnchor4 != null) {
                        solverVariable5 = constraintAnchor4.f1218i;
                    } else {
                        solverVariable5 = null;
                    }
                    constraintAnchor5 = constraintAnchor3.f1215f;
                    if (constraintAnchor5 != null) {
                        solverVariable6 = constraintAnchor5.f1218i;
                    } else {
                        solverVariable6 = null;
                    }
                    if (constraintWidget11 != constraintWidget) {
                        ConstraintAnchor constraintAnchor211 = constraintWidget11.L[i16].f1215f;
                        solverVariable6 = constraintAnchor211 != null ? constraintAnchor211.f1218i : null;
                    }
                    if (constraintWidget12 == constraintWidget) {
                        constraintAnchor3 = constraintAnchorArr2[i16];
                    }
                    if (solverVariable5 == null) {
                    }
                } else {
                    constraintAnchorArr2 = constraintWidget12.L;
                    ConstraintAnchor constraintAnchor212 = constraintAnchorArr2[i12];
                    i16 = i12 + 1;
                    constraintAnchor3 = constraintWidget.L[i16];
                    constraintAnchor4 = constraintAnchor212.f1215f;
                    if (constraintAnchor4 != null) {
                        solverVariable5 = constraintAnchor4.f1218i;
                    } else {
                        solverVariable5 = null;
                    }
                    constraintAnchor5 = constraintAnchor3.f1215f;
                    if (constraintAnchor5 != null) {
                        solverVariable6 = constraintAnchor5.f1218i;
                    } else {
                        solverVariable6 = null;
                    }
                    if (constraintWidget11 != constraintWidget) {
                        ConstraintAnchor constraintAnchor213 = constraintWidget11.L[i16].f1215f;
                        solverVariable6 = constraintAnchor213 != null ? constraintAnchor213.f1218i : null;
                    }
                    if (constraintWidget12 == constraintWidget) {
                        constraintAnchor3 = constraintAnchorArr2[i16];
                    }
                    if (solverVariable5 == null) {
                    }
                }
            } else {
                i14 = i20;
                cVarArr2 = cVarArr3;
            }
            i21 = i13 + 1;
            dVar2 = dVar;
            i20 = i14;
            cVarArr3 = cVarArr2;
        }
    }
}
