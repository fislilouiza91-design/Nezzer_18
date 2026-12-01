package com.alibaba.felin.core.popup;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DroppyMenuItemTitleView extends AppCompatTextView {
    public DroppyMenuItemTitleView(Context context) {
        this(context, null);
    }

    public DroppyMenuItemTitleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130969219);
    }

    public DroppyMenuItemTitleView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        int dimension = (int) getResources().getDimension(2131165527);
        int dimension2 = (int) getResources().getDimension(2131165526);
        int color = getResources().getColor(2131100089);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.x0, i10, 0);
        int dimension3 = (int) typedArrayObtainStyledAttributes.getDimension(5, dimension);
        int dimension4 = (int) typedArrayObtainStyledAttributes.getDimension(6, dimension2);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(3, -1);
        int layoutDimension2 = typedArrayObtainStyledAttributes.getLayoutDimension(4, -2);
        int color2 = typedArrayObtainStyledAttributes.getColor(0, color);
        setGravity(typedArrayObtainStyledAttributes.getInt(1, 16));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(layoutDimension, layoutDimension2);
        layoutParams.width = layoutDimension;
        layoutParams.height = layoutDimension2;
        layoutParams.weight = typedArrayObtainStyledAttributes.getFloat(7, 1.0f);
        layoutParams.gravity = typedArrayObtainStyledAttributes.getInteger(2, 8388629);
        setLayoutParams(layoutParams);
        setMinHeight(dimension3);
        setMinHeight(dimension4);
        setTextColor(color2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
