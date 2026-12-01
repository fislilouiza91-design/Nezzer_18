package com.alibaba.felin.core.dialog;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.annotation.AnimatorRes;
import androidx.annotation.DrawableRes;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.fastjson.parser.JSONToken;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinSlidingPagerIndicator extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewPager f9487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Animator f9495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Animator f9496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Animator f9497k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Animator f9498l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9499m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a f9500n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b f9501o;

    public class a implements ViewPager.h {
        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i10, float f10, int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i10) {
            View childAt;
            FelinSlidingPagerIndicator felinSlidingPagerIndicator = FelinSlidingPagerIndicator.this;
            if (felinSlidingPagerIndicator.f9487a.getAdapter() == null || felinSlidingPagerIndicator.f9487a.getAdapter().getCount() <= 0) {
                return;
            }
            if (felinSlidingPagerIndicator.f9496j.isRunning()) {
                felinSlidingPagerIndicator.f9496j.end();
                felinSlidingPagerIndicator.f9496j.cancel();
            }
            if (felinSlidingPagerIndicator.f9495i.isRunning()) {
                felinSlidingPagerIndicator.f9495i.end();
                felinSlidingPagerIndicator.f9495i.cancel();
            }
            if (felinSlidingPagerIndicator.f9499m >= 0 && (childAt = felinSlidingPagerIndicator.getChildAt(felinSlidingPagerIndicator.f9499m)) != null) {
                childAt.setBackgroundResource(felinSlidingPagerIndicator.f9494h);
                felinSlidingPagerIndicator.f9496j.setTarget(childAt);
                felinSlidingPagerIndicator.f9496j.start();
            }
            View childAt2 = felinSlidingPagerIndicator.getChildAt(i10);
            if (childAt2 != null) {
                childAt2.setBackgroundResource(felinSlidingPagerIndicator.f9493g);
                felinSlidingPagerIndicator.f9495i.setTarget(childAt2);
                felinSlidingPagerIndicator.f9495i.start();
            }
            felinSlidingPagerIndicator.f9499m = i10;
        }
    }

    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            int count;
            super.onChanged();
            FelinSlidingPagerIndicator felinSlidingPagerIndicator = FelinSlidingPagerIndicator.this;
            if (felinSlidingPagerIndicator.f9487a == null || (count = felinSlidingPagerIndicator.f9487a.getAdapter().getCount()) == felinSlidingPagerIndicator.getChildCount()) {
                return;
            }
            if (felinSlidingPagerIndicator.f9499m < count) {
                felinSlidingPagerIndicator.f9499m = felinSlidingPagerIndicator.f9487a.getCurrentItem();
            } else {
                felinSlidingPagerIndicator.f9499m = -1;
            }
            felinSlidingPagerIndicator.c();
        }
    }

    public class c implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            return Math.abs(1.0f - f10);
        }
    }

    public FelinSlidingPagerIndicator(Context context) {
        super(context);
        this.f9488b = -1;
        this.f9489c = -1;
        this.f9490d = -1;
        this.f9491e = 2130837517;
        this.f9492f = 0;
        this.f9493g = 2131232007;
        this.f9494h = 2131232007;
        this.f9499m = -1;
        this.f9500n = new a();
        this.f9501o = new b();
        b(context);
    }

    public final void a(int i10, @DrawableRes int i11, Animator animator) {
        if (animator.isRunning()) {
            animator.end();
            animator.cancel();
        }
        View view = new View(getContext());
        view.setBackgroundResource(i11);
        addView(view, this.f9489c, this.f9490d);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (i10 == 0) {
            int i12 = this.f9488b;
            layoutParams.leftMargin = i12;
            layoutParams.rightMargin = i12;
        } else {
            int i13 = this.f9488b;
            layoutParams.topMargin = i13;
            layoutParams.bottomMargin = i13;
        }
        view.setLayoutParams(layoutParams);
        animator.setTarget(view);
        animator.start();
    }

    public final void b(Context context) {
        Animator animatorLoadAnimator;
        Animator animatorLoadAnimator2;
        int iDip2px = this.f9489c;
        if (iDip2px < 0) {
            iDip2px = dip2px(5.0f);
        }
        this.f9489c = iDip2px;
        int iDip2px2 = this.f9490d;
        if (iDip2px2 < 0) {
            iDip2px2 = dip2px(5.0f);
        }
        this.f9490d = iDip2px2;
        int iDip2px3 = this.f9488b;
        if (iDip2px3 < 0) {
            iDip2px3 = dip2px(5.0f);
        }
        this.f9488b = iDip2px3;
        int i10 = this.f9491e;
        if (i10 == 0) {
            i10 = 2130837517;
        }
        this.f9491e = i10;
        this.f9495i = AnimatorInflater.loadAnimator(context, i10);
        Animator animatorLoadAnimator3 = AnimatorInflater.loadAnimator(context, this.f9491e);
        this.f9497k = animatorLoadAnimator3;
        animatorLoadAnimator3.setDuration(0L);
        int i11 = this.f9492f;
        if (i11 == 0) {
            animatorLoadAnimator = AnimatorInflater.loadAnimator(context, this.f9491e);
            animatorLoadAnimator.setInterpolator(new c());
        } else {
            animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i11);
        }
        this.f9496j = animatorLoadAnimator;
        int i12 = this.f9492f;
        if (i12 == 0) {
            animatorLoadAnimator2 = AnimatorInflater.loadAnimator(context, this.f9491e);
            animatorLoadAnimator2.setInterpolator(new c());
        } else {
            animatorLoadAnimator2 = AnimatorInflater.loadAnimator(context, i12);
        }
        this.f9498l = animatorLoadAnimator2;
        animatorLoadAnimator2.setDuration(0L);
        int i13 = this.f9493g;
        if (i13 == 0) {
            i13 = 2131232007;
        }
        this.f9493g = i13;
        int i14 = this.f9494h;
        if (i14 != 0) {
            i13 = i14;
        }
        this.f9494h = i13;
    }

    public final void c() {
        removeAllViews();
        int count = this.f9487a.getAdapter().getCount();
        if (count <= 0) {
            return;
        }
        int currentItem = this.f9487a.getCurrentItem();
        int orientation = getOrientation();
        for (int i10 = 0; i10 < count; i10++) {
            if (currentItem == i10) {
                a(orientation, this.f9493g, this.f9497k);
            } else {
                a(orientation, this.f9494h, this.f9498l);
            }
        }
    }

    public void configureIndicator(int i10, int i11, int i12) {
        configureIndicator(i10, i11, i12, 2130837517, 0, 2131232007, 2131232007);
    }

    public final void d(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.U0);
            this.f9489c = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, -1);
            this.f9490d = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, -1);
            this.f9488b = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, -1);
            this.f9491e = typedArrayObtainStyledAttributes.getResourceId(0, 2130837517);
            this.f9492f = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(2, 2131232007);
            this.f9493g = resourceId;
            this.f9494h = typedArrayObtainStyledAttributes.getResourceId(3, resourceId);
            setOrientation(typedArrayObtainStyledAttributes.getInt(7, -1) == 1 ? 1 : 0);
            int i10 = typedArrayObtainStyledAttributes.getInt(4, -1);
            if (i10 < 0) {
                i10 = 17;
            }
            setGravity(i10);
            typedArrayObtainStyledAttributes.recycle();
        }
        b(context);
    }

    public int dip2px(float f10) {
        return (int) ((f10 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public DataSetObserver getDataSetObserver() {
        return this.f9501o;
    }

    public void setViewPager(ViewPager viewPager) {
        this.f9487a = viewPager;
        if (viewPager == null || viewPager.getAdapter() == null) {
            return;
        }
        this.f9499m = -1;
        c();
        ViewPager viewPager2 = this.f9487a;
        a aVar = this.f9500n;
        viewPager2.removeOnPageChangeListener(aVar);
        this.f9487a.addOnPageChangeListener(aVar);
        aVar.onPageSelected(this.f9487a.getCurrentItem());
    }

    public void configureIndicator(int i10, int i11, int i12, @AnimatorRes int i13, @AnimatorRes int i14, @DrawableRes int i15, @DrawableRes int i16) {
        this.f9489c = i10;
        this.f9490d = i11;
        this.f9488b = i12;
        this.f9491e = i13;
        this.f9492f = i14;
        this.f9493g = i15;
        this.f9494h = i16;
        b(getContext());
    }

    public FelinSlidingPagerIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9488b = -1;
        this.f9489c = -1;
        this.f9490d = -1;
        this.f9491e = 2130837517;
        this.f9492f = 0;
        this.f9493g = 2131232007;
        this.f9494h = 2131232007;
        this.f9499m = -1;
        this.f9500n = new a();
        this.f9501o = new b();
        d(context, attributeSet);
    }

    public FelinSlidingPagerIndicator(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f9488b = -1;
        this.f9489c = -1;
        this.f9490d = -1;
        this.f9491e = 2130837517;
        this.f9492f = 0;
        this.f9493g = 2131232007;
        this.f9494h = 2131232007;
        this.f9499m = -1;
        this.f9500n = new a();
        this.f9501o = new b();
        d(context, attributeSet);
    }

    @TargetApi(JSONToken.SET)
    public FelinSlidingPagerIndicator(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f9488b = -1;
        this.f9489c = -1;
        this.f9490d = -1;
        this.f9491e = 2130837517;
        this.f9492f = 0;
        this.f9493g = 2131232007;
        this.f9494h = 2131232007;
        this.f9499m = -1;
        this.f9500n = new a();
        this.f9501o = new b();
        d(context, attributeSet);
    }
}
