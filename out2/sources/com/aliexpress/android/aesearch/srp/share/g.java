package com.aliexpress.android.aesearch.srp.share;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final g a = new g();

    @NotNull
    public final SearchListGestureAxis a(float f, float f2, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-981100294")) {
            return (SearchListGestureAxis) iSurgeon.surgeon$dispatch("-981100294", new Object[]{this, Float.valueOf(f), Float.valueOf(f2), Integer.valueOf(i)});
        }
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        float f3 = i;
        if (fAbs > f3 || fAbs2 > f3) {
            return fAbs2 > fAbs ? SearchListGestureAxis.VERTICAL : SearchListGestureAxis.HORIZONTAL;
        }
        return SearchListGestureAxis.UNDECIDED;
    }

    @NotNull
    public final SearchListScrollOwner b(float f, float f2, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "422294471")) {
            return (SearchListScrollOwner) iSurgeon.surgeon$dispatch("422294471", new Object[]{this, Float.valueOf(f), Float.valueOf(f2), Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        Float fValueOf = Float.valueOf(f);
        if (fValueOf.floatValue() == CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            f2 = fValueOf.floatValue();
        }
        if (f2 <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
            z = z2;
        }
        return z ? SearchListScrollOwner.CHILD : SearchListScrollOwner.PARENT;
    }
}
