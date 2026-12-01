package com.google.android.gms.common.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zaaa extends Button {
    public zaaa(Context context, @Nullable AttributeSet attributeSet) {
        super(context, null, R.attr.buttonStyle);
    }

    public static final int a(int i, int i2, int i3, int i4) {
        if (i == 0) {
            return i2;
        }
        if (i == 1) {
            return i3;
        }
        if (i == 2) {
            return i4;
        }
        throw new IllegalStateException(androidx.appcompat.view.menu.c.a(i, "Unknown color scheme: "));
    }

    public final void zaa(Resources resources, int i, int i2) {
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(14.0f);
        int i3 = (int) ((resources.getDisplayMetrics().density * 48.0f) + 0.5f);
        setMinHeight(i3);
        setMinWidth(i3);
        int iA = a(i2, 2131231648, 2131231653, 2131231653);
        int iA2 = a(i2, 2131231657, 2131231662, 2131231662);
        if (i == 0 || i == 1) {
            iA = iA2;
        } else if (i != 2) {
            throw new IllegalStateException(androidx.appcompat.view.menu.c.a(i, "Unknown button size: "));
        }
        Drawable drawableD = p1.a.d(resources.getDrawable(iA));
        p1.a.b.h(drawableD, resources.getColorStateList(2131100072));
        p1.a.b.i(drawableD, PorterDuff.Mode.SRC_ATOP);
        setBackgroundDrawable(drawableD);
        ColorStateList colorStateList = resources.getColorStateList(a(i2, 2131100062, 2131100067, 2131100067));
        g.i(colorStateList);
        setTextColor(colorStateList);
        if (i == 0) {
            setText(resources.getString(2131887323));
        } else if (i == 1) {
            setText(resources.getString(2131887324));
        } else {
            if (i != 2) {
                throw new IllegalStateException(androidx.appcompat.view.menu.c.a(i, "Unknown button size: "));
            }
            setText((CharSequence) null);
        }
        setTransformationMethod(null);
        if (ei1.d.a(getContext())) {
            setGravity(19);
        }
    }
}
