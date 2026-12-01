package com.alibaba.felin.core.chips;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import com.alibaba.felin.core.utils.a;
import p1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class FelinToggleChip extends CheckedTextView {
    public FelinToggleChip(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
    }

    public void setDrawable(Context context, Drawable drawable) {
        Bitmap bitmapA;
        Resources resources = context.getResources();
        if (drawable instanceof BitmapDrawable) {
            bitmapA = a.a(context, ((BitmapDrawable) drawable).getBitmap(), getResources().getDimensionPixelOffset(2131165664), getResources().getDimensionPixelOffset(2131165664), false);
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            bitmapA = a.a(context, bitmapCreateBitmap, getResources().getDimensionPixelOffset(2131165664), getResources().getDimensionPixelOffset(2131165664), false);
        }
        c cVar = new c(resources, bitmapA);
        cVar.setCircular(true);
        cVar.setCornerRadius(Math.max(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight()) / 2.0f);
        if (getCompoundDrawables()[2] != null) {
            setCompoundDrawablesWithIntrinsicBounds(cVar, (Drawable) null, (Drawable) null, (Drawable) null);
            setPadding(0, 0, getResources().getDimensionPixelOffset(2131165660), 0);
        } else {
            setCompoundDrawablesWithIntrinsicBounds(cVar, (Drawable) null, getCompoundDrawables()[2], (Drawable) null);
            setPadding(0, 0, getResources().getDimensionPixelOffset(2131165665), 0);
        }
    }

    public void setDrawableNoResize(Context context, Drawable drawable) {
        if (getCompoundDrawables()[2] != null) {
            setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            setPadding(0, 0, getResources().getDimensionPixelOffset(2131165660), 0);
        } else {
            setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, getCompoundDrawables()[2], (Drawable) null);
            setPadding(0, 0, getResources().getDimensionPixelOffset(2131165665), 0);
        }
    }

    public void setLabel(String str) {
        setText(str);
    }

    public void showClose(Drawable drawable) {
        if (getCompoundDrawables()[0] != null) {
            setCompoundDrawablesWithIntrinsicBounds(getCompoundDrawables()[0], (Drawable) null, drawable, (Drawable) null);
            setPadding(0, 0, getResources().getDimensionPixelOffset(2131165660), 0);
        } else {
            setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
            setPadding(getResources().getDimensionPixelOffset(2131165665), 0, getResources().getDimensionPixelOffset(2131165660), 0);
        }
    }

    public FelinToggleChip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public FelinToggleChip(Context context) {
        super(context);
    }
}
