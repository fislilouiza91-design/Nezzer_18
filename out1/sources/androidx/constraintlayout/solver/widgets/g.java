package androidx.constraintlayout.solver.widgets;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean[] f1380a = new boolean[3];

    public static void a(d dVar, androidx.constraintlayout.solver.c cVar, ConstraintWidget constraintWidget) {
        constraintWidget.f1238j = -1;
        constraintWidget.f1240k = -1;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = dVar.O[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour != dimensionBehaviour2 && constraintWidget.O[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            ConstraintAnchor constraintAnchor = constraintWidget.D;
            int i10 = constraintAnchor.f1216g;
            int iR = dVar.r();
            ConstraintAnchor constraintAnchor2 = constraintWidget.F;
            int i11 = iR - constraintAnchor2.f1216g;
            constraintAnchor.f1218i = cVar.k(constraintAnchor);
            constraintAnchor2.f1218i = cVar.k(constraintAnchor2);
            cVar.d(constraintAnchor.f1218i, i10);
            cVar.d(constraintAnchor2.f1218i, i11);
            constraintWidget.f1238j = 2;
            constraintWidget.U = i10;
            int i12 = i11 - i10;
            constraintWidget.Q = i12;
            int i13 = constraintWidget.X;
            if (i12 < i13) {
                constraintWidget.Q = i13;
            }
        }
        if (dVar.O[1] == dimensionBehaviour2 || constraintWidget.O[1] != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            return;
        }
        ConstraintAnchor constraintAnchor3 = constraintWidget.E;
        int i14 = constraintAnchor3.f1216g;
        int iO = dVar.o();
        ConstraintAnchor constraintAnchor4 = constraintWidget.G;
        int i15 = iO - constraintAnchor4.f1216g;
        constraintAnchor3.f1218i = cVar.k(constraintAnchor3);
        constraintAnchor4.f1218i = cVar.k(constraintAnchor4);
        cVar.d(constraintAnchor3.f1218i, i14);
        cVar.d(constraintAnchor4.f1218i, i15);
        if (constraintWidget.W > 0 || constraintWidget.f1225c0 == 8) {
            ConstraintAnchor constraintAnchor5 = constraintWidget.H;
            constraintAnchor5.f1218i = cVar.k(constraintAnchor5);
            cVar.d(constraintAnchor5.f1218i, constraintWidget.W + i14);
        }
        constraintWidget.f1240k = 2;
        constraintWidget.V = i14;
        int i16 = i15 - i14;
        constraintWidget.R = i16;
        int i17 = constraintWidget.Y;
        if (i16 < i17) {
            constraintWidget.R = i17;
        }
    }

    public static final boolean b(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
