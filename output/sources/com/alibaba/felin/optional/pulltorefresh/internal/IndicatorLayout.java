package com.alibaba.felin.optional.pulltorefresh.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"ViewConstructor"})
public class IndicatorLayout extends FrameLayout implements Animation.AnimationListener {
    static final int DEFAULT_ROTATION_ANIMATION_DURATION = 150;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Animation f13038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Animation f13039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f13040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RotateAnimation f13041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RotateAnimation f13042e;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13043a;

        static {
            int[] iArr = new int[PullToRefreshBase.Mode.values().length];
            f13043a = iArr;
            try {
                iArr[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13043a[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public IndicatorLayout(Context context, PullToRefreshBase.Mode mode) {
        int i12;
        int i13;
        super(context);
        ImageView imageView = new ImageView(context);
        this.f13040c = imageView;
        Drawable drawable = getResources().getDrawable(2131233795);
        imageView.setImageDrawable(drawable);
        int dimensionPixelSize = getResources().getDimensionPixelSize(2131165950);
        imageView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        addView(imageView);
        if (a.f13043a[mode.ordinal()] != 1) {
            setBackgroundResource(2131233797);
            i12 = 2130772141;
            i13 = 2130772143;
        } else {
            setBackgroundResource(2131233796);
            imageView.setScaleType(ImageView.ScaleType.MATRIX);
            Matrix matrix = new Matrix();
            matrix.setRotate(180.0f, drawable.getIntrinsicWidth() / 2.0f, drawable.getIntrinsicHeight() / 2.0f);
            imageView.setImageMatrix(matrix);
            i12 = 2130772140;
            i13 = 2130772142;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i12);
        this.f13038a = animationLoadAnimation;
        animationLoadAnimation.setAnimationListener(this);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, i13);
        this.f13039b = animationLoadAnimation2;
        animationLoadAnimation2.setAnimationListener(this);
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -180.0f, 1, 0.5f, 1, 0.5f);
        this.f13041d = rotateAnimation;
        rotateAnimation.setInterpolator(linearInterpolator);
        rotateAnimation.setDuration(150L);
        rotateAnimation.setFillAfter(true);
        RotateAnimation rotateAnimation2 = new RotateAnimation(-180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.f13042e = rotateAnimation2;
        rotateAnimation2.setInterpolator(linearInterpolator);
        rotateAnimation2.setDuration(150L);
        rotateAnimation2.setFillAfter(true);
    }

    public void hide() {
        startAnimation(this.f13039b);
    }

    public final boolean isVisible() {
        Animation animation = getAnimation();
        if (animation != null) {
            return this.f13038a == animation;
        }
        return getVisibility() == 0;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        if (animation == this.f13039b) {
            this.f13040c.clearAnimation();
            setVisibility(8);
        } else if (animation == this.f13038a) {
            setVisibility(0);
        }
        clearAnimation();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        setVisibility(0);
    }

    public void pullToRefresh() {
        this.f13040c.startAnimation(this.f13042e);
    }

    public void releaseToRefresh() {
        this.f13040c.startAnimation(this.f13041d);
    }

    public void show() {
        this.f13040c.clearAnimation();
        startAnimation(this.f13038a);
    }
}
