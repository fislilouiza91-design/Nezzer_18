package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MotionHelper extends ConstraintHelper implements MotionLayout.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f858e;
    protected View[] views;

    public MotionHelper(Context context) {
        super(context);
        this.f856c = false;
        this.f857d = false;
    }

    public float getProgress() {
        return this.f858e;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void init(AttributeSet attributeSet) {
        super.init(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.B2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 1) {
                    this.f856c = typedArrayObtainStyledAttributes.getBoolean(index, this.f856c);
                } else if (index == 0) {
                    this.f857d = typedArrayObtainStyledAttributes.getBoolean(index, this.f857d);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public boolean isUseOnHide() {
        return this.f857d;
    }

    public boolean isUsedOnShow() {
        return this.f856c;
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
    public void onTransitionChange(MotionLayout motionLayout, int i10, int i11, float f10) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
    public void onTransitionCompleted(MotionLayout motionLayout, int i10) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
    public void onTransitionStarted(MotionLayout motionLayout, int i10, int i11) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
    public void onTransitionTrigger(MotionLayout motionLayout, int i10, boolean z10, float f10) {
    }

    public void setProgress(View view, float f10) {
    }

    public void setProgress(float f10) {
        this.f858e = f10;
        int i10 = 0;
        if (this.mCount > 0) {
            this.views = getViews((ConstraintLayout) getParent());
            while (i10 < this.mCount) {
                setProgress(this.views[i10], f10);
                i10++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i10 < childCount) {
            View childAt = viewGroup.getChildAt(i10);
            if (!(childAt instanceof MotionHelper)) {
                setProgress(childAt, f10);
            }
            i10++;
        }
    }

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f856c = false;
        this.f857d = false;
        init(attributeSet);
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f856c = false;
        this.f857d = false;
        init(attributeSet);
    }
}
