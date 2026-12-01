package com.aliexpress.android.aeaicart.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f17215b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final o f17214a = new o();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static JSONObject f17216c = new JSONObject();

    @NotNull
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1975739205") ? (JSONObject) iSurgeon.surgeon$dispatch("1975739205", new Object[]{this}) : f17216c;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "71415645") ? ((Integer) iSurgeon.surgeon$dispatch("71415645", new Object[]{this})).intValue() : f17215b;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1368531407")) {
            iSurgeon.surgeon$dispatch("-1368531407", new Object[]{this});
        } else {
            d(0);
            f17216c = new JSONObject();
        }
    }

    public final void d(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "868381157")) {
            iSurgeon.surgeon$dispatch("868381157", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (i12 == 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1676298244")) {
                iSurgeon2.surgeon$dispatch("1676298244", new Object[]{this});
            } else {
                f17216c = new JSONObject();
            }
        }
        f17215b = i12;
    }
}
