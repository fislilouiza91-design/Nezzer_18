package com.alibaba.felin.core.expanel;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FepMaxHeightNestedScrollView extends NestedScrollView {
    public final int C;

    public FepMaxHeightNestedScrollView(Context context) {
        super(context);
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(this.C, Integer.MIN_VALUE));
    }

    public FepMaxHeightNestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.a1);
            this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 200);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public FepMaxHeightNestedScrollView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.a1);
            this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 200);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
