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
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinCurveAnimatorLayout extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f12482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.core.util.e<c> f12483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.core.util.e<ValueAnimator> f12484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<c> f12485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable[] f12488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Random f12489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12490i;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            FelinCurveAnimatorLayout felinCurveAnimatorLayout = FelinCurveAnimatorLayout.this;
            felinCurveAnimatorLayout.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            felinCurveAnimatorLayout.f12490i = true;
            felinCurveAnimatorLayout.addAnimatorView(true);
        }
    }

    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f12492a;

        public b(c cVar) {
            this.f12492a = cVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            FelinCurveAnimatorLayout felinCurveAnimatorLayout = FelinCurveAnimatorLayout.this;
            ArrayList arrayList = felinCurveAnimatorLayout.f12485d;
            c cVar = this.f12492a;
            arrayList.remove(cVar);
            cVar.f12496c = 0;
            cVar.f12497d = 0;
            cVar.f12499f = 1.0f;
            cVar.f12498e = CommonSearchBar.STROKE_ALPHA_OPAQUE;
            cVar.f12494a = null;
            felinCurveAnimatorLayout.f12483b.a(cVar);
            if (animator instanceof ValueAnimator) {
                animator.removeAllListeners();
                ValueAnimator valueAnimator = (ValueAnimator) animator;
                valueAnimator.removeAllUpdateListeners();
                felinCurveAnimatorLayout.f12484c.a(valueAnimator);
            }
        }
    }

    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ValueAnimator f12494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Drawable f12495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12497d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12498e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f12499f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f12500g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f12501h;
    }

    public static class d extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<FelinCurveAnimatorLayout> f12502a;

        public d(FelinCurveAnimatorLayout felinCurveAnimatorLayout) {
            this.f12502a = new WeakReference<>(felinCurveAnimatorLayout);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            FelinCurveAnimatorLayout felinCurveAnimatorLayout = this.f12502a.get();
            if (felinCurveAnimatorLayout != null && message.what == 1) {
                felinCurveAnimatorLayout.addAnimatorView(true);
            }
        }
    }

    public static class e implements TypeEvaluator<PointF> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public PointF f12503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public PointF f12504b;

        @Override // android.animation.TypeEvaluator
        public final PointF evaluate(float f12, PointF pointF, PointF pointF2) {
            PointF pointF3 = pointF;
            PointF pointF4 = pointF2;
            float f13 = 1.0f - f12;
            PointF pointF5 = new PointF();
            float f14 = f13 * f13 * f13;
            float f15 = pointF3.x * f14;
            float f16 = 3.0f * f13;
            float f17 = f13 * f16 * f12;
            PointF pointF6 = this.f12503a;
            float f18 = (pointF6.x * f17) + f15;
            float f19 = f16 * f12 * f12;
            PointF pointF7 = this.f12504b;
            float f22 = (pointF7.x * f19) + f18;
            float f23 = f12 * f12 * f12;
            pointF5.x = (pointF4.x * f23) + f22;
            pointF5.y = (f23 * pointF4.y) + (f19 * pointF7.y) + (f17 * pointF6.y) + (f14 * pointF3.y);
            return pointF5;
        }
    }

    public class f implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f12505a;

        public f(c cVar) {
            this.f12505a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            PointF pointF = (PointF) valueAnimator.getAnimatedValue();
            int i12 = (int) pointF.x;
            c cVar = this.f12505a;
            cVar.f12496c = i12;
            cVar.f12497d = (int) pointF.y;
            cVar.f12499f = 1.0f - (valueAnimator.getAnimatedFraction() * 0.3f);
            cVar.f12498e = (int) (((double) (1.0f - valueAnimator.getAnimatedFraction())) * 255.0d);
            FelinCurveAnimatorLayout.this.invalidate();
        }
    }

    public FelinCurveAnimatorLayout(Context context) {
        super(context);
        this.f12482a = new d(this);
        this.f12483b = new androidx.core.util.e<>(5);
        this.f12484c = new androidx.core.util.e<>(5);
        this.f12485d = new ArrayList<>(5);
        this.f12489h = new Random();
    }

    private PointF[] getCtrlPointF() {
        PointF pointF = new PointF();
        int i12 = this.f12487f;
        Random random = this.f12489h;
        pointF.x = random.nextInt(i12);
        int i13 = this.f12486e;
        pointF.y = random.nextInt((i13 / 2) - (i13 / 5));
        PointF pointF2 = new PointF();
        float f12 = pointF.x;
        int i14 = this.f12487f;
        if (f12 > i14 / 2) {
            pointF2.x = i14 - f12;
        } else {
            pointF2.x = (i14 / 2) + f12;
        }
        pointF2.y = (this.f12486e / 2) + pointF2.y;
        return new PointF[]{pointF, pointF2};
    }

    public void addAnimatorView(boolean z12) {
        Drawable[] drawableArr = this.f12488g;
        if (drawableArr != null && drawableArr.length > 0 && this.f12487f > 0 && this.f12486e > 0) {
            c cVarAcquire = this.f12483b.acquire();
            Random random = this.f12489h;
            if (cVarAcquire == null) {
                Drawable[] drawableArr2 = this.f12488g;
                Drawable drawable = drawableArr2[random.nextInt(drawableArr2.length)];
                cVarAcquire = new c();
                cVarAcquire.f12495b = drawable;
                cVarAcquire.f12500g = drawable.getIntrinsicWidth();
                cVarAcquire.f12501h = drawable.getIntrinsicHeight();
            } else {
                Drawable[] drawableArr3 = this.f12488g;
                Drawable drawable2 = drawableArr3[random.nextInt(drawableArr3.length)];
                cVarAcquire.f12495b = drawable2;
                cVarAcquire.f12500g = drawable2.getIntrinsicWidth();
                cVarAcquire.f12501h = drawable2.getIntrinsicHeight();
            }
            this.f12485d.add(cVarAcquire);
            cVarAcquire.f12496c = random.nextInt(50) * (random.nextBoolean() ? 1 : -1);
            PointF[] ctrlPointF = getCtrlPointF();
            PointF pointF = ctrlPointF[0];
            PointF pointF2 = ctrlPointF[1];
            e eVar = new e();
            eVar.f12503a = pointF;
            eVar.f12504b = pointF2;
            ValueAnimator valueAnimatorAcquire = this.f12484c.acquire();
            if (valueAnimatorAcquire != null) {
                valueAnimatorAcquire.setObjectValues(new PointF(((this.f12487f - cVarAcquire.f12500g) / 2) + cVarAcquire.f12496c, this.f12486e - cVarAcquire.f12501h), new PointF(random.nextInt(getWidth() / 2), 0.0f));
                valueAnimatorAcquire.setEvaluator(eVar);
            } else {
                valueAnimatorAcquire = ValueAnimator.ofObject(eVar, new PointF(((this.f12487f - cVarAcquire.f12500g) / 2) + cVarAcquire.f12496c, this.f12486e - cVarAcquire.f12501h), new PointF(random.nextInt(getWidth() / 2), 0.0f));
            }
            valueAnimatorAcquire.addUpdateListener(new f(cVarAcquire));
            valueAnimatorAcquire.setDuration(2500L);
            valueAnimatorAcquire.addListener(new b(cVarAcquire));
            cVarAcquire.f12494a = valueAnimatorAcquire;
            valueAnimatorAcquire.start();
        }
        if (z12 && this.f12490i) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            this.f12482a.sendMessageDelayed(messageObtain, 500L);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        for (c cVar : this.f12485d) {
            if (cVar.f12495b != null) {
                canvas.save();
                canvas.translate(cVar.f12496c, cVar.f12497d);
                float f12 = cVar.f12499f;
                canvas.scale(f12, f12);
                cVar.f12495b.setBounds(0, 0, cVar.f12500g, cVar.f12501h);
                cVar.f12495b.setAlpha(cVar.f12498e);
                cVar.f12495b.draw(canvas);
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        super.onMeasure(i12, i13);
        this.f12487f = getMeasuredWidth();
        this.f12486e = getMeasuredHeight();
    }

    public void setAnimatorDrawableIds(int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i12 = 0; i12 < iArr.length; i12++) {
            drawableArr[i12] = getResources().getDrawable(iArr[i12]);
        }
        setAnimatorDrawables(drawableArr);
    }

    public void setAnimatorDrawables(Drawable[] drawableArr) {
        this.f12488g = drawableArr;
    }

    public void startAnimator() {
        if (this.f12487f == 0 || this.f12486e == 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new a());
        } else {
            this.f12490i = true;
            addAnimatorView(true);
        }
    }

    public void stopAnimator() {
        this.f12490i = false;
        ArrayList<c> arrayList = this.f12485d;
        if (!arrayList.isEmpty()) {
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                ValueAnimator valueAnimator = ((c) it.next()).f12494a;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            }
            arrayList.clear();
        }
        this.f12482a.removeMessages(1);
    }

    public FelinCurveAnimatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12482a = new d(this);
        this.f12483b = new androidx.core.util.e<>(5);
        this.f12484c = new androidx.core.util.e<>(5);
        this.f12485d = new ArrayList<>(5);
        this.f12489h = new Random();
    }

    public FelinCurveAnimatorLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f12482a = new d(this);
        this.f12483b = new androidx.core.util.e<>(5);
        this.f12484c = new androidx.core.util.e<>(5);
        this.f12485d = new ArrayList<>(5);
        this.f12489h = new Random();
    }

    @TargetApi(21)
    public FelinCurveAnimatorLayout(Context context, AttributeSet attributeSet, int i12, int i13) {
        super(context, attributeSet, i12, i13);
        this.f12482a = new d(this);
        this.f12483b = new androidx.core.util.e<>(5);
        this.f12484c = new androidx.core.util.e<>(5);
        this.f12485d = new ArrayList<>(5);
        this.f12489h = new Random();
    }
}
