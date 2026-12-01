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
    public static final LinearInterpolator f8264a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h2.b f8265b = new h2.b();

    static {
        new h2.a();
        new c();
        new DecelerateInterpolator();
    }

    public static int a(float f12, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "639921597") ? ((Integer) iSurgeon.surgeon$dispatch("639921597", new Object[]{Integer.valueOf(i12), Integer.valueOf(i13), Float.valueOf(f12)})).intValue() : Math.round(f12 * (i13 - i12)) + i12;
    }
}
