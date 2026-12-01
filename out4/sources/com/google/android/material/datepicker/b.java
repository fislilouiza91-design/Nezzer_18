package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    @NonNull
    public final a a;

    @NonNull
    public final a b;

    @NonNull
    public final a c;

    @NonNull
    public final a d;

    @NonNull
    public final a e;

    @NonNull
    public final a f;

    @NonNull
    public final a g;

    @NonNull
    public final Paint h;

    public b(@NonNull Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(lj1.b.b(context, 2130969813, MaterialCalendar.class.getCanonicalName()), com.aliexpress.app.d.i2);
        this.a = a.a(typedArrayObtainStyledAttributes.getResourceId(3, 0), context);
        this.g = a.a(typedArrayObtainStyledAttributes.getResourceId(1, 0), context);
        this.b = a.a(typedArrayObtainStyledAttributes.getResourceId(2, 0), context);
        this.c = a.a(typedArrayObtainStyledAttributes.getResourceId(4, 0), context);
        ColorStateList colorStateListA = lj1.c.a(context, typedArrayObtainStyledAttributes, 6);
        this.d = a.a(typedArrayObtainStyledAttributes.getResourceId(8, 0), context);
        this.e = a.a(typedArrayObtainStyledAttributes.getResourceId(7, 0), context);
        this.f = a.a(typedArrayObtainStyledAttributes.getResourceId(9, 0), context);
        Paint paint = new Paint();
        this.h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
