package com.alibaba.aliexpress.painter.util;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f10082a = {-3028796, -2106409, -1842209, -1910315, -1187625, -2237218, -2765110, -3356985, -2501679, -724759, -1579806, -2107940};

    public static Drawable a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1447964087") ? (Drawable) iSurgeon.surgeon$dispatch("-1447964087", new Object[0]) : new ColorDrawable(f10082a[new Random().nextInt(12)]);
    }
}
