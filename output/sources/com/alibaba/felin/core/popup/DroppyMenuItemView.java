package com.alibaba.felin.core.popup;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DroppyMenuItemView extends LinearLayout {
    public DroppyMenuItemView(Context context) {
        this(context, null);
    }

    public DroppyMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130969218);
    }

    public DroppyMenuItemView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25112y0, i12, 0);
        Drawable drawable = getResources().getDrawable(2131231728);
        float dimension = getResources().getDimension(2131165520);
        float dimension2 = getResources().getDimension(2131165519);
        boolean z12 = getResources().getBoolean(2131034119);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(10, dimension);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(11, dimension2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        setMinimumWidth((int) dimension3);
        setMinimumHeight((int) dimension4);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(8, -1);
        int layoutDimension2 = typedArrayObtainStyledAttributes.getLayoutDimension(9, -2);
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(layoutDimension, layoutDimension2);
        } else {
            layoutParams.width = layoutDimension;
            layoutParams.height = layoutDimension2;
        }
        setClickable(typedArrayObtainStyledAttributes.getBoolean(7, z12));
        setOrientation(0);
        setGravity(typedArrayObtainStyledAttributes.getInteger(0, 16));
        setPadding((int) typedArrayObtainStyledAttributes.getDimension(3, (int) getResources().getDimension(2131165522)), (int) typedArrayObtainStyledAttributes.getDimension(4, (int) getResources().getDimension(2131165524)), (int) typedArrayObtainStyledAttributes.getDimension(5, (int) getResources().getDimension(2131165523)), (int) typedArrayObtainStyledAttributes.getDimension(6, (int) getResources().getDimension(2131165521)));
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(2);
        if (drawable2 != null) {
            setBackgroundDrawable(drawable2);
        } else {
            setBackgroundDrawable(drawable);
        }
        setLayoutParams(layoutParams);
        typedArrayObtainStyledAttributes.recycle();
    }
}
