package com.alibaba.felin.core.popup;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DroppyMenuContainerView extends LinearLayout {
    public DroppyMenuContainerView(Context context) {
        this(context, null);
    }

    public DroppyMenuContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130969221);
    }

    public DroppyMenuContainerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setOrientation(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.z0, i10, 0);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(2, -2);
        int layoutDimension2 = typedArrayObtainStyledAttributes.getLayoutDimension(1, -2);
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(layoutDimension2, layoutDimension);
        } else {
            layoutParams.width = layoutDimension2;
            layoutParams.height = layoutDimension;
        }
        setLayoutParams(layoutParams);
        typedArrayObtainStyledAttributes.recycle();
    }
}
