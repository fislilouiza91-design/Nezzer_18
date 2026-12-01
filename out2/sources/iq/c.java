package iq;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public static b a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1662006077")) {
            return (b) iSurgeon.surgeon$dispatch("-1662006077", new Object[0]);
        }
        b bVarP = ir.c.a().p();
        return bVarP != null ? bVarP : a.c();
    }

    public static <T> Future<T> b(Callable<T> callable) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2138946100") ? (Future) iSurgeon.surgeon$dispatch("-2138946100", new Object[]{callable}) : a().a(callable);
    }

    public static void c(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1434488689")) {
        } else {
            a().b(runnable);
        }
    }
}
