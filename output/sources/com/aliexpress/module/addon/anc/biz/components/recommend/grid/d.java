package com.aliexpress.module.addon.anc.biz.components.recommend.grid;

import android.content.res.Resources;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f28121a;

    static {
        ISurgeon iSurgeon = $surgeonFlag;
        f28121a = (InstrumentAPI.support(iSurgeon, "-241354103") ? ((Integer) iSurgeon.surgeon$dispatch("-241354103", new Object[0])).intValue() : Resources.getSystem().getDisplayMetrics().widthPixels) / 750.0f;
    }

    public static float a(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-371488122") ? ((Float) iSurgeon.surgeon$dispatch("-371488122", new Object[]{Float.valueOf(f12)})).floatValue() : f12 / f28121a;
    }

    public static float b(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1676605386") ? ((Float) iSurgeon.surgeon$dispatch("-1676605386", new Object[]{Float.valueOf(f12)})).floatValue() : f12 * f28121a;
    }
}
