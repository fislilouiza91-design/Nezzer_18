package com.alibaba.felin.core.listitem;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static float a(float f12) {
        return f12 * Resources.getSystem().getDisplayMetrics().density;
    }

    @ColorInt
    public static int b(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().data, new int[]{R.attr.textColorSecondary});
        try {
            return typedArrayObtainStyledAttributes.getColor(0, ContextCompat.b(context, 2131100709));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static void c(ImageView imageView, int i12) {
        Drawable drawableD = p1.a.d(imageView.getDrawable());
        p1.a.b.g(drawableD, i12);
        imageView.setImageDrawable(drawableD);
        imageView.invalidate();
    }
}
