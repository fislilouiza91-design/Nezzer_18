package com.alibaba.felin.core.progress;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import com.alibaba.fastjson.parser.JSONToken;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CircularProgressBar extends ProgressBar {
    public CircularProgressBar(Context context) {
        super(context);
        init(context, null, 0, 0);
    }

    public void init(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (isInEditMode()) {
            setIndeterminateDrawable(new CircularProgressDrawable.a(context, true).a());
            return;
        }
        Resources resources = context.getResources();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.V, i10, 0);
        int i12 = typedArrayObtainStyledAttributes.getInt(10, 0);
        int color = typedArrayObtainStyledAttributes.getColor(7, -1358954497);
        int color2 = typedArrayObtainStyledAttributes.getColor(2, resources.getColor(2131100078));
        float dimension = typedArrayObtainStyledAttributes.getDimension(8, resources.getDimension(2131165505));
        float f10 = typedArrayObtainStyledAttributes.getFloat(9, Float.parseFloat(resources.getString(2131887388)));
        float f11 = typedArrayObtainStyledAttributes.getFloat(6, Float.parseFloat(resources.getString(2131887387)));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        int integer = typedArrayObtainStyledAttributes.getInteger(5, resources.getInteger(2131427336));
        int integer2 = typedArrayObtainStyledAttributes.getInteger(4, resources.getInteger(2131427335));
        typedArrayObtainStyledAttributes.recycle();
        if (i12 == 1) {
            Drawable drawableD = p1.a.d(ContextCompat.c.b(context, 2131231702));
            p1.a.b.h(drawableD, ColorStateList.valueOf(color));
            setIndeterminateDrawable(drawableD);
            return;
        }
        int[] intArray = resourceId != 0 ? resources.getIntArray(resourceId) : null;
        CircularProgressDrawable.a aVar = new CircularProgressDrawable.a(context, false);
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Speed must be >= 0");
        }
        aVar.f9864e = f10;
        if (f11 <= 0.0f) {
            throw new IllegalArgumentException("Speed must be >= 0");
        }
        aVar.f9865f = f11;
        if (dimension < 0.0f) {
            throw new IllegalArgumentException(String.format("%s %f must be positive", "StrokeWidth", Float.valueOf(dimension)));
        }
        aVar.f9862c = dimension;
        if (integer < 0 || integer > 360) {
            throw new IllegalArgumentException(String.format("Illegal angle %d: must be >=0 and <=360", Integer.valueOf(integer)));
        }
        aVar.f9866g = integer;
        if (integer2 < 0 || integer2 > 360) {
            throw new IllegalArgumentException(String.format("Illegal angle %d: must be >=0 and <=360", Integer.valueOf(integer2)));
        }
        aVar.f9867h = integer2;
        if (intArray == null || intArray.length <= 0) {
            aVar.f9863d = new int[]{color2};
        } else {
            if (intArray.length == 0) {
                throw new IllegalArgumentException("You must provide at least 1 color");
            }
            aVar.f9863d = intArray;
        }
        setIndeterminateDrawable(aVar.a());
    }

    public void progressiveStop() {
        Drawable indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable == null || !(indeterminateDrawable instanceof CircularProgressDrawable)) {
            throw new RuntimeException("The drawable is not a CircularProgressDrawable");
        }
        ((CircularProgressDrawable) indeterminateDrawable).c();
    }

    public CircularProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet, 2130969037, 0);
    }

    public CircularProgressBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init(context, attributeSet, i10, 0);
    }

    public void progressiveStop(CircularProgressDrawable.b bVar) {
        Drawable indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null && (indeterminateDrawable instanceof CircularProgressDrawable)) {
            ((CircularProgressDrawable) indeterminateDrawable).c();
            return;
        }
        throw new RuntimeException("The drawable is not a CircularProgressDrawable");
    }

    @TargetApi(JSONToken.SET)
    public CircularProgressBar(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        init(context, attributeSet, i10, i11);
    }
}
