package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<ConstraintWidget> f1288a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f1289b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.constraintlayout.solver.widgets.d f1290c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ConstraintWidget.DimensionBehaviour f1291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ConstraintWidget.DimensionBehaviour f1292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1293c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1294d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1295e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1296f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1297g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f1298h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f1299i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1300j;
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.solver.widgets.analyzer.b$b, reason: collision with other inner class name */
    public interface InterfaceC0010b {
    }

    public b(androidx.constraintlayout.solver.widgets.d dVar) {
        this.f1290c = dVar;
    }

    public final boolean a(InterfaceC0010b interfaceC0010b, ConstraintWidget constraintWidget, int i10) {
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.O;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        a aVar = this.f1289b;
        aVar.f1291a = dimensionBehaviour;
        aVar.f1292b = dimensionBehaviourArr[1];
        aVar.f1293c = constraintWidget.r();
        aVar.f1294d = constraintWidget.o();
        aVar.f1299i = false;
        aVar.f1300j = i10;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = aVar.f1291a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z10 = dimensionBehaviour2 == dimensionBehaviour3;
        boolean z11 = aVar.f1292b == dimensionBehaviour3;
        boolean z12 = z10 && constraintWidget.S > 0.0f;
        boolean z13 = z11 && constraintWidget.S > 0.0f;
        int[] iArr = constraintWidget.f1246n;
        if (z12 && iArr[0] == 4) {
            aVar.f1291a = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (z13 && iArr[1] == 4) {
            aVar.f1292b = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        ((ConstraintLayout.b) interfaceC0010b).b(constraintWidget, aVar);
        constraintWidget.L(aVar.f1295e);
        constraintWidget.I(aVar.f1296f);
        constraintWidget.f1257y = aVar.f1298h;
        constraintWidget.F(aVar.f1297g);
        aVar.f1300j = 0;
        return aVar.f1299i;
    }

    public final void b(androidx.constraintlayout.solver.widgets.d dVar, int i10, int i11) {
        int i12 = dVar.X;
        int i13 = dVar.Y;
        dVar.X = 0;
        dVar.Y = 0;
        dVar.L(i10);
        dVar.I(i11);
        if (i12 < 0) {
            dVar.X = 0;
        } else {
            dVar.X = i12;
        }
        if (i13 < 0) {
            dVar.Y = 0;
        } else {
            dVar.Y = i13;
        }
        this.f1290c.O();
    }

    public final void c(androidx.constraintlayout.solver.widgets.d dVar) {
        ArrayList<ConstraintWidget> arrayList = this.f1288a;
        arrayList.clear();
        int size = dVar.f14494n0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = dVar.f14494n0.get(i10);
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.O;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (dimensionBehaviour == dimensionBehaviour2 || dimensionBehaviourArr[1] == dimensionBehaviour2) {
                arrayList.add(constraintWidget);
            }
        }
        dVar.f1344p0.f1304b = true;
    }
}
