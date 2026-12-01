package com.aliexpress.module.choice.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class BezierAnimatorView extends View implements ValueAnimator.AnimatorUpdateListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int VIEW_SIZE = 24;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f29735a;
    protected Point endPosition;
    protected Context mContext;
    protected Point startPosition;

    public class a extends AnimatorListenerAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1578827164")) {
                iSurgeon.surgeon$dispatch("1578827164", new Object[]{this, animator});
                return;
            }
            super.onAnimationEnd(animator);
            BezierAnimatorView bezierAnimatorView = BezierAnimatorView.this;
            ((ViewGroup) bezierAnimatorView.getParent()).removeView(bezierAnimatorView);
        }
    }

    public class b implements TypeEvaluator<Point> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Point f29737a;

        @Override // android.animation.TypeEvaluator
        public final Point evaluate(float f12, Point point, Point point2) {
            Point point3 = point;
            Point point4 = point2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-359753072")) {
                return (Point) iSurgeon.surgeon$dispatch("-359753072", new Object[]{this, Float.valueOf(f12), point3, point4});
            }
            float f13 = 1.0f - f12;
            float f14 = f13 * f13;
            float f15 = point3.x * f14;
            float f16 = 2.0f * f12 * f13;
            Point point5 = this.f29737a;
            float f17 = f12 * f12;
            return new Point((int) ((point4.x * f17) + (point5.x * f16) + f15), (int) ((f17 * point4.y) + (f16 * point5.y) + (f14 * point3.y)));
        }
    }

    public BezierAnimatorView(Context context) {
        this(context, null);
    }

    public boolean isIslandShopCard() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1845929889") ? ((Boolean) iSurgeon.surgeon$dispatch("1845929889", new Object[]{this})).booleanValue() : this.f29735a;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1787317530")) {
            iSurgeon.surgeon$dispatch("1787317530", new Object[]{this, valueAnimator});
            return;
        }
        Point point = (Point) valueAnimator.getAnimatedValue();
        setX(point.x);
        setY(point.y);
        invalidate();
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-61187863")) {
            iSurgeon.surgeon$dispatch("-61187863", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            int iA = com.aliexpress.service.utils.a.a(this.mContext, 24.0f);
            setMeasuredDimension(iA, iA);
        }
    }

    public void setEndPosition(Point point) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1745840675")) {
            iSurgeon.surgeon$dispatch("1745840675", new Object[]{this, point});
        } else {
            this.endPosition = point;
        }
    }

    public void setIslandShopCard(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-128233463")) {
            iSurgeon.surgeon$dispatch("-128233463", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f29735a = z12;
        }
    }

    public void setStartPosition(Point point) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "349657468")) {
            iSurgeon.surgeon$dispatch("349657468", new Object[]{this, point});
        } else {
            point.y -= 10;
            this.startPosition = point;
        }
    }

    public void startBeizerAnimation() {
        Point point;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "827439201")) {
            iSurgeon.surgeon$dispatch("827439201", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "239766992")) {
            iSurgeon2.surgeon$dispatch("239766992", new Object[]{this});
        } else if (this.f29735a) {
            setBackgroundResource(2131231565);
        } else if (ds0.a.c()) {
            setBackgroundResource(2131231563);
        } else if (ds0.a.a()) {
            setBackgroundResource(2131231562);
        } else if (ds0.a.d()) {
            setBackgroundResource(2131231564);
        } else {
            setBackgroundResource(2131231565);
        }
        Point point2 = this.startPosition;
        if (point2 == null || (point = this.endPosition) == null) {
            return;
        }
        Point point3 = new Point((point2.x + point.x) / 2, point2.y - com.aliexpress.service.utils.a.a(this.mContext, 100.0f));
        b bVar = new b();
        bVar.f29737a = point3;
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(bVar, this.startPosition, this.endPosition);
        valueAnimatorOfObject.addUpdateListener(this);
        valueAnimatorOfObject.addListener(new a());
        valueAnimatorOfObject.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, 0.5f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, 0.5f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfObject, objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(500L);
        animatorSet.start();
    }

    public BezierAnimatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BezierAnimatorView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.mContext = context;
    }
}
