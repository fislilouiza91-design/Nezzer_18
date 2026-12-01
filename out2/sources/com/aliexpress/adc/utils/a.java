package com.aliexpress.adc.utils;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @NotNull
    public static final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1591586447")) {
            return (String) iSurgeon.surgeon$dispatch("-1591586447", new Object[0]);
        }
        return "document.documentElement.style.setProperty('--is-dark-mode', '" + b() + "');";
    }

    @JvmStatic
    @NotNull
    public static final String b() {
        String str = "0";
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "803020336")) {
            return (String) iSurgeon.surgeon$dispatch("803020336", new Object[0]);
        }
        try {
            str = dh0.f.d() ? "1" : "0";
            Result.constructor-impl(kotlin.l.a);
            return str;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return str;
        }
    }
}
