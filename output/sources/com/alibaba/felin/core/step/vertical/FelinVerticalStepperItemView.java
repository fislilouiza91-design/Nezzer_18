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
    public final View f12193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f12194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f12195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f12196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f12197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FrameLayout f12198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final FrameLayout f12199g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearLayout f12200h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImageView f12201i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageView f12202j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View f12203k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ObjectAnimator f12204l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ObjectAnimator f12205m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ObjectAnimator f12206n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ViewPropertyAnimator f12207o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ViewPropertyAnimator f12208p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f12209q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f12210r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f12211s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f12212t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f12213u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f12214v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f12215w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f12216x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f12217y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f12218z;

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
        int i12;
        ViewGroup.LayoutParams layoutParams = this.f12203k.getLayoutParams();
        if (this.f12213u) {
            i12 = 0;
        } else {
            i12 = this.f12214v != 1 ? 28 : 36;
        }
        layoutParams.height = i12 * this.G;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i12, ViewGroup.LayoutParams layoutParams) {
        if (view.getId() == 2131368280) {
            super.addView(view, i12, layoutParams);
        } else {
            this.f12198f.addView(view, i12, layoutParams);
        }
    }

    public final void b() {
        TextView textView = this.f12197e;
        String str = this.f12215w;
        if (str == null && ((str = this.f12211s) == null || this.f12214v != 2)) {
            str = this.f12210r;
        }
        textView.setText(str);
        TextView textView2 = this.f12197e;
        textView2.setVisibility((this.f12214v == 1 || TextUtils.isEmpty(textView2.getText())) ? 8 : 0);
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
        return this.f12218z;
    }

    public int getAnimationDuration() {
        return this.f12216x;
    }

    public FrameLayout getCustomView() {
        return this.f12198f;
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
        return this.f12215w;
    }

    public int getIndex() {
        return this.f12212t;
    }

    @ColorInt
    public int getLineColor() {
        return this.A;
    }

    @ColorInt
    public int getNormalColor() {
        return this.f12217y;
    }

    public int getState() {
        return this.f12214v;
    }

    public String getSummary() {
        return this.f12210r;
    }

    public String getSummaryFinished() {
        return this.f12211s;
    }

    public String getTitle() {
        return this.f12209q;
    }

    public boolean isAnimationEnabled() {
        return this.D;
    }

    public boolean isLastStep() {
        return this.f12213u;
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
        itemViewState.title = this.f12209q;
        itemViewState.summary = this.f12210r;
        itemViewState.summaryFinished = this.f12211s;
        itemViewState.index = this.f12212t;
        itemViewState.isLastStep = this.f12213u;
        itemViewState.state = this.f12214v;
        itemViewState.animationDuration = this.f12216x;
        itemViewState.normalColor = this.f12217y;
        itemViewState.activatedColor = this.f12218z;
        itemViewState.doneIcon = this.C;
        itemViewState.errorText = this.f12215w;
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
        this.f12198f.removeAllViews();
    }

    public void setActivatedColor(@ColorInt int i12) {
        this.f12218z = i12;
        if (this.f12214v != 0) {
            this.f12193a.setBackgroundColor(i12);
        }
    }

    public void setActivatedColorResource(@ColorRes int i12) {
        setActivatedColor(getResources().getColor(i12));
    }

    public void setAnimationDuration(int i12) {
        this.f12216x = i12;
    }

    public void setAnimationEnabled(boolean z12) {
        this.D = z12;
        if (z12) {
            this.f12200h.setLayoutTransition(new LayoutTransition());
        } else {
            this.f12200h.setLayoutTransition(null);
        }
    }

    public void setDoneIcon(Drawable drawable) {
        this.C = drawable;
        this.f12201i.setImageDrawable(drawable);
    }

    public void setDoneIconResource(@DrawableRes int i12) {
        setDoneIcon(getResources().getDrawable(i12));
    }

    public void setErrorColor(@ColorInt int i12) {
        this.f12202j.getDrawable().setTint(i12);
        if (this.f12215w != null && i12 != this.B) {
            ObjectAnimator objectAnimator = this.f12204l;
            if (objectAnimator != null && objectAnimator.isRunning()) {
                this.f12204l.cancel();
            }
            ObjectAnimator objectAnimator2 = this.f12205m;
            if (objectAnimator2 != null && objectAnimator2.isRunning()) {
                this.f12205m.cancel();
            }
            this.f12196d.setTextColor(i12);
            this.f12197e.setTextColor(i12);
        }
        this.B = i12;
    }

    public void setErrorColorResource(@ColorRes int i12) {
        setErrorColor(getResources().getColor(i12));
    }

    public void setErrorText(@Nullable String str) {
        this.f12215w = str;
        TextView textView = this.f12197e;
        if (str == null) {
            str = this.f12210r;
        }
        textView.setText(str);
        setState(this.f12214v);
    }

    public void setIndex(int i12) {
        this.f12212t = i12;
        this.f12195c.setText(String.valueOf(i12));
    }

    public void setIsLastStep(boolean z12) {
        this.f12213u = z12;
        this.f12194b.setVisibility(z12 ? 4 : 0);
        a();
    }

    public void setLineColor(@ColorInt int i12) {
        this.A = i12;
        this.f12194b.setBackgroundColor(i12);
    }

    public void setLineColorResource(@ColorRes int i12) {
        setLineColor(getResources().getColor(i12));
    }

    public void setNormalColor(@ColorInt int i12) {
        this.f12217y = i12;
        if (this.f12214v == 0) {
            this.f12193a.setBackgroundColor(i12);
        }
    }

    public void setNormalColorResource(@ColorRes int i12) {
        setNormalColor(getResources().getColor(i12));
    }

    public synchronized void setState(int i12) {
        int i13;
        try {
            ObjectAnimator objectAnimator = this.f12206n;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            if (i12 != 0 && this.f12214v == 0) {
                ObjectAnimator objectAnimatorOfArgb = ObjectAnimator.ofArgb(this.f12193a, "backgroundColor", this.f12217y, this.f12218z);
                this.f12206n = objectAnimatorOfArgb;
                objectAnimatorOfArgb.setDuration(this.f12216x);
                this.f12206n.start();
            } else if (i12 != 0 || this.f12214v == 0) {
                this.f12193a.setBackgroundColor(i12 == 0 ? this.f12217y : this.f12218z);
            } else {
                ObjectAnimator objectAnimatorOfArgb2 = ObjectAnimator.ofArgb(this.f12193a, "backgroundColor", this.f12218z, this.f12217y);
                this.f12206n = objectAnimatorOfArgb2;
                objectAnimatorOfArgb2.setDuration(this.f12216x);
                this.f12206n.start();
            }
            if (i12 == 2 && this.f12214v != 2) {
                this.f12201i.animate().alpha(1.0f).setDuration(this.f12216x).start();
                this.f12195c.animate().alpha(0.0f).setDuration(this.f12216x).start();
            } else if (i12 == 2 || this.f12214v != 2) {
                this.f12201i.setAlpha(i12 == 2 ? 1.0f : 0.0f);
                this.f12195c.setAlpha(i12 == 2 ? 0.0f : 1.0f);
            } else {
                this.f12201i.animate().alpha(0.0f).setDuration(this.f12216x).start();
                this.f12195c.animate().alpha(1.0f).setDuration(this.f12216x).start();
            }
            int currentTextColor = this.f12196d.getCurrentTextColor();
            ObjectAnimator objectAnimator2 = this.f12204l;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            TextView textView = this.f12196d;
            Context context = getContext();
            if (i12 == 2) {
                i13 = 2131952132;
            } else {
                i13 = i12 == 0 ? 2131952133 : 2131952134;
            }
            textView.setTextAppearance(context, i13);
            if (this.f12215w != null) {
                ObjectAnimator objectAnimatorOfArgb3 = ObjectAnimator.ofArgb(this.f12196d, "textColor", currentTextColor, this.B);
                this.f12204l = objectAnimatorOfArgb3;
                objectAnimatorOfArgb3.setDuration(this.f12216x);
                this.f12204l.start();
                ObjectAnimator objectAnimator3 = this.f12205m;
                if (objectAnimator3 != null) {
                    objectAnimator3.cancel();
                }
                TextView textView2 = this.f12197e;
                ObjectAnimator objectAnimatorOfArgb4 = ObjectAnimator.ofArgb(textView2, "textColor", textView2.getCurrentTextColor(), this.B);
                this.f12205m = objectAnimatorOfArgb4;
                objectAnimatorOfArgb4.setDuration(this.f12216x);
                this.f12205m.start();
                if (this.f12202j.getAlpha() < 1.0f) {
                    ViewPropertyAnimator viewPropertyAnimator = this.f12207o;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    ViewPropertyAnimator duration = this.f12199g.animate().alpha(0.0f).setDuration(this.f12216x);
                    this.f12207o = duration;
                    duration.start();
                    this.f12202j.setScaleX(0.6f);
                    this.f12202j.setScaleY(0.6f);
                    ViewPropertyAnimator viewPropertyAnimator2 = this.f12208p;
                    if (viewPropertyAnimator2 != null) {
                        viewPropertyAnimator2.cancel();
                    }
                    ViewPropertyAnimator interpolator = this.f12202j.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(this.f12216x).setInterpolator(new OvershootInterpolator());
                    this.f12208p = interpolator;
                    interpolator.start();
                }
            } else {
                ObjectAnimator objectAnimator4 = this.f12205m;
                if (objectAnimator4 != null) {
                    objectAnimator4.cancel();
                }
                TextView textView3 = this.f12197e;
                ObjectAnimator objectAnimatorOfArgb5 = ObjectAnimator.ofArgb(textView3, "textColor", textView3.getCurrentTextColor(), this.A);
                this.f12205m = objectAnimatorOfArgb5;
                objectAnimatorOfArgb5.setDuration(this.f12216x);
                this.f12205m.start();
                if (this.f12199g.getAlpha() < 1.0f) {
                    this.f12199g.setScaleX(0.6f);
                    this.f12199g.setScaleY(0.6f);
                    ViewPropertyAnimator viewPropertyAnimator3 = this.f12207o;
                    if (viewPropertyAnimator3 != null) {
                        viewPropertyAnimator3.cancel();
                    }
                    ViewPropertyAnimator duration2 = this.f12199g.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(this.f12216x);
                    this.f12207o = duration2;
                    duration2.start();
                    ViewPropertyAnimator viewPropertyAnimator4 = this.f12208p;
                    if (viewPropertyAnimator4 != null) {
                        viewPropertyAnimator4.cancel();
                    }
                    ViewPropertyAnimator duration3 = this.f12202j.animate().alpha(0.0f).setDuration(this.f12216x);
                    this.f12208p = duration3;
                    duration3.start();
                }
            }
            this.f12197e.setVisibility((i12 == 1 || TextUtils.isEmpty(this.f12210r)) ? 8 : 0);
            this.f12198f.setVisibility(i12 == 1 ? 0 : 8);
            this.f12214v = i12;
            a();
            b();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void setSummary(@Nullable String str) {
        this.f12210r = str;
        b();
    }

    public void setSummaryFinished(@Nullable String str) {
        this.f12211s = str;
        b();
    }

    public void setTitle(String str) {
        this.f12209q = str;
        this.f12196d.setText(str);
    }

    public FelinVerticalStepperItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FelinVerticalStepperItemView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f12211s = null;
        this.f12212t = 1;
        this.f12213u = false;
        this.f12214v = 0;
        this.f12215w = null;
        this.D = true;
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(2131559403, (ViewGroup) null);
        this.f12193a = viewInflate.findViewById(2131366545);
        this.f12194b = viewInflate.findViewById(2131366542);
        this.f12195c = (TextView) viewInflate.findViewById(2131366544);
        this.f12196d = (TextView) viewInflate.findViewById(2131366549);
        this.f12197e = (TextView) viewInflate.findViewById(2131366548);
        this.f12198f = (FrameLayout) viewInflate.findViewById(2131366539);
        this.f12199g = (FrameLayout) viewInflate.findViewById(2131366546);
        this.f12200h = (LinearLayout) viewInflate.findViewById(2131366547);
        this.f12201i = (ImageView) viewInflate.findViewById(2131366540);
        this.f12203k = viewInflate.findViewById(2131366543);
        this.f12202j = (ImageView) viewInflate.findViewById(2131366541);
        addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
        this.f12196d.getViewTreeObserver().addOnGlobalLayoutListener(new a(this));
        this.G = getResources().getDimensionPixelSize(2131165809);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.Y0, i12, 2131952878);
            this.f12209q = typedArrayObtainStyledAttributes.getString(12);
            this.f12210r = typedArrayObtainStyledAttributes.getString(10);
            this.f12211s = typedArrayObtainStyledAttributes.getString(11);
            this.f12212t = typedArrayObtainStyledAttributes.getInt(5, 1);
            this.f12214v = typedArrayObtainStyledAttributes.getInt(9, 0);
            this.f12213u = typedArrayObtainStyledAttributes.getBoolean(6, false);
            this.f12217y = typedArrayObtainStyledAttributes.getColor(8, this.f12217y);
            this.f12218z = typedArrayObtainStyledAttributes.getColor(0, this.f12218z);
            this.f12216x = typedArrayObtainStyledAttributes.getInt(1, this.f12216x);
            this.D = typedArrayObtainStyledAttributes.getBoolean(3, true);
            this.A = typedArrayObtainStyledAttributes.getColor(7, this.A);
            this.B = typedArrayObtainStyledAttributes.getColor(4, this.B);
            if (typedArrayObtainStyledAttributes.hasValue(2)) {
                this.C = typedArrayObtainStyledAttributes.getDrawable(2);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        setTitle(this.f12209q);
        b();
        setIndex(this.f12212t);
        setState(this.f12214v);
        setIsLastStep(this.f12213u);
        setDoneIcon(this.C);
        setAnimationEnabled(this.D);
        setLineColor(this.A);
        setErrorColor(this.B);
    }

    public void setSummary(@StringRes int i12) {
        setSummary(getResources().getString(i12));
    }

    public void setSummaryFinished(@StringRes int i12) {
        setSummaryFinished(getResources().getString(i12));
    }

    public void setTitle(@StringRes int i12) {
        setTitle(getResources().getString(i12));
    }

    public void setErrorText(@StringRes int i12) {
        if (i12 != 0) {
            setErrorText(getResources().getString(i12));
        } else {
            setErrorText((String) null);
        }
    }

    public static void bindSteppers(@NonNull FelinVerticalStepperItemView... felinVerticalStepperItemViewArr) {
        int i12 = 0;
        while (i12 < felinVerticalStepperItemViewArr.length - 1) {
            if (i12 != 0) {
                felinVerticalStepperItemViewArr[i12].bindSteppers(felinVerticalStepperItemViewArr[i12 - 1], null);
            }
            FelinVerticalStepperItemView felinVerticalStepperItemView = felinVerticalStepperItemViewArr[i12];
            i12++;
            felinVerticalStepperItemView.bindSteppers(null, felinVerticalStepperItemViewArr[i12]);
        }
    }
}
