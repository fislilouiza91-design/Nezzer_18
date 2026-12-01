package com.alibaba.aliexpress.android.search.core.combine.animator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import com.alibaba.aliexpress.res.widget.rounded.RoundedImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class BezierAnimatorView extends RoundedImageView implements ValueAnimator.AnimatorUpdateListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected Point endPosition;
    protected Point startPosition;

    public class a extends AnimatorListenerAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1064372192")) {
                iSurgeon.surgeon$dispatch("1064372192", new Object[]{this, animator});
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
        public Point f6942a;

        @Override // android.animation.TypeEvaluator
        public final Point evaluate(float f10, Point point, Point point2) {
            Point point3 = point;
            Point point4 = point2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1150629164")) {
                return (Point) iSurgeon.surgeon$dispatch("-1150629164", new Object[]{this, Float.valueOf(f10), point3, point4});
            }
            float f11 = 1.0f - f10;
            float f12 = f11 * f11;
            float f13 = point3.x * f12;
            float f14 = 2.0f * f10 * f11;
            Point point5 = this.f6942a;
            float f15 = f10 * f10;
            return new Point((int) ((point4.x * f15) + (point5.x * f14) + f13), (int) ((f15 * point4.y) + (f14 * point5.y) + (f12 * point3.y)));
        }
    }

    public BezierAnimatorView(Context context) {
        super(context);
        setRadius(context);
    }

    private void setRadius(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "530953208")) {
            iSurgeon.surgeon$dispatch("530953208", new Object[]{this, context});
        } else {
            setScaleType(ImageView.ScaleType.FIT_XY);
            setCornerRadius(com.aliexpress.service.utils.a.a(context, 30.0f));
        }
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView
    public void load(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "10322634")) {
            iSurgeon.surgeon$dispatch("10322634", new Object[]{this, str});
        } else {
            super.load(str);
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2127991902")) {
            iSurgeon.surgeon$dispatch("2127991902", new Object[]{this, valueAnimator});
            return;
        }
        Point point = (Point) valueAnimator.getAnimatedValue();
        setX(point.x);
        setY(point.y);
        invalidate();
    }

    public void setEndPosition(Point point) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1547401063")) {
            iSurgeon.surgeon$dispatch("1547401063", new Object[]{this, point});
        } else {
            this.endPosition = point;
        }
    }

    public void setStartPosition(Point point) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1372248640")) {
            iSurgeon.surgeon$dispatch("-1372248640", new Object[]{this, point});
        } else {
            point.y -= 10;
            this.startPosition = point;
        }
    }

    public void startBeizerAnimation() {
        Point point;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-508211547")) {
            iSurgeon.surgeon$dispatch("-508211547", new Object[]{this});
            return;
        }
        Point point2 = this.startPosition;
        if (point2 == null || (point = this.endPosition) == null) {
            return;
        }
        Point point3 = new Point((point2.x + point.x) / 2, point2.y - com.aliexpress.service.utils.a.a(getContext(), 120.0f));
        b bVar = new b();
        bVar.f6942a = point3;
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(bVar, this.startPosition, this.endPosition);
        valueAnimatorOfObject.addUpdateListener(this);
        valueAnimatorOfObject.addListener(new a());
        valueAnimatorOfObject.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, 0.3f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, 0.3f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfObject, objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(500L);
        animatorSet.start();
    }

    public BezierAnimatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setRadius(context);
    }
}
