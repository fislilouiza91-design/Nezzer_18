package com.aliexpress.android.home.base.ui.widget.badgeview;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static int a(Context context, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-117620619") ? ((Integer) iSurgeon.surgeon$dispatch("-117620619", new Object[]{context, Float.valueOf(f12)})).intValue() : (int) ((f12 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int b(float f12, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-991325715") ? ((Integer) iSurgeon.surgeon$dispatch("-991325715", new Object[]{context, Float.valueOf(f12)})).intValue() : (int) ((f12 / context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
