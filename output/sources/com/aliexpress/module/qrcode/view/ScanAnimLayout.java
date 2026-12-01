package com.aliexpress.module.qrcode.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ScanAnimLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f34890e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ValueAnimator f34892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ImageView f34894d;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "997916635")) {
                iSurgeon.surgeon$dispatch("997916635", new Object[]{this, valueAnimator});
            } else {
                if (valueAnimator.getAnimatedValue() == null) {
                    return;
                }
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ScanAnimLayout scanAnimLayout = ScanAnimLayout.this;
                scanAnimLayout.f34894d.setTranslationY(iIntValue);
                scanAnimLayout.f34894d.setAlpha(ScanAnimLayout.access$100(scanAnimLayout, iIntValue));
            }
        }
    }

    public ScanAnimLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34893c = false;
    }

    public static float access$100(ScanAnimLayout scanAnimLayout, int i12) {
        scanAnimLayout.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1081661259")) {
            return ((Float) iSurgeon.surgeon$dispatch("1081661259", new Object[]{scanAnimLayout, Integer.valueOf(i12)})).floatValue();
        }
        int i13 = scanAnimLayout.f34891a;
        if (i12 <= i13) {
            return (i12 * 1.0f) / i13;
        }
        if (i12 < scanAnimLayout.getHeight() - scanAnimLayout.f34891a) {
            return 1.0f;
        }
        int height = scanAnimLayout.getHeight();
        int i14 = scanAnimLayout.f34891a;
        return 1.0f - (((i12 * 1.0f) - (height - i14)) / i14);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1702365748")) {
            iSurgeon.surgeon$dispatch("-1702365748", new Object[]{this});
        } else {
            if (this.f34893c) {
                return;
            }
            this.f34893c = true;
            postDelayed(new androidx.p003activity.k(this, 2), 200L);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1092854206")) {
            iSurgeon.surgeon$dispatch("1092854206", new Object[]{this});
            return;
        }
        if (this.f34893c) {
            this.f34893c = false;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1008274840")) {
                iSurgeon2.surgeon$dispatch("1008274840", new Object[]{this});
                return;
            }
            ValueAnimator valueAnimator = this.f34892b;
            if (valueAnimator == null) {
                return;
            }
            valueAnimator.end();
            this.f34892b = null;
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-615869298")) {
            iSurgeon.surgeon$dispatch("-615869298", new Object[]{this});
            return;
        }
        if (getHeight() != 0 && this.f34892b == null) {
            if (this.f34894d == null) {
                this.f34894d = (ImageView) getChildAt(0);
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, getHeight() - this.f34894d.getMeasuredHeight());
            this.f34892b = valueAnimatorOfInt;
            valueAnimatorOfInt.addUpdateListener(new a());
            this.f34892b.setDuration(2000L);
            this.f34892b.setRepeatMode(1);
            this.f34892b.setRepeatCount(-1);
            this.f34892b.setStartDelay(1000L);
            this.f34892b.setInterpolator(new LinearInterpolator());
            this.f34892b.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1429040958")) {
            iSurgeon.surgeon$dispatch("-1429040958", new Object[]{this});
        } else {
            super.onAttachedToWindow();
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "171622245")) {
            iSurgeon.surgeon$dispatch("171622245", new Object[]{this});
        } else {
            super.onDetachedFromWindow();
            b();
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "246584168")) {
            iSurgeon.surgeon$dispatch("246584168", new Object[]{this});
        } else {
            super.onFinishTemporaryDetach();
            a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-881429715")) {
            iSurgeon.surgeon$dispatch("-881429715", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        super.onLayout(z12, i12, i13, i14, i15);
        this.f34891a = (int) (((double) getHeight()) * 0.2d);
        if (this.f34893c) {
            if (z12) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1008274840")) {
                    iSurgeon2.surgeon$dispatch("1008274840", new Object[]{this});
                } else {
                    ValueAnimator valueAnimator = this.f34892b;
                    if (valueAnimator != null) {
                        valueAnimator.end();
                        this.f34892b = null;
                    }
                }
            }
            c();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460239429")) {
            iSurgeon.surgeon$dispatch("-1460239429", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            super.onMeasure(i12, i13);
        }
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-906018449")) {
            iSurgeon.surgeon$dispatch("-906018449", new Object[]{this});
        } else {
            super.onStartTemporaryDetach();
            b();
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1684490328")) {
            iSurgeon.surgeon$dispatch("-1684490328", new Object[]{this, view, Integer.valueOf(i12)});
            return;
        }
        super.onVisibilityChanged(view, i12);
        if (i12 == 0) {
            a();
        } else {
            b();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1803907612")) {
            iSurgeon.surgeon$dispatch("1803907612", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        super.onWindowVisibilityChanged(i12);
        if (i12 == 0) {
            a();
        } else {
            b();
        }
    }
}
