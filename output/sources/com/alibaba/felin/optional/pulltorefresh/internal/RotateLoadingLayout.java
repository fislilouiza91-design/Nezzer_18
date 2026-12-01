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
    public final RotateAnimation f13051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Matrix f13052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f13053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f13054i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f13055j;

    public RotateLoadingLayout(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.Orientation orientation, TypedArray typedArray) {
        super(context, mode, orientation, typedArray);
        this.f13055j = typedArray.getBoolean(15, true);
        this.mHeaderImage.setScaleType(ImageView.ScaleType.MATRIX);
        Matrix matrix = new Matrix();
        this.f13052g = matrix;
        this.mHeaderImage.setImageMatrix(matrix);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 720.0f, 1, 0.5f, 1, 0.5f);
        this.f13051f = rotateAnimation;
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
            this.f13053h = Math.round(drawable.getIntrinsicWidth() / 2.0f);
            this.f13054i = Math.round(drawable.getIntrinsicHeight() / 2.0f);
        }
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.internal.LoadingLayout
    public void onPullImpl(float f12) {
        float fMax = this.f13055j ? f12 * 90.0f : Math.max(0.0f, Math.min(180.0f, (f12 * 360.0f) - 180.0f));
        Matrix matrix = this.f13052g;
        matrix.setRotate(fMax, this.f13053h, this.f13054i);
        this.mHeaderImage.setImageMatrix(matrix);
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.internal.LoadingLayout
    public void pullToRefreshImpl() {
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.internal.LoadingLayout
    public void refreshingImpl() {
        this.mHeaderImage.startAnimation(this.f13051f);
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.internal.LoadingLayout
    public void releaseToRefreshImpl() {
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.internal.LoadingLayout
    public void resetImpl() {
        this.mHeaderImage.clearAnimation();
        Matrix matrix = this.f13052g;
        if (matrix != null) {
            matrix.reset();
            this.mHeaderImage.setImageMatrix(matrix);
        }
    }
}
