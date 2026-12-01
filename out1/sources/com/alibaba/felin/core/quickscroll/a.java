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
    public static final boolean f9960i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final WeakHashMap<View, a> f9961j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<View> f9962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f9967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f9968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Matrix f9969h;

    static {
        f9960i = Integer.valueOf(Build.VERSION.SDK).intValue() < 11;
        f9961j = new WeakHashMap<>();
    }

    public a(View view) {
        new Camera();
        this.f9963b = 1.0f;
        this.f9964c = 1.0f;
        this.f9965d = 1.0f;
        this.f9967f = new RectF();
        this.f9968g = new RectF();
        this.f9969h = new Matrix();
        setDuration(0L);
        setFillAfter(true);
        view.setAnimation(this);
        this.f9962a = new WeakReference<>(view);
    }

    public final void a(RectF rectF, View view) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        Matrix matrix = this.f9969h;
        matrix.reset();
        b(matrix, view);
        matrix.mapRect(rectF);
        rectF.offset(view.getLeft(), view.getTop());
        float f10 = rectF.right;
        float f11 = rectF.left;
        if (f10 < f11) {
            rectF.right = f11;
            rectF.left = f10;
        }
        float f12 = rectF.bottom;
        float f13 = rectF.top;
        if (f12 < f13) {
            rectF.top = f12;
            rectF.bottom = f13;
        }
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f10, Transformation transformation) {
        View view = this.f9962a.get();
        if (view != null) {
            transformation.setAlpha(this.f9963b);
            b(transformation.getMatrix(), view);
        }
    }

    public final void b(Matrix matrix, View view) {
        float width = view.getWidth();
        float height = view.getHeight();
        float f10 = width / 2.0f;
        float f11 = height / 2.0f;
        float f12 = this.f9964c;
        float f13 = this.f9965d;
        if (f12 != 1.0f || f13 != 1.0f) {
            matrix.postScale(f12, f13);
            matrix.postTranslate(((f12 * width) - width) * (-(f10 / width)), ((f13 * height) - height) * (-(f11 / height)));
        }
        matrix.postTranslate(0.0f, this.f9966e);
    }
}
