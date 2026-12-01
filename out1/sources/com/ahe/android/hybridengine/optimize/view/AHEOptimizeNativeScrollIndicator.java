package com.ahe.android.hybridengine.optimize.view;

import android.content.Context;
import com.ahe.android.hybridengine.view.AHENativeScrollerIndicator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEOptimizeNativeScrollIndicator extends AHENativeScrollerIndicator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final double DEFAULT_INDICATOR_RATIO = 0.5d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f5299h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5300i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f5301j;

    public AHEOptimizeNativeScrollIndicator(Context context) {
        super(context);
        this.f5299h = 0.5d;
        this.f5300i = true;
        this.f5301j = a.p(com.aidc.immortal.a.f6247a);
    }

    @Override // android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-205963371")) {
            iSurgeon.surgeon$dispatch("-205963371", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f5300i) {
            refreshScrollIndicator(0.0d);
            setRadii((float) (((double) getMeasuredHeight()) * 0.5d));
            this.f5300i = false;
        }
    }

    public void refreshScrollIndicator(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-58108803")) {
            iSurgeon.surgeon$dispatch("-58108803", new Object[]{this, Double.valueOf(d10)});
            return;
        }
        if (this.f5301j) {
            d10 = 1.0d - Math.abs(d10);
        }
        super.refreshScrollIndicator(d10, this.f5299h, getMeasuredWidth(), getMeasuredHeight());
    }

    public void setIndicatorRatio(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "302578010")) {
            iSurgeon.surgeon$dispatch("302578010", new Object[]{this, Double.valueOf(d10)});
        } else {
            this.f5299h = d10;
        }
    }
}
