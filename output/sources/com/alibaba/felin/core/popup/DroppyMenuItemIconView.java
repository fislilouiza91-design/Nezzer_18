package com.alibaba.felin.core.popup;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DroppyMenuItemIconView extends AppCompatImageView {
    public DroppyMenuItemIconView(Context context) {
        this(context, null);
    }

    public DroppyMenuItemIconView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130969217);
    }

    public DroppyMenuItemIconView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        int dimension = (int) getResources().getDimension(2131165518);
        int dimension2 = (int) getResources().getDimension(2131165517);
        int dimension3 = (int) getResources().getDimension(2131165515);
        int dimension4 = (int) getResources().getDimension(2131165516);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25102w0, i12, 0);
        int dimension5 = (int) typedArrayObtainStyledAttributes.getDimension(5, dimension);
        int dimension6 = (int) typedArrayObtainStyledAttributes.getDimension(6, dimension2);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(1, -2);
        int layoutDimension2 = typedArrayObtainStyledAttributes.getLayoutDimension(2, -2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(layoutDimension, layoutDimension2);
        layoutParams.rightMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimension4);
        layoutParams.leftMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimension3);
        layoutParams.width = layoutDimension;
        layoutParams.height = layoutDimension2;
        layoutParams.weight = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        layoutParams.gravity = typedArrayObtainStyledAttributes.getInteger(0, 8388627);
        setMaxHeight(dimension5);
        setMaxHeight(dimension6);
        setLayoutParams(layoutParams);
        typedArrayObtainStyledAttributes.recycle();
    }
}
