package com.alibaba.felin.motion;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import com.alibaba.fastjson.parser.JSONToken;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinCurveAnimatorLayout extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f10373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.core.util.e<c> f10374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.core.util.e<ValueAnimator> f10375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<c> f10376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable[] f10379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Random f10380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10381i;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            FelinCurveAnimatorLayout felinCurveAnimatorLayout = FelinCurveAnimatorLayout.this;
            felinCurveAnimatorLayout.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            felinCurveAnimatorLayout.f10381i = true;
            felinCurveAnimatorLayout.addAnimatorView(true);
        }
    }

    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f10383a;

        public b(c cVar) {
            this.f10383a = cVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            FelinCurveAnimatorLayout felinCurveAnimatorLayout = FelinCurveAnimatorLayout.this;
            ArrayList arrayList = felinCurveAnimatorLayout.f10376d;
            c cVar = this.f10383a;
            arrayList.remove(cVar);
            cVar.f10387c = 0;
            cVar.f10388d = 0;
            cVar.f10390f = 1.0f;
            cVar.f10389e = 255;
            cVar.f10385a = null;
            felinCurveAnimatorLayout.f10374b.a(cVar);
            if (animator instanceof ValueAnimator) {
                animator.removeAllListeners();
                ValueAnimator valueAnimator = (ValueAnimator) animator;
                valueAnimator.removeAllUpdateListeners();
                felinCurveAnimatorLayout.f10375c.a(valueAnimator);
            }
        }
    }

    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ValueAnimator f10385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Drawable f10386b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10387c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f10388d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f10389e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f10390f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f10391g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f10392h;
    }

    public static class d extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<FelinCurveAnimatorLayout> f10393a;

        public d(FelinCurveAnimatorLayout felinCurveAnimatorLayout) {
            this.f10393a = new WeakReference<>(felinCurveAnimatorLayout);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            FelinCurveAnimatorLayout felinCurveAnimatorLayout = this.f10393a.get();
            if (felinCurveAnimatorLayout != null && message.what == 1) {
                felinCurveAnimatorLayout.addAnimatorView(true);
            }
        }
    }

    public static class e implements TypeEvaluator<PointF> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public PointF f10394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public PointF f10395b;

        @Override // android.animation.TypeEvaluator
        public final PointF evaluate(float f10, PointF pointF, PointF pointF2) {
            PointF pointF3 = pointF;
            PointF pointF4 = pointF2;
            float f11 = 1.0f - f10;
            PointF pointF5 = new PointF();
            float f12 = f11 * f11 * f11;
            float f13 = pointF3.x * f12;
            float f14 = 3.0f * f11;
            float f15 = f11 * f14 * f10;
            PointF pointF6 = this.f10394a;
            float f16 = (pointF6.x * f15) + f13;
            float f17 = f14 * f10 * f10;
            PointF pointF7 = this.f10395b;
            float f18 = (pointF7.x * f17) + f16;
            float f19 = f10 * f10 * f10;
            pointF5.x = (pointF4.x * f19) + f18;
            pointF5.y = (f19 * pointF4.y) + (f17 * pointF7.y) + (f15 * pointF6.y) + (f12 * pointF3.y);
            return pointF5;
        }
    }

    public class f implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f10396a;

        public f(c cVar) {
            this.f10396a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            PointF pointF = (PointF) valueAnimator.getAnimatedValue();
            int i10 = (int) pointF.x;
            c cVar = this.f10396a;
            cVar.f10387c = i10;
            cVar.f10388d = (int) pointF.y;
            cVar.f10390f = 1.0f - (valueAnimator.getAnimatedFraction() * 0.3f);
            cVar.f10389e = (int) (((double) (1.0f - valueAnimator.getAnimatedFraction())) * 255.0d);
            FelinCurveAnimatorLayout.this.invalidate();
        }
    }

    public FelinCurveAnimatorLayout(Context context) {
        super(context);
        this.f10373a = new d(this);
        this.f10374b = new androidx.core.util.e<>(5);
        this.f10375c = new androidx.core.util.e<>(5);
        this.f10376d = new ArrayList<>(5);
        this.f10380h = new Random();
    }

    private PointF[] getCtrlPointF() {
        PointF pointF = new PointF();
        int i10 = this.f10378f;
        Random random = this.f10380h;
        pointF.x = random.nextInt(i10);
        int i11 = this.f10377e;
        pointF.y = random.nextInt((i11 / 2) - (i11 / 5));
        PointF pointF2 = new PointF();
        float f10 = pointF.x;
        int i12 = this.f10378f;
        if (f10 > i12 / 2) {
            pointF2.x = i12 - f10;
        } else {
            pointF2.x = (i12 / 2) + f10;
        }
        pointF2.y = (this.f10377e / 2) + pointF2.y;
        return new PointF[]{pointF, pointF2};
    }

    public void addAnimatorView(boolean z10) {
        Drawable[] drawableArr = this.f10379g;
        if (drawableArr != null && drawableArr.length > 0 && this.f10378f > 0 && this.f10377e > 0) {
            c cVarAcquire = this.f10374b.acquire();
            Random random = this.f10380h;
            if (cVarAcquire == null) {
                Drawable[] drawableArr2 = this.f10379g;
                Drawable drawable = drawableArr2[random.nextInt(drawableArr2.length)];
                cVarAcquire = new c();
                cVarAcquire.f10386b = drawable;
                cVarAcquire.f10391g = drawable.getIntrinsicWidth();
                cVarAcquire.f10392h = drawable.getIntrinsicHeight();
            } else {
                Drawable[] drawableArr3 = this.f10379g;
                Drawable drawable2 = drawableArr3[random.nextInt(drawableArr3.length)];
                cVarAcquire.f10386b = drawable2;
                cVarAcquire.f10391g = drawable2.getIntrinsicWidth();
                cVarAcquire.f10392h = drawable2.getIntrinsicHeight();
            }
            this.f10376d.add(cVarAcquire);
            cVarAcquire.f10387c = random.nextInt(50) * (random.nextBoolean() ? 1 : -1);
            PointF[] ctrlPointF = getCtrlPointF();
            PointF pointF = ctrlPointF[0];
            PointF pointF2 = ctrlPointF[1];
            e eVar = new e();
            eVar.f10394a = pointF;
            eVar.f10395b = pointF2;
            ValueAnimator valueAnimatorAcquire = this.f10375c.acquire();
            if (valueAnimatorAcquire != null) {
                valueAnimatorAcquire.setObjectValues(new PointF(((this.f10378f - cVarAcquire.f10391g) / 2) + cVarAcquire.f10387c, this.f10377e - cVarAcquire.f10392h), new PointF(random.nextInt(getWidth() / 2), 0.0f));
                valueAnimatorAcquire.setEvaluator(eVar);
            } else {
                valueAnimatorAcquire = ValueAnimator.ofObject(eVar, new PointF(((this.f10378f - cVarAcquire.f10391g) / 2) + cVarAcquire.f10387c, this.f10377e - cVarAcquire.f10392h), new PointF(random.nextInt(getWidth() / 2), 0.0f));
            }
            valueAnimatorAcquire.addUpdateListener(new f(cVarAcquire));
            valueAnimatorAcquire.setDuration(2500L);
            valueAnimatorAcquire.addListener(new b(cVarAcquire));
            cVarAcquire.f10385a = valueAnimatorAcquire;
            valueAnimatorAcquire.start();
        }
        if (z10 && this.f10381i) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            this.f10373a.sendMessageDelayed(messageObtain, 500L);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        for (c cVar : this.f10376d) {
            if (cVar.f10386b != null) {
                canvas.save();
                canvas.translate(cVar.f10387c, cVar.f10388d);
                float f10 = cVar.f10390f;
                canvas.scale(f10, f10);
                cVar.f10386b.setBounds(0, 0, cVar.f10391g, cVar.f10392h);
                cVar.f10386b.setAlpha(cVar.f10389e);
                cVar.f10386b.draw(canvas);
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f10378f = getMeasuredWidth();
        this.f10377e = getMeasuredHeight();
    }

    public void setAnimatorDrawableIds(int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            drawableArr[i10] = getResources().getDrawable(iArr[i10]);
        }
        setAnimatorDrawables(drawableArr);
    }

    public void setAnimatorDrawables(Drawable[] drawableArr) {
        this.f10379g = drawableArr;
    }

    public void startAnimator() {
        if (this.f10378f == 0 || this.f10377e == 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new a());
        } else {
            this.f10381i = true;
            addAnimatorView(true);
        }
    }

    public void stopAnimator() {
        this.f10381i = false;
        ArrayList<c> arrayList = this.f10376d;
        if (!arrayList.isEmpty()) {
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                ValueAnimator valueAnimator = ((c) it.next()).f10385a;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            }
            arrayList.clear();
        }
        this.f10373a.removeMessages(1);
    }

    public FelinCurveAnimatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10373a = new d(this);
        this.f10374b = new androidx.core.util.e<>(5);
        this.f10375c = new androidx.core.util.e<>(5);
        this.f10376d = new ArrayList<>(5);
        this.f10380h = new Random();
    }

    public FelinCurveAnimatorLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10373a = new d(this);
        this.f10374b = new androidx.core.util.e<>(5);
        this.f10375c = new androidx.core.util.e<>(5);
        this.f10376d = new ArrayList<>(5);
        this.f10380h = new Random();
    }

    @TargetApi(JSONToken.SET)
    public FelinCurveAnimatorLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f10373a = new d(this);
        this.f10374b = new androidx.core.util.e<>(5);
        this.f10375c = new androidx.core.util.e<>(5);
        this.f10376d = new ArrayList<>(5);
        this.f10380h = new Random();
    }
}
