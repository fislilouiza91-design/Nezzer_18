package jq;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.controller.AppController;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @NotNull
    public static final ConcurrentHashMap<Long, c> b = new ConcurrentHashMap<>();

    @Nullable
    public final c a(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "840731888") ? (c) iSurgeon.surgeon$dispatch("840731888", new Object[]{this, Long.valueOf(j)}) : b.get(Long.valueOf(j));
    }

    public final long b(@NotNull AppController appController) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1000983605")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1000983605", new Object[]{this, appController})).longValue();
        }
        long jHashCode = appController.hashCode();
        b.put(Long.valueOf(jHashCode), appController);
        return jHashCode;
    }

    public final void c(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2097359954")) {
            iSurgeon.surgeon$dispatch("2097359954", new Object[]{this, Long.valueOf(j)});
        } else {
            b.remove(Long.valueOf(j));
        }
    }
}
