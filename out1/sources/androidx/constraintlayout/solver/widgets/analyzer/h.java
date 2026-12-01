package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    public static n a(ConstraintWidget constraintWidget, int i10, ArrayList<n> arrayList, n nVar) {
        int i11;
        int i12 = i10 == 0 ? constraintWidget.f1243l0 : constraintWidget.f1245m0;
        if (i12 != -1 && (nVar == null || i12 != nVar.f1322b)) {
            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                n nVar2 = arrayList.get(i13);
                if (nVar2.f1322b == i12) {
                    if (nVar != null) {
                        nVar.c(i10, nVar2);
                        arrayList.remove(nVar);
                    }
                    nVar = nVar2;
                    break;
                }
            }
        } else if (i12 != -1) {
            return nVar;
        }
        if (nVar == null) {
            if (constraintWidget instanceof l1.b) {
                l1.b bVar = (l1.b) constraintWidget;
                int i14 = 0;
                while (true) {
                    if (i14 >= bVar.f14493o0) {
                        i11 = -1;
                        break;
                    }
                    ConstraintWidget constraintWidget2 = bVar.f14492n0[i14];
                    if ((i10 == 0 && (i11 = constraintWidget2.f1243l0) != -1) || (i10 == 1 && (i11 = constraintWidget2.f1245m0) != -1)) {
                        break;
                    }
                    i14++;
                }
                if (i11 != -1) {
                    for (int i15 = 0; i15 < arrayList.size(); i15++) {
                        n nVar3 = arrayList.get(i15);
                        if (nVar3.f1322b == i11) {
                            nVar = nVar3;
                            break;
                        }
                    }
                }
            }
            if (nVar == null) {
                nVar = new n();
                nVar.f1321a = new ArrayList<>();
                nVar.f1324d = null;
                nVar.f1325e = -1;
                int i16 = n.f1320f;
                n.f1320f = i16 + 1;
                nVar.f1322b = i16;
                nVar.f1323c = i10;
            }
            arrayList.add(nVar);
        }
        ArrayList<ConstraintWidget> arrayList2 = nVar.f1321a;
        if (arrayList2.contains(constraintWidget)) {
            return nVar;
        }
        arrayList2.add(constraintWidget);
        if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.f) {
            androidx.constraintlayout.solver.widgets.f fVar = (androidx.constraintlayout.solver.widgets.f) constraintWidget;
            fVar.f1376q0.c(fVar.f1377r0 == 0 ? 1 : 0, nVar, arrayList);
        }
        int i17 = nVar.f1322b;
        if (i10 == 0) {
            constraintWidget.f1243l0 = i17;
            constraintWidget.D.c(i10, nVar, arrayList);
            constraintWidget.F.c(i10, nVar, arrayList);
        } else {
            constraintWidget.f1245m0 = i17;
            constraintWidget.E.c(i10, nVar, arrayList);
            constraintWidget.H.c(i10, nVar, arrayList);
            constraintWidget.G.c(i10, nVar, arrayList);
        }
        constraintWidget.K.c(i10, nVar, arrayList);
        return nVar;
    }

    public static boolean b(ConstraintWidget.DimensionBehaviour dimensionBehaviour, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, ConstraintWidget.DimensionBehaviour dimensionBehaviour3, ConstraintWidget.DimensionBehaviour dimensionBehaviour4) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour6;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.FIXED;
        return (dimensionBehaviour3 == dimensionBehaviour7 || dimensionBehaviour3 == (dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour != dimensionBehaviour6)) || (dimensionBehaviour4 == dimensionBehaviour7 || dimensionBehaviour4 == (dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour2 != dimensionBehaviour5));
    }
}
