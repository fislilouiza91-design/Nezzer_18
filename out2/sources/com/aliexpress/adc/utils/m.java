package com.aliexpress.adc.utils;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final m a = new m();

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-756204752")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-756204752", new Object[]{this})).intValue();
        }
        try {
            kr.a aVarG = ir.c.a().g();
            if (aVarG != null) {
                return aVarG.getDeviceLevel();
            }
            return 0;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return 0;
        }
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "889918818")) {
            return ((Integer) iSurgeon.surgeon$dispatch("889918818", new Object[]{this})).intValue();
        }
        try {
            kr.a aVarG = ir.c.a().g();
            if (aVarG != null) {
                return aVarG.getDeviceScore();
            }
            return 0;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return 0;
        }
    }

    public final boolean c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1760370514")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1760370514", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        return b() < i;
    }
}
