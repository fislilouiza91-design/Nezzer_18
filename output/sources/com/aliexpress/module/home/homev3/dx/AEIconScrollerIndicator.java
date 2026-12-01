package com.aliexpress.module.home.homev3.dx;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AEIconScrollerIndicator extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IndicatorView f31295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IndicatorView f31296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f31297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f31298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31299e;

    public AEIconScrollerIndicator(Context context) {
        super(context);
    }

    public final void a(Context context, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1314094744")) {
            iSurgeon.surgeon$dispatch("-1314094744", new Object[]{this, context, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        setOrientation(0);
        if (this.f31295a == null) {
            IndicatorView indicatorView = new IndicatorView(context);
            this.f31295a = indicatorView;
            indicatorView.setLayoutParams(new FrameLayout.LayoutParams(i13, i13));
            addView(this.f31295a);
        }
        if (this.f31297c == null) {
            View view = new View(context);
            this.f31297c = view;
            view.setLayoutParams(new FrameLayout.LayoutParams(i13, i13));
            addView(this.f31297c);
        }
        if (this.f31296b == null) {
            IndicatorView indicatorView2 = new IndicatorView(context);
            this.f31296b = indicatorView2;
            indicatorView2.setLayoutParams(new FrameLayout.LayoutParams((int) (((double) i12) * 0.6d), i13));
            addView(this.f31296b);
        }
    }

    public final void b(int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "211587584")) {
            iSurgeon.surgeon$dispatch("211587584", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        this.f31295a.setRadius(this.f31298d);
        this.f31295a.setScrollBarThumbColor(this.f31299e);
        this.f31295a.refreshScrollIndicator(i12, i13, i14, i15);
    }

    public final void c(int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1654236112")) {
            iSurgeon.surgeon$dispatch("-1654236112", new Object[]{this, 0, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        this.f31296b.setRadius(this.f31298d);
        this.f31296b.setScrollBarThumbColor(this.f31299e);
        this.f31296b.refreshScrollIndicator(0, i12, i13, i14);
    }

    public void refreshScrollIndicator(Context context, double d12, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-532897505")) {
            iSurgeon.surgeon$dispatch("-532897505", new Object[]{this, context, Double.valueOf(d12), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        try {
            if (this.f31295a != null && this.f31296b != null) {
                double dMax = Math.max(Math.min(d12, 1.0d), 0.0d);
                int i14 = (int) (((double) i13) * dMax);
                if (this.f31295a != null) {
                    b(i14, i13, i13, i13);
                }
                int i15 = (int) (((double) i12) * 0.6d);
                int i16 = (int) (((double) i15) * dMax);
                if (this.f31296b != null) {
                    c(i16, i15, i13);
                    return;
                }
                return;
            }
            a(context, i12, i13);
        } catch (Exception e12) {
            q40.b.f66208a.a("AEIconScrollerIndicator", "errorMsg", e12.getMessage());
            l.a("AEIconScrollerIndicator", e12.getMessage(), new Object[0]);
        }
    }

    public void setRadius(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "895215770")) {
            iSurgeon.surgeon$dispatch("895215770", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.f31298d = f12;
        }
    }

    public void setScrollBarThumbColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1726267268")) {
            iSurgeon.surgeon$dispatch("1726267268", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f31299e = i12;
        }
    }
}
