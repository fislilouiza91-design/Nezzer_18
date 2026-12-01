package l1;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c extends ConstraintWidget {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public ArrayList<ConstraintWidget> f14494n0 = new ArrayList<>();

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void C() {
        this.f14494n0.clear();
        super.C();
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void E(k1.a aVar) {
        super.E(aVar);
        int size = this.f14494n0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f14494n0.get(i10).E(aVar);
        }
    }

    public void O() {
        ArrayList<ConstraintWidget> arrayList = this.f14494n0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = this.f14494n0.get(i10);
            if (constraintWidget instanceof c) {
                ((c) constraintWidget).O();
            }
        }
    }
}
