package com.alibaba.global.payment.ui.utils;

import android.content.Context;
import android.widget.Toast;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1483041747")) {
            iSurgeon.surgeon$dispatch("1483041747", new Object[]{context, str, 0});
        } else if (context != null) {
            Toast.makeText(context, str, 0).show();
        }
    }

    public static void b(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2103488506")) {
            iSurgeon.surgeon$dispatch("-2103488506", new Object[]{context, str});
        } else {
            a(context, str);
        }
    }
}
