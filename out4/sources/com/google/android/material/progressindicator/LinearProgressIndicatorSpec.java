package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class LinearProgressIndicatorSpec extends b {
    public int g;
    public int h;
    public boolean i;

    public LinearProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 2130969731);
    }

    @Override // com.google.android.material.progressindicator.b
    public final void a() {
        if (this.g == 0) {
            if (this.b > 0) {
                throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
            }
            if (this.c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LinearProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        int i2 = LinearProgressIndicator.DEF_STYLE_RES;
        super(context, attributeSet, i, i2);
        int[] iArr = com.aliexpress.app.d.U1;
        com.google.android.material.internal.n.a(context, attributeSet, 2130969731, i2);
        com.google.android.material.internal.n.b(context, attributeSet, iArr, 2130969731, i2, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 2130969731, i2);
        this.g = typedArrayObtainStyledAttributes.getInt(0, 1);
        this.h = typedArrayObtainStyledAttributes.getInt(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        a();
        this.i = this.h == 1;
    }
}
