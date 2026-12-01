package com.aliexpress.service.nav;

import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f39259a = !a();

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1586905464")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1586905464", new Object[0])).booleanValue();
        }
        return Build.MODEL.toLowerCase().contains("pixel") || Build.VERSION.SDK_INT == 34;
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "548100762") ? ((Boolean) iSurgeon.surgeon$dispatch("548100762", new Object[0])).booleanValue() : f39259a;
    }

    public static void c(boolean z12) {
        boolean z13 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1000993004")) {
            iSurgeon.surgeon$dispatch("1000993004", new Object[]{Boolean.valueOf(z12)});
            return;
        }
        if (z12 && !a()) {
            z13 = true;
        }
        f39259a = z13;
    }
}
