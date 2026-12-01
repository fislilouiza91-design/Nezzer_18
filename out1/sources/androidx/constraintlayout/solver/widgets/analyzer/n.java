package androidx.constraintlayout.solver.widgets.analyzer;

import android.taobao.windvane.extra.uc.v;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f1320f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<ConstraintWidget> f1321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<a> f1324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1325e;

    public class a {
    }

    public final void a(ArrayList<n> arrayList) {
        int size = this.f1321a.size();
        if (this.f1325e != -1 && size > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                n nVar = arrayList.get(i10);
                if (this.f1325e == nVar.f1322b) {
                    c(this.f1323c, nVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(androidx.constraintlayout.solver.c cVar, int i10) {
        int iN;
        int iN2;
        ArrayList<ConstraintWidget> arrayList = this.f1321a;
        if (arrayList.size() == 0) {
            return 0;
        }
        androidx.constraintlayout.solver.widgets.d dVar = (androidx.constraintlayout.solver.widgets.d) arrayList.get(0).P;
        cVar.t();
        dVar.e(cVar, false);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList.get(i11).e(cVar, false);
        }
        if (i10 == 0 && dVar.f1350v0 > 0) {
            androidx.constraintlayout.solver.widgets.b.a(dVar, cVar, arrayList, 0);
        }
        if (i10 == 1 && dVar.f1351w0 > 0) {
            androidx.constraintlayout.solver.widgets.b.a(dVar, cVar, arrayList, 1);
        }
        try {
            cVar.p();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f1324d = new ArrayList<>();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            ConstraintWidget constraintWidget = arrayList.get(i12);
            a aVar = new a();
            new WeakReference(constraintWidget);
            androidx.constraintlayout.solver.c.n(constraintWidget.D);
            androidx.constraintlayout.solver.c.n(constraintWidget.E);
            androidx.constraintlayout.solver.c.n(constraintWidget.F);
            androidx.constraintlayout.solver.c.n(constraintWidget.G);
            androidx.constraintlayout.solver.c.n(constraintWidget.H);
            this.f1324d.add(aVar);
        }
        if (i10 == 0) {
            iN = androidx.constraintlayout.solver.c.n(dVar.D);
            iN2 = androidx.constraintlayout.solver.c.n(dVar.F);
            cVar.t();
        } else {
            iN = androidx.constraintlayout.solver.c.n(dVar.E);
            iN2 = androidx.constraintlayout.solver.c.n(dVar.G);
            cVar.t();
        }
        return iN2 - iN;
    }

    public final void c(int i10, n nVar) {
        for (ConstraintWidget constraintWidget : this.f1321a) {
            ArrayList<ConstraintWidget> arrayList = nVar.f1321a;
            if (!arrayList.contains(constraintWidget)) {
                arrayList.add(constraintWidget);
            }
            int i11 = nVar.f1322b;
            if (i10 == 0) {
                constraintWidget.f1243l0 = i11;
            } else {
                constraintWidget.f1245m0 = i11;
            }
        }
        this.f1325e = nVar.f1322b;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.f1323c;
        if (i10 == 0) {
            str = "Horizontal";
        } else if (i10 == 1) {
            str = "Vertical";
        } else {
            str = i10 == 2 ? "Both" : "Unknown";
        }
        sb2.append(str);
        sb2.append(" [");
        String strC = com.alibaba.fastjson.serializer.b.c(this.f1322b, "] <", sb2);
        for (ConstraintWidget constraintWidget : this.f1321a) {
            StringBuilder sbB = v.b(strC, " ");
            sbB.append(constraintWidget.f1227d0);
            strC = sbB.toString();
        }
        return android.taobao.windvane.jsbridge.api.d.b(strC, " >");
    }
}
