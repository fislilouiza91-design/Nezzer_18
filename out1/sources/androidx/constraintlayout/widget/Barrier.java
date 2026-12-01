package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class Barrier extends ConstraintHelper {
    public static final int BOTTOM = 3;
    public static final int END = 6;
    public static final int LEFT = 0;
    public static final int RIGHT = 1;
    public static final int START = 5;
    public static final int TOP = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.constraintlayout.solver.widgets.a f1428e;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public boolean allowsGoneWidget() {
        return this.f1428e.f1262q0;
    }

    public final void f(ConstraintWidget constraintWidget, int i10, boolean z10) {
        this.f1427d = i10;
        if (z10) {
            int i11 = this.f1426c;
            if (i11 == 5) {
                this.f1427d = 1;
            } else if (i11 == 6) {
                this.f1427d = 0;
            }
        } else {
            int i12 = this.f1426c;
            if (i12 == 5) {
                this.f1427d = 0;
            } else if (i12 == 6) {
                this.f1427d = 1;
            }
        }
        if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) {
            ((androidx.constraintlayout.solver.widgets.a) constraintWidget).f1261p0 = this.f1427d;
        }
    }

    public int getMargin() {
        return this.f1428e.f1263r0;
    }

    public int getType() {
        return this.f1426c;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void init(AttributeSet attributeSet) {
        super.init(attributeSet);
        this.f1428e = new androidx.constraintlayout.solver.widgets.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.g0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 15) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == 14) {
                    this.f1428e.f1262q0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == 16) {
                    this.f1428e.f1263r0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mHelperWidget = this.f1428e;
        validateParams();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void loadParameters(b.a aVar, l1.b bVar, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        super.loadParameters(aVar, bVar, layoutParams, sparseArray);
        if (bVar instanceof androidx.constraintlayout.solver.widgets.a) {
            androidx.constraintlayout.solver.widgets.a aVar2 = (androidx.constraintlayout.solver.widgets.a) bVar;
            f(aVar2, aVar.f1540d.f1547b0, ((androidx.constraintlayout.solver.widgets.d) bVar.P).f1346r0);
            b.C0012b c0012b = aVar.f1540d;
            aVar2.f1262q0 = c0012b.f1563j0;
            aVar2.f1263r0 = c0012b.f1549c0;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void resolveRtl(ConstraintWidget constraintWidget, boolean z10) {
        f(constraintWidget, this.f1426c, z10);
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f1428e.f1262q0 = z10;
    }

    public void setDpMargin(int i10) {
        this.f1428e.f1263r0 = (int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i10) {
        this.f1428e.f1263r0 = i10;
    }

    public void setType(int i10) {
        this.f1426c = i10;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        super.setVisibility(8);
    }
}
