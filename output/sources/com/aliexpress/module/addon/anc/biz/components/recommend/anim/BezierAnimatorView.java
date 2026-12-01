package com.aliexpress.module.addon.anc.biz.components.recommend.anim;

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
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import com.alibaba.aliexpress.res.widget.rounded.RoundedImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class BezierAnimatorView extends RoundedImageView implements ValueAnimator.AnimatorUpdateListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public AnimatorSet S;
    protected Point endPosition;
    protected Point startPosition;

    public class a extends AnimatorListenerAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1534951724")) {
                iSurgeon.surgeon$dispatch("1534951724", new Object[]{this, animator});
                return;
            }
            super.onAnimationEnd(animator);
            BezierAnimatorView bezierAnimatorView = BezierAnimatorView.this;
            ViewParent parent = bezierAnimatorView.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(bezierAnimatorView);
            }
        }
    }

    public class b implements TypeEvaluator<Point> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Point f28062a;

        @Override // android.animation.TypeEvaluator
        public final Point evaluate(float f12, Point point, Point point2) {
            Point point3 = point;
            Point point4 = point2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-724994528")) {
                return (Point) iSurgeon.surgeon$dispatch("-724994528", new Object[]{this, Float.valueOf(f12), point3, point4});
            }
            float f13 = 1.0f - f12;
            float f14 = f13 * f13;
            float f15 = point3.x * f14;
            float f16 = 2.0f * f12 * f13;
            Point point5 = this.f28062a;
            float f17 = f12 * f12;
            return new Point((int) ((point4.x * f17) + (point5.x * f16) + f15), (int) ((f17 * point4.y) + (f16 * point5.y) + (f14 * point3.y)));
        }
    }

    public BezierAnimatorView(Context context) {
        super(context);
        setRadius(context);
    }

    private void setRadius(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1181686852")) {
            iSurgeon.surgeon$dispatch("1181686852", new Object[]{this, context});
        } else {
            setScaleType(ImageView.ScaleType.FIT_XY);
            setCornerRadius(com.aliexpress.service.utils.a.a(context, 30.0f));
        }
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView
    public void load(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1181220118")) {
            iSurgeon.surgeon$dispatch("1181220118", new Object[]{this, str});
        } else {
            super.load(str);
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-398596950")) {
            iSurgeon.surgeon$dispatch("-398596950", new Object[]{this, valueAnimator});
            return;
        }
        Point point = (Point) valueAnimator.getAnimatedValue();
        setX(point.x);
        setY(point.y);
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2036928903")) {
            iSurgeon.surgeon$dispatch("2036928903", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.S;
        if (animatorSet != null) {
            try {
                animatorSet.removeAllListeners();
                this.S.cancel();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    public void setEndPosition(Point point) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1270883917")) {
            iSurgeon.surgeon$dispatch("-1270883917", new Object[]{this, point});
        } else {
            this.endPosition = point;
        }
    }

    public void setStartPosition(Point point) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "380249356")) {
            iSurgeon.surgeon$dispatch("380249356", new Object[]{this, point});
        } else {
            point.y -= 10;
            this.startPosition = point;
        }
    }

    public void startBeizerAnimation() {
        Point point;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-734925839")) {
            iSurgeon.surgeon$dispatch("-734925839", new Object[]{this});
            return;
        }
        Point point2 = this.startPosition;
        if (point2 == null || (point = this.endPosition) == null) {
            return;
        }
        Point point3 = new Point((point2.x + point.x) / 2, point2.y - com.aliexpress.service.utils.a.a(getContext(), 120.0f));
        b bVar = new b();
        bVar.f28062a = point3;
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(bVar, this.startPosition, this.endPosition);
        valueAnimatorOfObject.addUpdateListener(this);
        valueAnimatorOfObject.addListener(new a());
        valueAnimatorOfObject.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, 0.3f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, 0.3f);
        AnimatorSet animatorSet = this.S;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.S = animatorSet2;
        animatorSet2.playTogether(valueAnimatorOfObject, objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.S.setDuration(500L);
        this.S.start();
    }

    public BezierAnimatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setRadius(context);
    }
}
