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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RectF f48663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f48664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Matrix f48665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RectF f48666d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CropImageView f48670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f48671i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f48672j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f48673k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HandleMode f48675m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f48676n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f48677o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f48678p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f48679q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f48680r;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f48667e = new Paint();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f48668f = new Paint();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f48669g = new Paint();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ModifyMode f48674l = ModifyMode.None;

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
        this.f48675m = HandleMode.Changing;
        this.f48670h = cropImageView;
        Context context = cropImageView.getContext();
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(2130969047, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(typedValue.resourceId, com.aliexpress.app.d.f25068p0);
        try {
            this.f48671i = typedArrayObtainStyledAttributes.getBoolean(3, false);
            this.f48672j = typedArrayObtainStyledAttributes.getBoolean(1, false);
            this.f48673k = typedArrayObtainStyledAttributes.getColor(0, -13388315);
            this.f48675m = HandleMode.values()[typedArrayObtainStyledAttributes.getInt(2, 0)];
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final Rect a() {
        RectF rectF = this.f48663a;
        RectF rectF2 = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom);
        this.f48665c.mapRect(rectF2);
        return new Rect(Math.round(rectF2.left), Math.round(rectF2.top), Math.round(rectF2.right), Math.round(rectF2.bottom));
    }
}
