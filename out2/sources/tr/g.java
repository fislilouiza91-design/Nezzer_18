package tr;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Runnable a;

    public g(@NotNull Runnable runnable) {
        this.a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1385098575")) {
            iSurgeon.surgeon$dispatch("-1385098575", new Object[]{this});
            return;
        }
        try {
            this.a.run();
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.adc.utils.d.h("AdcImagePerformance error: " + th2);
        }
    }
}
