package l1;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c extends ConstraintWidget {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public ArrayList<ConstraintWidget> f60430n0 = new ArrayList<>();

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void C() {
        this.f60430n0.clear();
        super.C();
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void E(k1.a aVar) {
        super.E(aVar);
        int size = this.f60430n0.size();
        for (int i12 = 0; i12 < size; i12++) {
            this.f60430n0.get(i12).E(aVar);
        }
    }

    public void O() {
        ArrayList<ConstraintWidget> arrayList = this.f60430n0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            ConstraintWidget constraintWidget = this.f60430n0.get(i12);
            if (constraintWidget instanceof c) {
                ((c) constraintWidget).O();
            }
        }
    }
}
