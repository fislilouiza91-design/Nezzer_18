package com.alibaba.felin.core.quickscroll;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends Animation {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f12069i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final WeakHashMap<View, a> f12070j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<View> f12071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f12072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f12073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f12074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f12075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f12076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f12077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Matrix f12078h;

    static {
        f12069i = Integer.valueOf(Build.VERSION.SDK).intValue() < 11;
        f12070j = new WeakHashMap<>();
    }

    public a(View view) {
        new Camera();
        this.f12072b = 1.0f;
        this.f12073c = 1.0f;
        this.f12074d = 1.0f;
        this.f12076f = new RectF();
        this.f12077g = new RectF();
        this.f12078h = new Matrix();
        setDuration(0L);
        setFillAfter(true);
        view.setAnimation(this);
        this.f12071a = new WeakReference<>(view);
    }

    public final void a(RectF rectF, View view) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        Matrix matrix = this.f12078h;
        matrix.reset();
        b(matrix, view);
        matrix.mapRect(rectF);
        rectF.offset(view.getLeft(), view.getTop());
        float f12 = rectF.right;
        float f13 = rectF.left;
        if (f12 < f13) {
            rectF.right = f13;
            rectF.left = f12;
        }
        float f14 = rectF.bottom;
        float f15 = rectF.top;
        if (f14 < f15) {
            rectF.top = f14;
            rectF.bottom = f15;
        }
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f12, Transformation transformation) {
        View view = this.f12071a.get();
        if (view != null) {
            transformation.setAlpha(this.f12072b);
            b(transformation.getMatrix(), view);
        }
    }

    public final void b(Matrix matrix, View view) {
        float width = view.getWidth();
        float height = view.getHeight();
        float f12 = width / 2.0f;
        float f13 = height / 2.0f;
        float f14 = this.f12073c;
        float f15 = this.f12074d;
        if (f14 != 1.0f || f15 != 1.0f) {
            matrix.postScale(f14, f15);
            matrix.postTranslate(((f14 * width) - width) * (-(f12 / width)), ((f15 * height) - height) * (-(f13 / height)));
        }
        matrix.postTranslate(0.0f, this.f12075e);
    }
}
