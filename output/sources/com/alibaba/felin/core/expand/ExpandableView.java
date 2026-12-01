package com.alibaba.felin.core.expand;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ExpandableView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f11675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f11676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RelativeLayout f11677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LinearLayout f11678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImageView f11679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f11680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ValueAnimator f11681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RotateAnimation f11682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11683i;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ExpandableView expandableView = ExpandableView.this;
            if (expandableView.f11678d.isShown()) {
                expandableView.collapse();
            } else {
                expandableView.expand();
            }
        }
    }

    public class b implements ViewTreeObserver.OnPreDrawListener {

        public class a implements Animator.AnimatorListener {
            public a() {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                ExpandableView.this.f11683i = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                b bVar = b.this;
                ExpandableView.this.f11683i = true;
                ExpandableView.this.requestLayout();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                ExpandableView.this.f11683i = false;
            }
        }

        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ExpandableView expandableView = ExpandableView.this;
            expandableView.f11678d.getViewTreeObserver().removeOnPreDrawListener(this);
            expandableView.f11678d.setVisibility(8);
            expandableView.f11678d.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            expandableView.f11681g = ExpandableView.access$200(expandableView, 0, expandableView.f11678d.getMeasuredHeight());
            expandableView.f11681g.addListener(new a());
            return true;
        }
    }

    public class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ExpandableView expandableView = ExpandableView.this;
            expandableView.f11678d.setVisibility(8);
            ExpandableView.access$400(expandableView);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public interface d {
    }

    public ExpandableView(Context context) {
        super(context);
        this.f11683i = false;
        a();
    }

    public static ValueAnimator access$200(ExpandableView expandableView, int i12, int i13) {
        expandableView.getClass();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i12, i13);
        valueAnimatorOfInt.setDuration(160L);
        valueAnimatorOfInt.addUpdateListener(new ti.c(expandableView, i12, i13));
        return valueAnimatorOfInt;
    }

    public static /* synthetic */ d access$400(ExpandableView expandableView) {
        expandableView.getClass();
        return null;
    }

    public final void a() {
        View.inflate(getContext(), 2131559148, this);
        this.f11676b = (TextView) findViewById(2131363321);
        this.f11677c = (RelativeLayout) findViewById(2131363316);
        this.f11678d = (LinearLayout) findViewById(2131363317);
        this.f11679e = (ImageView) findViewById(2131363318);
        this.f11680f = (ImageView) findViewById(2131363319);
        this.f11678d.setVisibility(8);
        this.f11677c.setOnClickListener(new a());
        this.f11678d.getViewTreeObserver().addOnPreDrawListener(new b());
    }

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        this.f11678d.addView(view, layoutParams);
        this.f11678d.invalidate();
    }

    public void collapse() {
        int height = this.f11678d.getHeight();
        RotateAnimation rotateAnimation = new RotateAnimation(this.f11675a, 0.0f, this.f11680f.getMeasuredWidth() / 2, this.f11680f.getMeasuredHeight() / 2);
        this.f11682h = rotateAnimation;
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.f11682h.setRepeatCount(0);
        this.f11682h.setFillAfter(true);
        this.f11682h.setDuration(160L);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, 0);
        valueAnimatorOfInt.setDuration(160L);
        valueAnimatorOfInt.addUpdateListener(new ti.c(this, height, 0));
        valueAnimatorOfInt.addListener(new c());
        this.f11680f.startAnimation(this.f11682h);
        valueAnimatorOfInt.start();
    }

    public void expand() {
        this.f11678d.setVisibility(0);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, this.f11675a, this.f11680f.getMeasuredWidth() / 2, this.f11680f.getMeasuredHeight() / 2);
        this.f11682h = rotateAnimation;
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.f11682h.setRepeatCount(0);
        this.f11682h.setFillAfter(true);
        this.f11682h.setDuration(160L);
        this.f11680f.startAnimation(this.f11682h);
        this.f11681g.start();
    }

    public void fillData(int i12, String str, boolean z12) {
        this.f11676b.setText(str);
        if (i12 == 0) {
            this.f11679e.setVisibility(8);
        } else {
            this.f11679e.setImageResource(i12);
        }
        if (z12) {
            this.f11675a = 180.0f;
            this.f11680f.setImageResource(2131231895);
        } else {
            this.f11675a = -225.0f;
            this.f11680f.setImageResource(2131231895);
        }
    }

    public LinearLayout getContentLayout() {
        return this.f11678d;
    }

    public TextView getTextView() {
        return this.f11676b;
    }

    public boolean isExpandAnimEnd() {
        return this.f11683i;
    }

    public boolean isExpanded() {
        LinearLayout linearLayout = this.f11678d;
        if (linearLayout != null) {
            return linearLayout.isShown();
        }
        return false;
    }

    public void removeAllContentView() {
        this.f11678d.removeAllViews();
    }

    public void setExpandListener(d dVar) {
    }

    public void setVisibleLayoutHeight(int i12) {
        this.f11677c.getLayoutParams().height = i12;
    }

    public ExpandableView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11683i = false;
        a();
    }

    public ExpandableView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f11683i = false;
        a();
    }

    public void fillData(int i12, int i13, boolean z12) {
        fillData(i12, getResources().getString(i13), z12);
    }

    public void fillData(int i12, String str) {
        fillData(i12, str, false);
    }

    public void fillData(int i12, int i13) {
        fillData(i12, getResources().getString(i13), false);
    }
}
