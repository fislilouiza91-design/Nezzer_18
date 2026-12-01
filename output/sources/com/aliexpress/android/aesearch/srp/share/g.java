package com.aliexpress.android.aesearch.srp.share;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g f20219a = new g();

    @NotNull
    public final SearchListGestureAxis a(float f12, float f13, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-981100294")) {
            return (SearchListGestureAxis) iSurgeon.surgeon$dispatch("-981100294", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13), Integer.valueOf(i12)});
        }
        float fAbs = Math.abs(f12);
        float fAbs2 = Math.abs(f13);
        float f14 = i12;
        if (fAbs > f14 || fAbs2 > f14) {
            return fAbs2 > fAbs ? SearchListGestureAxis.VERTICAL : SearchListGestureAxis.HORIZONTAL;
        }
        return SearchListGestureAxis.UNDECIDED;
    }

    @NotNull
    public final SearchListScrollOwner b(float f12, float f13, boolean z12, boolean z13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "422294471")) {
            return (SearchListScrollOwner) iSurgeon.surgeon$dispatch("422294471", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13), Boolean.valueOf(z12), Boolean.valueOf(z13)});
        }
        Float fValueOf = Float.valueOf(f12);
        if (fValueOf.floatValue() == 0.0f) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            f13 = fValueOf.floatValue();
        }
        if (f13 <= 0.0f) {
            z12 = z13;
        }
        return z12 ? SearchListScrollOwner.CHILD : SearchListScrollOwner.PARENT;
    }
}
