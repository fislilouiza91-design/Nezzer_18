package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.e;
import androidx.constraintlayout.solver.widgets.h;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.b;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class Flow extends VirtualLayout {
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public static final int HORIZONTAL = 0;
    public static final int HORIZONTAL_ALIGN_CENTER = 2;
    public static final int HORIZONTAL_ALIGN_END = 1;
    public static final int HORIZONTAL_ALIGN_START = 0;
    public static final int VERTICAL = 1;
    public static final int VERTICAL_ALIGN_BASELINE = 3;
    public static final int VERTICAL_ALIGN_BOTTOM = 1;
    public static final int VERTICAL_ALIGN_CENTER = 2;
    public static final int VERTICAL_ALIGN_TOP = 0;
    public static final int WRAP_ALIGNED = 2;
    public static final int WRAP_CHAIN = 1;
    public static final int WRAP_NONE = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f846e;

    public Flow(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public void init(AttributeSet attributeSet) {
        super.init(attributeSet);
        this.f846e = new e();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.g0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f846e.S0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    e eVar = this.f846e;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    eVar.f1381p0 = dimensionPixelSize;
                    eVar.f1382q0 = dimensionPixelSize;
                    eVar.f1383r0 = dimensionPixelSize;
                    eVar.f1384s0 = dimensionPixelSize;
                } else if (index == 11) {
                    e eVar2 = this.f846e;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    eVar2.f1383r0 = dimensionPixelSize2;
                    eVar2.f1385t0 = dimensionPixelSize2;
                    eVar2.f1386u0 = dimensionPixelSize2;
                } else if (index == 12) {
                    this.f846e.f1384s0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.f846e.f1385t0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.f846e.f1381p0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.f846e.f1386u0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.f846e.f1382q0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 38) {
                    this.f846e.Q0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 28) {
                    this.f846e.A0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 37) {
                    this.f846e.B0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 22) {
                    this.f846e.C0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 30) {
                    this.f846e.E0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 24) {
                    this.f846e.D0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 32) {
                    this.f846e.F0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 26) {
                    this.f846e.G0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 21) {
                    this.f846e.I0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 29) {
                    this.f846e.K0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 23) {
                    this.f846e.J0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 31) {
                    this.f846e.L0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 35) {
                    this.f846e.H0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 25) {
                    this.f846e.O0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 34) {
                    this.f846e.P0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 27) {
                    this.f846e.M0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 36) {
                    this.f846e.N0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 33) {
                    this.f846e.R0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mHelperWidget = this.f846e;
        validateParams();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void loadParameters(b.a aVar, l1.b bVar, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        super.loadParameters(aVar, bVar, layoutParams, sparseArray);
        if (bVar instanceof e) {
            e eVar = (e) bVar;
            int i10 = layoutParams.R;
            if (i10 != -1) {
                eVar.S0 = i10;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @SuppressLint({"WrongCall"})
    public void onMeasure(int i10, int i11) {
        onMeasure(this.f846e, i10, i11);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void resolveRtl(ConstraintWidget constraintWidget, boolean z10) {
        e eVar = this.f846e;
        int i10 = eVar.f1383r0;
        if (i10 > 0 || eVar.f1384s0 > 0) {
            if (z10) {
                eVar.f1385t0 = eVar.f1384s0;
                eVar.f1386u0 = i10;
            } else {
                eVar.f1385t0 = i10;
                eVar.f1386u0 = eVar.f1384s0;
            }
        }
    }

    public void setFirstHorizontalBias(float f10) {
        this.f846e.I0 = f10;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.f846e.C0 = i10;
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.f846e.J0 = f10;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.f846e.D0 = i10;
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.f846e.O0 = i10;
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.f846e.G0 = f10;
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.f846e.M0 = i10;
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.f846e.A0 = i10;
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.f846e.R0 = i10;
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.f846e.S0 = i10;
        requestLayout();
    }

    public void setPadding(int i10) {
        e eVar = this.f846e;
        eVar.f1381p0 = i10;
        eVar.f1382q0 = i10;
        eVar.f1383r0 = i10;
        eVar.f1384s0 = i10;
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.f846e.f1382q0 = i10;
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.f846e.f1385t0 = i10;
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.f846e.f1386u0 = i10;
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.f846e.f1381p0 = i10;
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.f846e.P0 = i10;
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.f846e.H0 = f10;
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.f846e.N0 = i10;
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.f846e.B0 = i10;
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.f846e.Q0 = i10;
        requestLayout();
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    public void onMeasure(h hVar, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (hVar == null) {
            setMeasuredDimension(0, 0);
        } else {
            hVar.P(mode, size, mode2, size2);
            setMeasuredDimension(hVar.f1388w0, hVar.f1389x0);
        }
    }

    public Flow(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
