package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final n a = new n();

    public final boolean a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-612950513") ? ((Boolean) iSurgeon.surgeon$dispatch("-612950513", new Object[]{this, str})).booleanValue() : t.m(str, "US", true);
    }

    @NotNull
    public final String b(@Nullable String str, @NotNull String str2, @NotNull String str3, boolean z) {
        boolean z2 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1404874783")) {
            return (String) iSurgeon.surgeon$dispatch("-1404874783", new Object[]{this, str, Boolean.valueOf(z), str2, str3});
        }
        kotlin.jvm.internal.i.f(str2, "payText");
        kotlin.jvm.internal.i.f(str3, "placeOrderText");
        if (str != null && !w.E(str)) {
            z2 = false;
        }
        return (z2 || z) ? str3 : str2;
    }
}
