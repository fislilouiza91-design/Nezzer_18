package com.ahe.android.hybridengine.widget.viewpager.tab.view;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import h2.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f6161a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h2.b f6162b = new h2.b();

    static {
        new h2.a();
        new c();
        new DecelerateInterpolator();
    }

    public static int a(float f10, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "639921597") ? ((Integer) iSurgeon.surgeon$dispatch("639921597", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), Float.valueOf(f10)})).intValue() : Math.round(f10 * (i11 - i10)) + i10;
    }
}
