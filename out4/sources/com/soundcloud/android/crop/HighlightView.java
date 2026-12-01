package com.soundcloud.android.crop;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.TypedValue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class HighlightView {
    public RectF a;
    public Rect b;
    public Matrix c;
    public RectF d;
    public final CropImageView h;
    public final boolean i;
    public final boolean j;
    public final int k;
    public final HandleMode m;
    public boolean n;
    public float o;
    public float p;
    public float q;
    public boolean r;
    public final Paint e = new Paint();
    public final Paint f = new Paint();
    public final Paint g = new Paint();
    public ModifyMode l = ModifyMode.None;

    public enum HandleMode {
        Changing,
        Always,
        Never
    }

    public enum ModifyMode {
        None,
        Move,
        Grow
    }

    public HighlightView(CropImageView cropImageView) {
        this.m = HandleMode.Changing;
        this.h = cropImageView;
        Context context = cropImageView.getContext();
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(2130969047, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(typedValue.resourceId, com.aliexpress.app.d.p0);
        try {
            this.i = typedArrayObtainStyledAttributes.getBoolean(3, false);
            this.j = typedArrayObtainStyledAttributes.getBoolean(1, false);
            this.k = typedArrayObtainStyledAttributes.getColor(0, -13388315);
            this.m = HandleMode.values()[typedArrayObtainStyledAttributes.getInt(2, 0)];
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final Rect a() {
        RectF rectF = this.a;
        RectF rectF2 = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom);
        this.c.mapRect(rectF2);
        return new Rect(Math.round(rectF2.left), Math.round(rectF2.top), Math.round(rectF2.right), Math.round(rectF2.bottom));
    }
}
