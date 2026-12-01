package com.alibaba.felin.optional.pulltorefresh.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase;
import com.aliexpress.module.feedback.service.R;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"ViewConstructor"})
public abstract class LoadingLayout extends FrameLayout implements com.alibaba.felin.optional.pulltorefresh.a {
    static final Interpolator ANIMATION_INTERPOLATOR = new LinearInterpolator();
    static final String LOG_TAG = "PullToRefresh-LoadingLayout";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f13044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f13046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f13047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f13048e;
    protected final ImageView mHeaderImage;
    protected final ImageView mHeaderImageRight;
    protected final ProgressBar mHeaderProgress;
    protected final TextView mHeaderText;
    protected final PullToRefreshBase.Mode mMode;
    protected final PullToRefreshBase.Orientation mScrollDirection;
    protected final TextView mSubHeaderText;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f13050b;

        static {
            int[] iArr = new int[PullToRefreshBase.Mode.values().length];
            f13050b = iArr;
            try {
                iArr[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13050b[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[PullToRefreshBase.Orientation.values().length];
            f13049a = iArr2;
            try {
                iArr2[PullToRefreshBase.Orientation.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13049a[PullToRefreshBase.Orientation.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public LoadingLayout(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.Orientation orientation, TypedArray typedArray) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable;
        super(context);
        this.mMode = mode;
        this.mScrollDirection = orientation;
        if (a.f13049a[orientation.ordinal()] != 1) {
            LayoutInflater.from(context).inflate(2131560565, this);
        } else {
            LayoutInflater.from(context).inflate(2131560564, this);
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(2131363512);
        this.f13044a = frameLayout;
        this.mHeaderText = (TextView) frameLayout.findViewById(2131365596);
        this.mHeaderProgress = (ProgressBar) frameLayout.findViewById(2131365594);
        this.mSubHeaderText = (TextView) frameLayout.findViewById(2131365595);
        this.mHeaderImage = (ImageView) frameLayout.findViewById(2131365592);
        this.mHeaderImageRight = (ImageView) frameLayout.findViewById(2131365593);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int[] iArr = a.f13050b;
        if (iArr[mode.ordinal()] != 1) {
            layoutParams.gravity = orientation == PullToRefreshBase.Orientation.VERTICAL ? 80 : 5;
            this.f13046c = context.getString(R.string.pull_to_refresh_pull_label);
            this.f13047d = context.getString(R.string.pull_to_refresh_refreshing_label);
            this.f13048e = context.getString(R.string.pull_to_refresh_release_label);
        } else {
            layoutParams.gravity = orientation == PullToRefreshBase.Orientation.VERTICAL ? 48 : 3;
            this.f13046c = context.getString(R.string.pull_to_refresh_from_bottom_pull_label);
            this.f13047d = context.getString(R.string.pull_to_refresh_from_bottom_refreshing_label);
            this.f13048e = context.getString(R.string.pull_to_refresh_from_bottom_release_label);
        }
        if (typedArray.hasValue(7) && (drawable = typedArray.getDrawable(7)) != null) {
            setBackground(drawable);
        }
        if (typedArray.hasValue(9)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(9, typedValue);
            setTextAppearance(typedValue.data);
        }
        if (typedArray.hasValue(18)) {
            TypedValue typedValue2 = new TypedValue();
            typedArray.getValue(18, typedValue2);
            setSubTextAppearance(typedValue2.data);
        }
        if (typedArray.hasValue(10) && (colorStateList2 = typedArray.getColorStateList(10)) != null) {
            setTextColor(colorStateList2);
        }
        if (typedArray.hasValue(8) && (colorStateList = typedArray.getColorStateList(8)) != null) {
            setSubTextColor(colorStateList);
        }
        Drawable drawable2 = typedArray.hasValue(2) ? typedArray.getDrawable(2) : null;
        if (iArr[mode.ordinal()] != 1) {
            if (typedArray.hasValue(5)) {
                drawable2 = typedArray.getDrawable(5);
            } else if (typedArray.hasValue(6)) {
                drawable2 = typedArray.getDrawable(6);
            }
        } else if (typedArray.hasValue(4)) {
            drawable2 = typedArray.getDrawable(4);
        } else if (typedArray.hasValue(3)) {
            drawable2 = typedArray.getDrawable(3);
        }
        setLoadingDrawable(drawable2 == null ? context.getResources().getDrawable(getDefaultDrawableResId()) : drawable2);
        reset();
    }

    private void setSubHeaderText(CharSequence charSequence) {
        if (this.mSubHeaderText != null) {
            if (TextUtils.isEmpty(charSequence)) {
                this.mSubHeaderText.setVisibility(8);
                return;
            }
            this.mSubHeaderText.setText(charSequence);
            if (8 == this.mSubHeaderText.getVisibility()) {
                this.mSubHeaderText.setVisibility(0);
            }
        }
    }

    private void setSubTextAppearance(int i12) {
        TextView textView = this.mSubHeaderText;
        if (textView != null) {
            textView.setTextAppearance(getContext(), i12);
        }
    }

    private void setSubTextColor(ColorStateList colorStateList) {
        TextView textView = this.mSubHeaderText;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    private void setTextAppearance(int i12) {
        TextView textView = this.mHeaderText;
        if (textView != null) {
            textView.setTextAppearance(getContext(), i12);
        }
        TextView textView2 = this.mSubHeaderText;
        if (textView2 != null) {
            textView2.setTextAppearance(getContext(), i12);
        }
    }

    private void setTextColor(ColorStateList colorStateList) {
        TextView textView = this.mHeaderText;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
        TextView textView2 = this.mSubHeaderText;
        if (textView2 != null) {
            textView2.setTextColor(colorStateList);
        }
    }

    public final int getContentSize() {
        int i12 = a.f13049a[this.mScrollDirection.ordinal()];
        FrameLayout frameLayout = this.f13044a;
        return i12 != 1 ? frameLayout.getHeight() : frameLayout.getWidth();
    }

    public abstract int getDefaultDrawableResId();

    public final void hideAllViews() {
        if (this.mHeaderText.getVisibility() == 0) {
            this.mHeaderText.setVisibility(4);
        }
        if (this.mHeaderProgress.getVisibility() == 0) {
            this.mHeaderProgress.setVisibility(4);
        }
        if (this.mHeaderImage.getVisibility() == 0) {
            this.mHeaderImage.setVisibility(4);
        }
        ImageView imageView = this.mHeaderImageRight;
        if (imageView != null && imageView.getVisibility() == 0) {
            this.mHeaderImageRight.setVisibility(4);
        }
        if (this.mSubHeaderText.getVisibility() == 0) {
            this.mSubHeaderText.setVisibility(4);
        }
    }

    public abstract void onLoadingDrawableSet(Drawable drawable);

    public final void onPull(float f12) {
        if (this.f13045b) {
            return;
        }
        onPullImpl(f12);
    }

    public abstract void onPullImpl(float f12);

    public final void pullToRefresh() {
        TextView textView = this.mHeaderText;
        if (textView != null) {
            textView.setText(this.f13046c);
        }
        pullToRefreshImpl();
    }

    public abstract void pullToRefreshImpl();

    public final void refreshing() {
        TextView textView = this.mHeaderText;
        if (textView != null) {
            textView.setText(this.f13047d);
        }
        if (this.f13045b) {
            ((AnimationDrawable) this.mHeaderImage.getDrawable()).start();
        } else {
            refreshingImpl();
        }
        TextView textView2 = this.mSubHeaderText;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    public abstract void refreshingImpl();

    public final void releaseToRefresh() {
        TextView textView = this.mHeaderText;
        if (textView != null) {
            textView.setText(this.f13048e);
        }
        releaseToRefreshImpl();
    }

    public abstract void releaseToRefreshImpl();

    public final void reset() {
        TextView textView = this.mHeaderText;
        if (textView != null) {
            textView.setText(this.f13046c);
        }
        this.mHeaderImage.setVisibility(0);
        if (this.f13045b) {
            ((AnimationDrawable) this.mHeaderImage.getDrawable()).stop();
        } else {
            resetImpl();
        }
        TextView textView2 = this.mSubHeaderText;
        if (textView2 != null) {
            if (TextUtils.isEmpty(textView2.getText())) {
                this.mSubHeaderText.setVisibility(8);
            } else {
                this.mSubHeaderText.setVisibility(0);
            }
        }
    }

    public abstract void resetImpl();

    public final void setHeight(int i12) {
        getLayoutParams().height = i12;
        requestLayout();
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.a
    public void setLastUpdatedLabel(CharSequence charSequence) {
        setSubHeaderText(charSequence);
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.a
    public final void setLoadingDrawable(Drawable drawable) {
        this.mHeaderImage.setImageDrawable(drawable);
        this.f13045b = drawable instanceof AnimationDrawable;
        onLoadingDrawableSet(drawable);
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.a
    public final void setLoadingDrawableRight(Drawable drawable) {
        ImageView imageView = this.mHeaderImageRight;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.a
    public void setPullLabel(CharSequence charSequence) {
        this.f13046c = charSequence;
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.a
    public void setRefreshingLabel(CharSequence charSequence) {
        this.f13047d = charSequence;
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.a
    public void setReleaseLabel(CharSequence charSequence) {
        this.f13048e = charSequence;
    }

    public void setTextTypeface(Typeface typeface) {
        this.mHeaderText.setTypeface(typeface);
    }

    public final void setWidth(int i12) {
        getLayoutParams().width = i12;
        requestLayout();
    }

    public final void showInvisibleViews() {
        if (4 == this.mHeaderText.getVisibility()) {
            this.mHeaderText.setVisibility(0);
        }
        if (4 == this.mHeaderProgress.getVisibility()) {
            this.mHeaderProgress.setVisibility(0);
        }
        if (4 == this.mHeaderImage.getVisibility()) {
            this.mHeaderImage.setVisibility(0);
        }
        ImageView imageView = this.mHeaderImageRight;
        if (imageView != null && 4 == imageView.getVisibility()) {
            this.mHeaderImageRight.setVisibility(0);
        }
        if (4 == this.mSubHeaderText.getVisibility()) {
            this.mSubHeaderText.setVisibility(0);
        }
    }
}
