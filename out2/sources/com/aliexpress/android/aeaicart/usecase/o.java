package com.aliexpress.android.aeaicart.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static int b;

    @NotNull
    public static final o a = new o();

    @NotNull
    public static JSONObject c = new JSONObject();

    @NotNull
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1975739205") ? (JSONObject) iSurgeon.surgeon$dispatch("1975739205", new Object[]{this}) : c;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "71415645") ? ((Integer) iSurgeon.surgeon$dispatch("71415645", new Object[]{this})).intValue() : b;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1368531407")) {
            iSurgeon.surgeon$dispatch("-1368531407", new Object[]{this});
        } else {
            d(0);
            c = new JSONObject();
        }
    }

    public final void d(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "868381157")) {
            iSurgeon.surgeon$dispatch("868381157", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (i == 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1676298244")) {
                iSurgeon2.surgeon$dispatch("1676298244", new Object[]{this});
            } else {
                c = new JSONObject();
            }
        }
        b = i;
    }
}
