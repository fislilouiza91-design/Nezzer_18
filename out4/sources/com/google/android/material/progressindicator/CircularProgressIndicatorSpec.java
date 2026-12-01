package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class CircularProgressIndicatorSpec extends b {

    @Px
    public int g;

    @Px
    public int h;
    public int i;

    public CircularProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 2130968911);
    }

    @Override // com.google.android.material.progressindicator.b
    public final void a() {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CircularProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        int i2 = CircularProgressIndicator.DEF_STYLE_RES;
        super(context, attributeSet, i, i2);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131166193);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(2131166188);
        int[] iArr = com.aliexpress.app.d.W;
        com.google.android.material.internal.n.a(context, attributeSet, i, i2);
        com.google.android.material.internal.n.b(context, attributeSet, iArr, i, i2, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        this.g = Math.max(lj1.c.c(context, typedArrayObtainStyledAttributes, 2, dimensionPixelSize), this.a * 2);
        this.h = lj1.c.c(context, typedArrayObtainStyledAttributes, 1, dimensionPixelSize2);
        this.i = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
