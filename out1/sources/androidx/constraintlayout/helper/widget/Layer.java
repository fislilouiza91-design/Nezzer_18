package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class Layer extends ConstraintHelper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f853i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f854j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f855k;
    protected float mComputedCenterX;
    protected float mComputedCenterY;
    protected float mComputedMaxX;
    protected float mComputedMaxY;
    protected float mComputedMinX;
    protected float mComputedMinY;
    ConstraintLayout mContainer;
    boolean mNeedBounds;
    View[] mViews;

    public Layer(Context context) {
        super(context);
        this.f847c = Float.NaN;
        this.f848d = Float.NaN;
        this.f849e = Float.NaN;
        this.f850f = 1.0f;
        this.f851g = 1.0f;
        this.mComputedCenterX = Float.NaN;
        this.mComputedCenterY = Float.NaN;
        this.mComputedMaxX = Float.NaN;
        this.mComputedMaxY = Float.NaN;
        this.mComputedMinX = Float.NaN;
        this.mComputedMinY = Float.NaN;
        this.mNeedBounds = true;
        this.mViews = null;
        this.f852h = 0.0f;
        this.f853i = 0.0f;
    }

    public void calcCenters() {
        if (this.mContainer == null) {
            return;
        }
        if (this.mNeedBounds || Float.isNaN(this.mComputedCenterX) || Float.isNaN(this.mComputedCenterY)) {
            if (!Float.isNaN(this.f847c) && !Float.isNaN(this.f848d)) {
                this.mComputedCenterY = this.f848d;
                this.mComputedCenterX = this.f847c;
                return;
            }
            View[] views = getViews(this.mContainer);
            int left = views[0].getLeft();
            int top = views[0].getTop();
            int right = views[0].getRight();
            int bottom = views[0].getBottom();
            for (int i10 = 0; i10 < this.mCount; i10++) {
                View view = views[i10];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.mComputedMaxX = right;
            this.mComputedMaxY = bottom;
            this.mComputedMinX = left;
            this.mComputedMinY = top;
            if (Float.isNaN(this.f847c)) {
                this.mComputedCenterX = (left + right) / 2;
            } else {
                this.mComputedCenterX = this.f847c;
            }
            if (Float.isNaN(this.f848d)) {
                this.mComputedCenterY = (top + bottom) / 2;
            } else {
                this.mComputedCenterY = this.f848d;
            }
        }
    }

    public final void f() {
        int i10;
        if (this.mContainer == null || (i10 = this.mCount) == 0) {
            return;
        }
        View[] viewArr = this.mViews;
        if (viewArr == null || viewArr.length != i10) {
            this.mViews = new View[i10];
        }
        for (int i11 = 0; i11 < this.mCount; i11++) {
            this.mViews[i11] = this.mContainer.getViewById(this.mIds[i11]);
        }
    }

    public final void g() {
        if (this.mContainer == null) {
            return;
        }
        if (this.mViews == null) {
            f();
        }
        calcCenters();
        double radians = Float.isNaN(this.f849e) ? 0.0d : Math.toRadians(this.f849e);
        float fSin = (float) Math.sin(radians);
        float fCos = (float) Math.cos(radians);
        float f10 = this.f850f;
        float f11 = f10 * fCos;
        float f12 = this.f851g;
        float f13 = (-f12) * fSin;
        float f14 = f10 * fSin;
        float f15 = f12 * fCos;
        for (int i10 = 0; i10 < this.mCount; i10++) {
            View view = this.mViews[i10];
            int right = (view.getRight() + view.getLeft()) / 2;
            int bottom = (view.getBottom() + view.getTop()) / 2;
            float f16 = right - this.mComputedCenterX;
            float f17 = bottom - this.mComputedCenterY;
            float f18 = (((f13 * f17) + (f11 * f16)) - f16) + this.f852h;
            float f19 = (((f15 * f17) + (f16 * f14)) - f17) + this.f853i;
            view.setTranslationX(f18);
            view.setTranslationY(f19);
            view.setScaleY(this.f851g);
            view.setScaleX(this.f850f);
            if (!Float.isNaN(this.f849e)) {
                view.setRotation(this.f849e);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void init(AttributeSet attributeSet) {
        super.init(attributeSet);
        this.mUseViewMeasure = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.g0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 6) {
                    this.f854j = true;
                } else if (index == 13) {
                    this.f855k = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mContainer = (ConstraintLayout) getParent();
        if (this.f854j || this.f855k) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i10 = 0; i10 < this.mCount; i10++) {
                View viewById = this.mContainer.getViewById(this.mIds[i10]);
                if (viewById != null) {
                    if (this.f854j) {
                        viewById.setVisibility(visibility);
                    }
                    if (this.f855k && elevation > 0.0f) {
                        viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        applyLayoutFeatures();
    }

    @Override // android.view.View
    public void setPivotX(float f10) {
        this.f847c = f10;
        g();
    }

    @Override // android.view.View
    public void setPivotY(float f10) {
        this.f848d = f10;
        g();
    }

    @Override // android.view.View
    public void setRotation(float f10) {
        this.f849e = f10;
        g();
    }

    @Override // android.view.View
    public void setScaleX(float f10) {
        this.f850f = f10;
        g();
    }

    @Override // android.view.View
    public void setScaleY(float f10) {
        this.f851g = f10;
        g();
    }

    @Override // android.view.View
    public void setTranslationX(float f10) {
        this.f852h = f10;
        g();
    }

    @Override // android.view.View
    public void setTranslationY(float f10) {
        this.f853i = f10;
        g();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        applyLayoutFeatures();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void updatePostLayout(ConstraintLayout constraintLayout) {
        f();
        this.mComputedCenterX = Float.NaN;
        this.mComputedCenterY = Float.NaN;
        ConstraintWidget constraintWidget = ((ConstraintLayout.LayoutParams) getLayoutParams()).f1474l0;
        constraintWidget.L(0);
        constraintWidget.I(0);
        calcCenters();
        layout(((int) this.mComputedMinX) - getPaddingLeft(), ((int) this.mComputedMinY) - getPaddingTop(), getPaddingRight() + ((int) this.mComputedMaxX), getPaddingBottom() + ((int) this.mComputedMaxY));
        g();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void updatePreDraw(ConstraintLayout constraintLayout) {
        this.mContainer = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.f849e = rotation;
        } else {
            if (Float.isNaN(this.f849e)) {
                return;
            }
            this.f849e = rotation;
        }
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f847c = Float.NaN;
        this.f848d = Float.NaN;
        this.f849e = Float.NaN;
        this.f850f = 1.0f;
        this.f851g = 1.0f;
        this.mComputedCenterX = Float.NaN;
        this.mComputedCenterY = Float.NaN;
        this.mComputedMaxX = Float.NaN;
        this.mComputedMaxY = Float.NaN;
        this.mComputedMinX = Float.NaN;
        this.mComputedMinY = Float.NaN;
        this.mNeedBounds = true;
        this.mViews = null;
        this.f852h = 0.0f;
        this.f853i = 0.0f;
    }

    public Layer(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f847c = Float.NaN;
        this.f848d = Float.NaN;
        this.f849e = Float.NaN;
        this.f850f = 1.0f;
        this.f851g = 1.0f;
        this.mComputedCenterX = Float.NaN;
        this.mComputedCenterY = Float.NaN;
        this.mComputedMaxX = Float.NaN;
        this.mComputedMaxY = Float.NaN;
        this.mComputedMinX = Float.NaN;
        this.mComputedMinY = Float.NaN;
        this.mNeedBounds = true;
        this.mViews = null;
        this.f852h = 0.0f;
        this.f853i = 0.0f;
    }
}
