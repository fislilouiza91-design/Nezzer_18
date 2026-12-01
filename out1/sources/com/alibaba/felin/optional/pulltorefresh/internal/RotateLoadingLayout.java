package com.alibaba.felin.optional.pulltorefresh.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class RotateLoadingLayout extends LoadingLayout {
    static final int ROTATION_ANIMATION_DURATION = 1200;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RotateAnimation f10942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Matrix f10943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10944h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10945i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f10946j;

    public RotateLoadingLayout(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.Orientation orientation, TypedArray typedArray) {
        super(context, mode, orientation, typedArray);
        this.f10946j = typedArray.getBoolean(15, true);
        this.mHeaderImage.setScaleType(ImageView.ScaleType.MATRIX);
        Matrix matrix = new Matrix();
        this.f10943g = matrix;
        this.mHeaderImage.setImageMatrix(matrix);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 720.0f, 1, 0.5f, 1, 0.5f);
        this.f10942f = rotateAnimation;
        rotateAnimation.setInterpolator(LoadingLayout.ANIMATION_INTERPOLATOR);
        rotateAnimation.setDuration(1200L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setRepeatMode(1);
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.internal.LoadingLayout
    public int getDefaultDrawableResId() {
        return 2131233794;
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.internal.LoadingLayout
    public void onLoadingDrawableSet(Drawable drawable) {
        if (drawable != null) {
            this.f10944h = Math.round(drawable.getIntrinsicWidth() / 2.0f);
            this.f10945i = Math.round(drawable.getIntrinsicHeight() / 2.0f);
        }
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.internal.LoadingLayout
    public void onPullImpl(float f10) {
        float fMax = this.f10946j ? f10 * 90.0f : Math.max(0.0f, Math.min(180.0f, (f10 * 360.0f) - 180.0f));
        Matrix matrix = this.f10943g;
        matrix.setRotate(fMax, this.f10944h, this.f10945i);
        this.mHeaderImage.setImageMatrix(matrix);
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.internal.LoadingLayout
    public void pullToRefreshImpl() {
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.internal.LoadingLayout
    public void refreshingImpl() {
        this.mHeaderImage.startAnimation(this.f10942f);
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.internal.LoadingLayout
    public void releaseToRefreshImpl() {
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.internal.LoadingLayout
    public void resetImpl() {
        this.mHeaderImage.clearAnimation();
        Matrix matrix = this.f10943g;
        if (matrix != null) {
            matrix.reset();
            this.mHeaderImage.setImageMatrix(matrix);
        }
    }
}
