package com.alibaba.felin.core.step.vertical;

import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.aliexpress.app.d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinVerticalStepperItemView extends FrameLayout {
    public static final int STATE_DONE = 2;
    public static final int STATE_NORMAL = 0;
    public static final int STATE_SELECTED = 1;
    public int A;
    public int B;
    public Drawable C;
    public boolean D;

    @Nullable
    public FelinVerticalStepperItemView E;

    @Nullable
    public FelinVerticalStepperItemView F;
    public final int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f10084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f10085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f10086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f10087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f10088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FrameLayout f10089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final FrameLayout f10090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearLayout f10091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImageView f10092i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageView f10093j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View f10094k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ObjectAnimator f10095l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ObjectAnimator f10096m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ObjectAnimator f10097n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ViewPropertyAnimator f10098o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ViewPropertyAnimator f10099p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f10100q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f10101r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f10102s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f10103t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f10104u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f10105v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f10106w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f10107x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f10108y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f10109z;

    public static class ItemViewState extends View.BaseSavedState {
        private static final String STATE = "FelinVerticalStepperItemView.STATE";
        int activatedColor;
        int animationDuration;
        Drawable doneIcon;
        int errorColor;
        String errorText;
        int index;
        boolean isLastStep;
        int lineColor;
        int normalColor;
        int state;
        String summary;
        String summaryFinished;
        String title;

        public ItemViewState(Parcelable parcelable) {
            super(parcelable);
            this.index = 1;
            this.isLastStep = false;
            this.state = 0;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    public FelinVerticalStepperItemView(Context context) {
        this(context, null);
    }

    public final void a() {
        int i10;
        ViewGroup.LayoutParams layoutParams = this.f10094k.getLayoutParams();
        if (this.f10104u) {
            i10 = 0;
        } else {
            i10 = this.f10105v != 1 ? 28 : 36;
        }
        layoutParams.height = i10 * this.G;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (view.getId() == 2131368280) {
            super.addView(view, i10, layoutParams);
        } else {
            this.f10089f.addView(view, i10, layoutParams);
        }
    }

    public final void b() {
        TextView textView = this.f10088e;
        String str = this.f10106w;
        if (str == null && ((str = this.f10102s) == null || this.f10105v != 2)) {
            str = this.f10101r;
        }
        textView.setText(str);
        TextView textView2 = this.f10088e;
        textView2.setVisibility((this.f10105v == 1 || TextUtils.isEmpty(textView2.getText())) ? 8 : 0);
    }

    public void bindSteppers(@Nullable FelinVerticalStepperItemView felinVerticalStepperItemView, @Nullable FelinVerticalStepperItemView felinVerticalStepperItemView2) {
        if (felinVerticalStepperItemView != null) {
            this.E = felinVerticalStepperItemView;
            if (felinVerticalStepperItemView.F != this) {
                felinVerticalStepperItemView.bindSteppers(null, this);
            }
        }
        if (felinVerticalStepperItemView2 != null) {
            this.F = felinVerticalStepperItemView2;
            if (felinVerticalStepperItemView2.E != this) {
                felinVerticalStepperItemView2.bindSteppers(this, null);
            }
        }
    }

    public boolean canNextStep() {
        return this.F != null;
    }

    public boolean canPrevStep() {
        return this.E != null;
    }

    @ColorInt
    public int getActivatedColor() {
        return this.f10109z;
    }

    public int getAnimationDuration() {
        return this.f10107x;
    }

    public FrameLayout getCustomView() {
        return this.f10089f;
    }

    public Drawable getDoneIcon() {
        return this.C;
    }

    @ColorInt
    public int getErrorColor() {
        return this.B;
    }

    @Nullable
    public String getErrorText() {
        return this.f10106w;
    }

    public int getIndex() {
        return this.f10103t;
    }

    @ColorInt
    public int getLineColor() {
        return this.A;
    }

    @ColorInt
    public int getNormalColor() {
        return this.f10108y;
    }

    public int getState() {
        return this.f10105v;
    }

    public String getSummary() {
        return this.f10101r;
    }

    public String getSummaryFinished() {
        return this.f10102s;
    }

    public String getTitle() {
        return this.f10100q;
    }

    public boolean isAnimationEnabled() {
        return this.D;
    }

    public boolean isLastStep() {
        return this.f10104u;
    }

    public boolean nextStep() {
        if (!canNextStep()) {
            return false;
        }
        setState(2);
        this.F.setState(1);
        return true;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(View.BaseSavedState.EMPTY_STATE);
            return;
        }
        ItemViewState itemViewState = (ItemViewState) ((Bundle) parcelable).getParcelable(ItemViewState.STATE);
        super.onRestoreInstanceState(itemViewState.getSuperState());
        setTitle(itemViewState.title);
        setSummary(itemViewState.summary);
        setSummaryFinished(itemViewState.summaryFinished);
        setIndex(itemViewState.index);
        setIsLastStep(itemViewState.isLastStep);
        setState(itemViewState.state);
        setAnimationDuration(itemViewState.animationDuration);
        setNormalColor(itemViewState.normalColor);
        setActivatedColor(itemViewState.activatedColor);
        setDoneIcon(itemViewState.doneIcon);
        setErrorText(itemViewState.errorText);
        setLineColor(itemViewState.lineColor);
        setErrorColor(itemViewState.errorColor);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        ItemViewState itemViewState = new ItemViewState(super.onSaveInstanceState());
        itemViewState.title = this.f10100q;
        itemViewState.summary = this.f10101r;
        itemViewState.summaryFinished = this.f10102s;
        itemViewState.index = this.f10103t;
        itemViewState.isLastStep = this.f10104u;
        itemViewState.state = this.f10105v;
        itemViewState.animationDuration = this.f10107x;
        itemViewState.normalColor = this.f10108y;
        itemViewState.activatedColor = this.f10109z;
        itemViewState.doneIcon = this.C;
        itemViewState.errorText = this.f10106w;
        itemViewState.lineColor = this.A;
        itemViewState.errorColor = this.B;
        bundle.putParcelable(ItemViewState.STATE, itemViewState);
        return bundle;
    }

    public boolean prevStep() {
        if (!canPrevStep()) {
            return false;
        }
        setState(0);
        this.E.setState(1);
        return true;
    }

    public void removeCustomView() {
        this.f10089f.removeAllViews();
    }

    public void setActivatedColor(@ColorInt int i10) {
        this.f10109z = i10;
        if (this.f10105v != 0) {
            this.f10084a.setBackgroundColor(i10);
        }
    }

    public void setActivatedColorResource(@ColorRes int i10) {
        setActivatedColor(getResources().getColor(i10));
    }

    public void setAnimationDuration(int i10) {
        this.f10107x = i10;
    }

    public void setAnimationEnabled(boolean z10) {
        this.D = z10;
        if (z10) {
            this.f10091h.setLayoutTransition(new LayoutTransition());
        } else {
            this.f10091h.setLayoutTransition(null);
        }
    }

    public void setDoneIcon(Drawable drawable) {
        this.C = drawable;
        this.f10092i.setImageDrawable(drawable);
    }

    public void setDoneIconResource(@DrawableRes int i10) {
        setDoneIcon(getResources().getDrawable(i10));
    }

    public void setErrorColor(@ColorInt int i10) {
        this.f10093j.getDrawable().setTint(i10);
        if (this.f10106w != null && i10 != this.B) {
            ObjectAnimator objectAnimator = this.f10095l;
            if (objectAnimator != null && objectAnimator.isRunning()) {
                this.f10095l.cancel();
            }
            ObjectAnimator objectAnimator2 = this.f10096m;
            if (objectAnimator2 != null && objectAnimator2.isRunning()) {
                this.f10096m.cancel();
            }
            this.f10087d.setTextColor(i10);
            this.f10088e.setTextColor(i10);
        }
        this.B = i10;
    }

    public void setErrorColorResource(@ColorRes int i10) {
        setErrorColor(getResources().getColor(i10));
    }

    public void setErrorText(@Nullable String str) {
        this.f10106w = str;
        TextView textView = this.f10088e;
        if (str == null) {
            str = this.f10101r;
        }
        textView.setText(str);
        setState(this.f10105v);
    }

    public void setIndex(int i10) {
        this.f10103t = i10;
        this.f10086c.setText(String.valueOf(i10));
    }

    public void setIsLastStep(boolean z10) {
        this.f10104u = z10;
        this.f10085b.setVisibility(z10 ? 4 : 0);
        a();
    }

    public void setLineColor(@ColorInt int i10) {
        this.A = i10;
        this.f10085b.setBackgroundColor(i10);
    }

    public void setLineColorResource(@ColorRes int i10) {
        setLineColor(getResources().getColor(i10));
    }

    public void setNormalColor(@ColorInt int i10) {
        this.f10108y = i10;
        if (this.f10105v == 0) {
            this.f10084a.setBackgroundColor(i10);
        }
    }

    public void setNormalColorResource(@ColorRes int i10) {
        setNormalColor(getResources().getColor(i10));
    }

    public synchronized void setState(int i10) {
        int i11;
        try {
            ObjectAnimator objectAnimator = this.f10097n;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            if (i10 != 0 && this.f10105v == 0) {
                ObjectAnimator objectAnimatorOfArgb = ObjectAnimator.ofArgb(this.f10084a, "backgroundColor", this.f10108y, this.f10109z);
                this.f10097n = objectAnimatorOfArgb;
                objectAnimatorOfArgb.setDuration(this.f10107x);
                this.f10097n.start();
            } else if (i10 != 0 || this.f10105v == 0) {
                this.f10084a.setBackgroundColor(i10 == 0 ? this.f10108y : this.f10109z);
            } else {
                ObjectAnimator objectAnimatorOfArgb2 = ObjectAnimator.ofArgb(this.f10084a, "backgroundColor", this.f10109z, this.f10108y);
                this.f10097n = objectAnimatorOfArgb2;
                objectAnimatorOfArgb2.setDuration(this.f10107x);
                this.f10097n.start();
            }
            if (i10 == 2 && this.f10105v != 2) {
                this.f10092i.animate().alpha(1.0f).setDuration(this.f10107x).start();
                this.f10086c.animate().alpha(0.0f).setDuration(this.f10107x).start();
            } else if (i10 == 2 || this.f10105v != 2) {
                this.f10092i.setAlpha(i10 == 2 ? 1.0f : 0.0f);
                this.f10086c.setAlpha(i10 == 2 ? 0.0f : 1.0f);
            } else {
                this.f10092i.animate().alpha(0.0f).setDuration(this.f10107x).start();
                this.f10086c.animate().alpha(1.0f).setDuration(this.f10107x).start();
            }
            int currentTextColor = this.f10087d.getCurrentTextColor();
            ObjectAnimator objectAnimator2 = this.f10095l;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            TextView textView = this.f10087d;
            Context context = getContext();
            if (i10 == 2) {
                i11 = 2131952132;
            } else {
                i11 = i10 == 0 ? 2131952133 : 2131952134;
            }
            textView.setTextAppearance(context, i11);
            if (this.f10106w != null) {
                ObjectAnimator objectAnimatorOfArgb3 = ObjectAnimator.ofArgb(this.f10087d, "textColor", currentTextColor, this.B);
                this.f10095l = objectAnimatorOfArgb3;
                objectAnimatorOfArgb3.setDuration(this.f10107x);
                this.f10095l.start();
                ObjectAnimator objectAnimator3 = this.f10096m;
                if (objectAnimator3 != null) {
                    objectAnimator3.cancel();
                }
                TextView textView2 = this.f10088e;
                ObjectAnimator objectAnimatorOfArgb4 = ObjectAnimator.ofArgb(textView2, "textColor", textView2.getCurrentTextColor(), this.B);
                this.f10096m = objectAnimatorOfArgb4;
                objectAnimatorOfArgb4.setDuration(this.f10107x);
                this.f10096m.start();
                if (this.f10093j.getAlpha() < 1.0f) {
                    ViewPropertyAnimator viewPropertyAnimator = this.f10098o;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    ViewPropertyAnimator duration = this.f10090g.animate().alpha(0.0f).setDuration(this.f10107x);
                    this.f10098o = duration;
                    duration.start();
                    this.f10093j.setScaleX(0.6f);
                    this.f10093j.setScaleY(0.6f);
                    ViewPropertyAnimator viewPropertyAnimator2 = this.f10099p;
                    if (viewPropertyAnimator2 != null) {
                        viewPropertyAnimator2.cancel();
                    }
                    ViewPropertyAnimator interpolator = this.f10093j.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(this.f10107x).setInterpolator(new OvershootInterpolator());
                    this.f10099p = interpolator;
                    interpolator.start();
                }
            } else {
                ObjectAnimator objectAnimator4 = this.f10096m;
                if (objectAnimator4 != null) {
                    objectAnimator4.cancel();
                }
                TextView textView3 = this.f10088e;
                ObjectAnimator objectAnimatorOfArgb5 = ObjectAnimator.ofArgb(textView3, "textColor", textView3.getCurrentTextColor(), this.A);
                this.f10096m = objectAnimatorOfArgb5;
                objectAnimatorOfArgb5.setDuration(this.f10107x);
                this.f10096m.start();
                if (this.f10090g.getAlpha() < 1.0f) {
                    this.f10090g.setScaleX(0.6f);
                    this.f10090g.setScaleY(0.6f);
                    ViewPropertyAnimator viewPropertyAnimator3 = this.f10098o;
                    if (viewPropertyAnimator3 != null) {
                        viewPropertyAnimator3.cancel();
                    }
                    ViewPropertyAnimator duration2 = this.f10090g.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(this.f10107x);
                    this.f10098o = duration2;
                    duration2.start();
                    ViewPropertyAnimator viewPropertyAnimator4 = this.f10099p;
                    if (viewPropertyAnimator4 != null) {
                        viewPropertyAnimator4.cancel();
                    }
                    ViewPropertyAnimator duration3 = this.f10093j.animate().alpha(0.0f).setDuration(this.f10107x);
                    this.f10099p = duration3;
                    duration3.start();
                }
            }
            this.f10088e.setVisibility((i10 == 1 || TextUtils.isEmpty(this.f10101r)) ? 8 : 0);
            this.f10089f.setVisibility(i10 == 1 ? 0 : 8);
            this.f10105v = i10;
            a();
            b();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void setSummary(@Nullable String str) {
        this.f10101r = str;
        b();
    }

    public void setSummaryFinished(@Nullable String str) {
        this.f10102s = str;
        b();
    }

    public void setTitle(String str) {
        this.f10100q = str;
        this.f10087d.setText(str);
    }

    public FelinVerticalStepperItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FelinVerticalStepperItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10102s = null;
        this.f10103t = 1;
        this.f10104u = false;
        this.f10105v = 0;
        this.f10106w = null;
        this.D = true;
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(2131559403, (ViewGroup) null);
        this.f10084a = viewInflate.findViewById(2131366545);
        this.f10085b = viewInflate.findViewById(2131366542);
        this.f10086c = (TextView) viewInflate.findViewById(2131366544);
        this.f10087d = (TextView) viewInflate.findViewById(2131366549);
        this.f10088e = (TextView) viewInflate.findViewById(2131366548);
        this.f10089f = (FrameLayout) viewInflate.findViewById(2131366539);
        this.f10090g = (FrameLayout) viewInflate.findViewById(2131366546);
        this.f10091h = (LinearLayout) viewInflate.findViewById(2131366547);
        this.f10092i = (ImageView) viewInflate.findViewById(2131366540);
        this.f10094k = viewInflate.findViewById(2131366543);
        this.f10093j = (ImageView) viewInflate.findViewById(2131366541);
        addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
        this.f10087d.getViewTreeObserver().addOnGlobalLayoutListener(new a(this));
        this.G = getResources().getDimensionPixelSize(2131165809);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.Y0, i10, 2131952878);
            this.f10100q = typedArrayObtainStyledAttributes.getString(12);
            this.f10101r = typedArrayObtainStyledAttributes.getString(10);
            this.f10102s = typedArrayObtainStyledAttributes.getString(11);
            this.f10103t = typedArrayObtainStyledAttributes.getInt(5, 1);
            this.f10105v = typedArrayObtainStyledAttributes.getInt(9, 0);
            this.f10104u = typedArrayObtainStyledAttributes.getBoolean(6, false);
            this.f10108y = typedArrayObtainStyledAttributes.getColor(8, this.f10108y);
            this.f10109z = typedArrayObtainStyledAttributes.getColor(0, this.f10109z);
            this.f10107x = typedArrayObtainStyledAttributes.getInt(1, this.f10107x);
            this.D = typedArrayObtainStyledAttributes.getBoolean(3, true);
            this.A = typedArrayObtainStyledAttributes.getColor(7, this.A);
            this.B = typedArrayObtainStyledAttributes.getColor(4, this.B);
            if (typedArrayObtainStyledAttributes.hasValue(2)) {
                this.C = typedArrayObtainStyledAttributes.getDrawable(2);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        setTitle(this.f10100q);
        b();
        setIndex(this.f10103t);
        setState(this.f10105v);
        setIsLastStep(this.f10104u);
        setDoneIcon(this.C);
        setAnimationEnabled(this.D);
        setLineColor(this.A);
        setErrorColor(this.B);
    }

    public void setSummary(@StringRes int i10) {
        setSummary(getResources().getString(i10));
    }

    public void setSummaryFinished(@StringRes int i10) {
        setSummaryFinished(getResources().getString(i10));
    }

    public void setTitle(@StringRes int i10) {
        setTitle(getResources().getString(i10));
    }

    public void setErrorText(@StringRes int i10) {
        if (i10 != 0) {
            setErrorText(getResources().getString(i10));
        } else {
            setErrorText((String) null);
        }
    }

    public static void bindSteppers(@NonNull FelinVerticalStepperItemView... felinVerticalStepperItemViewArr) {
        int i10 = 0;
        while (i10 < felinVerticalStepperItemViewArr.length - 1) {
            if (i10 != 0) {
                felinVerticalStepperItemViewArr[i10].bindSteppers(felinVerticalStepperItemViewArr[i10 - 1], null);
            }
            FelinVerticalStepperItemView felinVerticalStepperItemView = felinVerticalStepperItemViewArr[i10];
            i10++;
            felinVerticalStepperItemView.bindSteppers(null, felinVerticalStepperItemViewArr[i10]);
        }
    }
}
