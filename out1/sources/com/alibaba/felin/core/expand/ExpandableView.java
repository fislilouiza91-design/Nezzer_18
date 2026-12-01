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
    public float f9566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f9567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RelativeLayout f9568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LinearLayout f9569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImageView f9570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f9571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ValueAnimator f9572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RotateAnimation f9573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9574i;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ExpandableView expandableView = ExpandableView.this;
            if (expandableView.f9569d.isShown()) {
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
                ExpandableView.this.f9574i = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                b bVar = b.this;
                ExpandableView.this.f9574i = true;
                ExpandableView.this.requestLayout();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                ExpandableView.this.f9574i = false;
            }
        }

        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ExpandableView expandableView = ExpandableView.this;
            expandableView.f9569d.getViewTreeObserver().removeOnPreDrawListener(this);
            expandableView.f9569d.setVisibility(8);
            expandableView.f9569d.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            expandableView.f9572g = ExpandableView.access$200(expandableView, 0, expandableView.f9569d.getMeasuredHeight());
            expandableView.f9572g.addListener(new a());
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
            expandableView.f9569d.setVisibility(8);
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
        this.f9574i = false;
        a();
    }

    public static ValueAnimator access$200(ExpandableView expandableView, int i10, int i11) {
        expandableView.getClass();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i10, i11);
        valueAnimatorOfInt.setDuration(160L);
        valueAnimatorOfInt.addUpdateListener(new ti.c(expandableView, i10, i11));
        return valueAnimatorOfInt;
    }

    public static /* synthetic */ d access$400(ExpandableView expandableView) {
        expandableView.getClass();
        return null;
    }

    public final void a() {
        View.inflate(getContext(), 2131559148, this);
        this.f9567b = (TextView) findViewById(2131363321);
        this.f9568c = (RelativeLayout) findViewById(2131363316);
        this.f9569d = (LinearLayout) findViewById(2131363317);
        this.f9570e = (ImageView) findViewById(2131363318);
        this.f9571f = (ImageView) findViewById(2131363319);
        this.f9569d.setVisibility(8);
        this.f9568c.setOnClickListener(new a());
        this.f9569d.getViewTreeObserver().addOnPreDrawListener(new b());
    }

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        this.f9569d.addView(view, layoutParams);
        this.f9569d.invalidate();
    }

    public void collapse() {
        int height = this.f9569d.getHeight();
        RotateAnimation rotateAnimation = new RotateAnimation(this.f9566a, 0.0f, this.f9571f.getMeasuredWidth() / 2, this.f9571f.getMeasuredHeight() / 2);
        this.f9573h = rotateAnimation;
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.f9573h.setRepeatCount(0);
        this.f9573h.setFillAfter(true);
        this.f9573h.setDuration(160L);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, 0);
        valueAnimatorOfInt.setDuration(160L);
        valueAnimatorOfInt.addUpdateListener(new ti.c(this, height, 0));
        valueAnimatorOfInt.addListener(new c());
        this.f9571f.startAnimation(this.f9573h);
        valueAnimatorOfInt.start();
    }

    public void expand() {
        this.f9569d.setVisibility(0);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, this.f9566a, this.f9571f.getMeasuredWidth() / 2, this.f9571f.getMeasuredHeight() / 2);
        this.f9573h = rotateAnimation;
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.f9573h.setRepeatCount(0);
        this.f9573h.setFillAfter(true);
        this.f9573h.setDuration(160L);
        this.f9571f.startAnimation(this.f9573h);
        this.f9572g.start();
    }

    public void fillData(int i10, String str, boolean z10) {
        this.f9567b.setText(str);
        if (i10 == 0) {
            this.f9570e.setVisibility(8);
        } else {
            this.f9570e.setImageResource(i10);
        }
        if (z10) {
            this.f9566a = 180.0f;
            this.f9571f.setImageResource(2131231895);
        } else {
            this.f9566a = -225.0f;
            this.f9571f.setImageResource(2131231895);
        }
    }

    public LinearLayout getContentLayout() {
        return this.f9569d;
    }

    public TextView getTextView() {
        return this.f9567b;
    }

    public boolean isExpandAnimEnd() {
        return this.f9574i;
    }

    public boolean isExpanded() {
        LinearLayout linearLayout = this.f9569d;
        if (linearLayout != null) {
            return linearLayout.isShown();
        }
        return false;
    }

    public void removeAllContentView() {
        this.f9569d.removeAllViews();
    }

    public void setExpandListener(d dVar) {
    }

    public void setVisibleLayoutHeight(int i10) {
        this.f9568c.getLayoutParams().height = i10;
    }

    public ExpandableView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9574i = false;
        a();
    }

    public ExpandableView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f9574i = false;
        a();
    }

    public void fillData(int i10, int i11, boolean z10) {
        fillData(i10, getResources().getString(i11), z10);
    }

    public void fillData(int i10, String str) {
        fillData(i10, str, false);
    }

    public void fillData(int i10, int i11) {
        fillData(i10, getResources().getString(i11), false);
    }
}
