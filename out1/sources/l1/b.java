package l1;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.h;
import androidx.constraintlayout.solver.widgets.analyzer.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b extends ConstraintWidget implements a {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public ConstraintWidget[] f14492n0 = new ConstraintWidget[4];

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f14493o0 = 0;

    public final void O(int i10, n nVar, ArrayList arrayList) {
        for (int i11 = 0; i11 < this.f14493o0; i11++) {
            ConstraintWidget constraintWidget = this.f14492n0[i11];
            ArrayList<ConstraintWidget> arrayList2 = nVar.f1321a;
            if (!arrayList2.contains(constraintWidget)) {
                arrayList2.add(constraintWidget);
            }
        }
        for (int i12 = 0; i12 < this.f14493o0; i12++) {
            h.a(this.f14492n0[i12], i10, arrayList, nVar);
        }
    }

    @Override // l1.a
    public final void a(ConstraintWidget constraintWidget) {
        if (constraintWidget == this || constraintWidget == null) {
            return;
        }
        int i10 = this.f14493o0 + 1;
        ConstraintWidget[] constraintWidgetArr = this.f14492n0;
        if (i10 > constraintWidgetArr.length) {
            this.f14492n0 = (ConstraintWidget[]) Arrays.copyOf(constraintWidgetArr, constraintWidgetArr.length * 2);
        }
        ConstraintWidget[] constraintWidgetArr2 = this.f14492n0;
        int i11 = this.f14493o0;
        constraintWidgetArr2[i11] = constraintWidget;
        this.f14493o0 = i11 + 1;
    }

    @Override // l1.a
    public final void b() {
        this.f14493o0 = 0;
        Arrays.fill(this.f14492n0, (Object) null);
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void j(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        super.j(constraintWidget, map);
        b bVar = (b) constraintWidget;
        this.f14493o0 = 0;
        int i10 = bVar.f14493o0;
        for (int i11 = 0; i11 < i10; i11++) {
            a(map.get(bVar.f14492n0[i11]));
        }
    }

    public void c() {
    }
}
