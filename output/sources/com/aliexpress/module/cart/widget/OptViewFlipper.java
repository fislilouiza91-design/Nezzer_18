package com.aliexpress.module.cart.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.IntRange;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class OptViewFlipper extends OptViewAnimator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f29641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f29643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f29645f;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-483790545")) {
                iSurgeon.surgeon$dispatch("-483790545", new Object[]{this});
                return;
            }
            OptViewFlipper optViewFlipper = OptViewFlipper.this;
            if (optViewFlipper.f29642c) {
                optViewFlipper.showNext();
                optViewFlipper.postDelayed(optViewFlipper.f29645f, optViewFlipper.f29640a);
            }
        }
    }

    public OptViewFlipper(Context context) {
        super(context);
        this.f29640a = 3000;
        this.f29641b = false;
        this.f29642c = false;
        this.f29643d = false;
        this.f29644e = false;
        this.f29645f = new a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "642535255")) {
            iSurgeon.surgeon$dispatch("642535255", new Object[]{this});
        } else {
            b(true);
        }
    }

    public final void b(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1556197795")) {
            iSurgeon.surgeon$dispatch("-1556197795", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        boolean z13 = this.f29644e && this.f29643d;
        if (z13 != this.f29642c) {
            a aVar = this.f29645f;
            if (z13) {
                showOnly(this.mWhichChild);
                postDelayed(aVar, this.f29640a);
            } else {
                removeCallbacks(aVar);
            }
            this.f29642c = z13;
        }
    }

    @Override // com.aliexpress.module.cart.widget.OptViewAnimator, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1903199496") ? (CharSequence) iSurgeon.surgeon$dispatch("-1903199496", new Object[]{this}) : OptViewFlipper.class.getName();
    }

    @IntRange(from = 0)
    public int getFlipInterval() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-246310408") ? ((Integer) iSurgeon.surgeon$dispatch("-246310408", new Object[]{this})).intValue() : this.f29640a;
    }

    public boolean isAutoStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1384655032") ? ((Boolean) iSurgeon.surgeon$dispatch("-1384655032", new Object[]{this})).booleanValue() : this.f29641b;
    }

    public boolean isFlipping() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1420688088") ? ((Boolean) iSurgeon.surgeon$dispatch("1420688088", new Object[]{this})).booleanValue() : this.f29643d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "761153359")) {
            iSurgeon.surgeon$dispatch("761153359", new Object[]{this});
            return;
        }
        super.onAttachedToWindow();
        if (this.f29641b) {
            startFlipping();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "414385842")) {
            iSurgeon.surgeon$dispatch("414385842", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        this.f29644e = false;
        a();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2085860439")) {
            iSurgeon.surgeon$dispatch("-2085860439", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        super.onWindowVisibilityChanged(i12);
        this.f29644e = i12 == 0;
        b(false);
    }

    public void setAutoStart(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1605651336")) {
            iSurgeon.surgeon$dispatch("1605651336", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f29641b = z12;
        }
    }

    public void setFlipInterval(@IntRange(from = 0) int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-589386070")) {
            iSurgeon.surgeon$dispatch("-589386070", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f29640a = i12;
        }
    }

    public void startFlipping() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "164479564")) {
            iSurgeon.surgeon$dispatch("164479564", new Object[]{this});
        } else {
            this.f29643d = true;
            a();
        }
    }

    public void stopFlipping() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1520943364")) {
            iSurgeon.surgeon$dispatch("-1520943364", new Object[]{this});
        } else {
            this.f29643d = false;
            a();
        }
    }

    public OptViewFlipper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29640a = 3000;
        this.f29641b = false;
        this.f29642c = false;
        this.f29643d = false;
        this.f29644e = false;
        this.f29645f = new a();
    }
}
