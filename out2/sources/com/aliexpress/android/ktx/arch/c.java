package com.aliexpress.android.ktx.arch;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final void a(@NotNull e0 e0Var, @NotNull l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-127906341")) {
        } else {
            i.g(lVar, "body");
            u0.b(e0Var, new b(lVar));
        }
    }

    @NotNull
    public static final LiveData b(@NotNull e0 e0Var, @NotNull l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1824196217") ? (LiveData) iSurgeon.surgeon$dispatch("-1824196217", new Object[]{e0Var, lVar}) : u0.c(e0Var, new b(lVar));
    }
}
