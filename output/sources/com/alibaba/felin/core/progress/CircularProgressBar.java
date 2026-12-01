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
import com.aliexpress.app.d;
import com.aliexpress.module.feedback.service.R;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CircularProgressBar extends ProgressBar {
    public CircularProgressBar(Context context) {
        super(context);
        init(context, null, 0, 0);
    }

    public void init(Context context, AttributeSet attributeSet, int i12, int i13) {
        if (isInEditMode()) {
            setIndeterminateDrawable(new CircularProgressDrawable.a(context, true).a());
            return;
        }
        Resources resources = context.getResources();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.V, i12, 0);
        int i14 = typedArrayObtainStyledAttributes.getInt(10, 0);
        int color = typedArrayObtainStyledAttributes.getColor(7, -1358954497);
        int color2 = typedArrayObtainStyledAttributes.getColor(2, resources.getColor(2131100078));
        float dimension = typedArrayObtainStyledAttributes.getDimension(8, resources.getDimension(2131165505));
        float f12 = typedArrayObtainStyledAttributes.getFloat(9, Float.parseFloat(resources.getString(R.string.cpb_default_sweep_speed)));
        float f13 = typedArrayObtainStyledAttributes.getFloat(6, Float.parseFloat(resources.getString(R.string.cpb_default_rotation_speed)));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        int integer = typedArrayObtainStyledAttributes.getInteger(5, resources.getInteger(2131427336));
        int integer2 = typedArrayObtainStyledAttributes.getInteger(4, resources.getInteger(2131427335));
        typedArrayObtainStyledAttributes.recycle();
        if (i14 == 1) {
            Drawable drawableD = p1.a.d(ContextCompat.c.b(context, 2131231702));
            p1.a.b.h(drawableD, ColorStateList.valueOf(color));
            setIndeterminateDrawable(drawableD);
            return;
        }
        int[] intArray = resourceId != 0 ? resources.getIntArray(resourceId) : null;
        CircularProgressDrawable.a aVar = new CircularProgressDrawable.a(context, false);
        if (f12 <= 0.0f) {
            throw new IllegalArgumentException("Speed must be >= 0");
        }
        aVar.f11973e = f12;
        if (f13 <= 0.0f) {
            throw new IllegalArgumentException("Speed must be >= 0");
        }
        aVar.f11974f = f13;
        if (dimension < 0.0f) {
            throw new IllegalArgumentException(String.format("%s %f must be positive", "StrokeWidth", Float.valueOf(dimension)));
        }
        aVar.f11971c = dimension;
        if (integer < 0 || integer > 360) {
            throw new IllegalArgumentException(String.format("Illegal angle %d: must be >=0 and <=360", Integer.valueOf(integer)));
        }
        aVar.f11975g = integer;
        if (integer2 < 0 || integer2 > 360) {
            throw new IllegalArgumentException(String.format("Illegal angle %d: must be >=0 and <=360", Integer.valueOf(integer2)));
        }
        aVar.f11976h = integer2;
        if (intArray == null || intArray.length <= 0) {
            aVar.f11972d = new int[]{color2};
        } else {
            if (intArray.length == 0) {
                throw new IllegalArgumentException("You must provide at least 1 color");
            }
            aVar.f11972d = intArray;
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

    public CircularProgressBar(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        init(context, attributeSet, i12, 0);
    }

    public void progressiveStop(CircularProgressDrawable.b bVar) {
        Drawable indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null && (indeterminateDrawable instanceof CircularProgressDrawable)) {
            ((CircularProgressDrawable) indeterminateDrawable).c();
            return;
        }
        throw new RuntimeException("The drawable is not a CircularProgressDrawable");
    }

    @TargetApi(21)
    public CircularProgressBar(Context context, AttributeSet attributeSet, int i12, int i13) {
        super(context, attributeSet, i12, i13);
        init(context, attributeSet, i12, i13);
    }
}
