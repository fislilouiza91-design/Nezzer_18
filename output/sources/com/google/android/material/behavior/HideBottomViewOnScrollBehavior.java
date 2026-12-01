package com.google.android.material.behavior;

import aj1.a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f44873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f44874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public ViewPropertyAnimator f44875d;

    public HideBottomViewOnScrollBehavior() {
        this.f44872a = 0;
        this.f44873b = 2;
        this.f44874c = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean h(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v12, int i12) {
        this.f44872a = v12.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v12.getLayoutParams()).bottomMargin;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void p(CoordinatorLayout coordinatorLayout, @NonNull V v12, @NonNull View view, int i12, int i13, int i14, int i15, int i16, @NonNull int[] iArr) {
        if (i13 > 0) {
            y(v12);
            return;
        }
        if (i13 >= 0 || this.f44873b == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f44875d;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v12.clearAnimation();
        }
        this.f44873b = 2;
        this.f44875d = v12.animate().translationY(0).setInterpolator(a.f607d).setDuration(225L).setListener(new bj1.a(this));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean u(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v12, @NonNull View view, @NonNull View view2, int i12, int i13) {
        return i12 == 2;
    }

    public final void y(@NonNull V v12) {
        if (this.f44873b == 1) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f44875d;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v12.clearAnimation();
        }
        this.f44873b = 1;
        this.f44875d = v12.animate().translationY(this.f44872a + this.f44874c).setInterpolator(a.f606c).setDuration(175L).setListener(new bj1.a(this));
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f44872a = 0;
        this.f44873b = 2;
        this.f44874c = 0;
    }
}
