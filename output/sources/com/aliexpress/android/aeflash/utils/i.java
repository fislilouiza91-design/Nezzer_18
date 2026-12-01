package com.aliexpress.android.aeflash.utils;

import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final i f17653a = new i();

    @NotNull
    public final <T> Pair<T, Long> a(@NotNull kv1.a<? extends T> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "53705562") ? (Pair) iSurgeon.surgeon$dispatch("53705562", new Object[]{this, aVar}) : new Pair<>(aVar.invoke(), Long.valueOf(c(d())));
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "255757929")) {
            return (String) iSurgeon.surgeon$dispatch("255757929", new Object[]{this});
        }
        String str = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss").format(new Date(System.currentTimeMillis()));
        kotlin.jvm.internal.i.e(str, "SimpleDateFormat(\"yyyy年M…tem.currentTimeMillis()))");
        return str;
    }

    public final long c(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "310288760") ? ((Long) iSurgeon.surgeon$dispatch("310288760", new Object[]{this, Long.valueOf(j12)})).longValue() : d() - j12;
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1601157139") ? ((Long) iSurgeon.surgeon$dispatch("1601157139", new Object[]{this})).longValue() : SystemClock.uptimeMillis();
    }
}
