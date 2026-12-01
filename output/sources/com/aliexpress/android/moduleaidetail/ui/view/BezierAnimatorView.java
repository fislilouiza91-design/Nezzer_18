package com.aliexpress.android.moduleaidetail.ui.view;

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

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class BezierAnimatorView extends View implements ValueAnimator.AnimatorUpdateListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int VIEW_SIZE = 24;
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
            if (InstrumentAPI.support(iSurgeon, "-1153606711")) {
                iSurgeon.surgeon$dispatch("-1153606711", new Object[]{this, animator});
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
        public Point f22033a;

        @Override // android.animation.TypeEvaluator
        public final Point evaluate(float f12, Point point, Point point2) {
            Point point3 = point;
            Point point4 = point2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1154536387")) {
                return (Point) iSurgeon.surgeon$dispatch("-1154536387", new Object[]{this, Float.valueOf(f12), point3, point4});
            }
            float f13 = 1.0f - f12;
            float f14 = f13 * f13;
            float f15 = point3.x * f14;
            float f16 = 2.0f * f12 * f13;
            Point point5 = this.f22033a;
            float f17 = f12 * f12;
            return new Point((int) ((point4.x * f17) + (point5.x * f16) + f15), (int) ((f17 * point4.y) + (f16 * point5.y) + (f14 * point3.y)));
        }
    }

    public BezierAnimatorView(Context context) {
        this(context, null);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1134258809")) {
            iSurgeon.surgeon$dispatch("-1134258809", new Object[]{this, valueAnimator});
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
        if (InstrumentAPI.support(iSurgeon, "23235868")) {
            iSurgeon.surgeon$dispatch("23235868", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            int iA = com.aliexpress.service.utils.a.a(this.mContext, 24.0f);
            setMeasuredDimension(iA, iA);
        }
    }

    public void setEndPosition(Point point) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-315937264")) {
            iSurgeon.surgeon$dispatch("-315937264", new Object[]{this, point});
        } else {
            this.endPosition = point;
        }
    }

    public void setStartPosition(Point point) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1039018455")) {
            iSurgeon.surgeon$dispatch("-1039018455", new Object[]{this, point});
        } else {
            point.y -= 10;
            this.startPosition = point;
        }
    }

    public void startBeizerAnimation() {
        Point point;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-354054770")) {
            iSurgeon.surgeon$dispatch("-354054770", new Object[]{this});
            return;
        }
        Point point2 = this.startPosition;
        if (point2 == null || (point = this.endPosition) == null) {
            return;
        }
        Point point3 = new Point((point2.x + point.x) / 2, point2.y - com.aliexpress.service.utils.a.a(this.mContext, 100.0f));
        b bVar = new b();
        bVar.f22033a = point3;
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(bVar, this.startPosition, this.endPosition);
        valueAnimatorOfObject.addUpdateListener(this);
        valueAnimatorOfObject.addListener(new a());
        valueAnimatorOfObject.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, 0.5f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, 0.5f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfObject, objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(400L);
        animatorSet.start();
    }

    public BezierAnimatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BezierAnimatorView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.mContext = context;
        setBackgroundResource(2131231561);
    }
}
