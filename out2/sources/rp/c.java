package rp;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a = true;

    public final void a(@NotNull String str, @NotNull StringBuilder sb) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1244870543")) {
            iSurgeon.surgeon$dispatch("-1244870543", new Object[]{this, sb, str});
            return;
        }
        sb.append(";reportPerformanceData('" + str + "');");
    }

    public abstract boolean b();

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-621137483")) {
            iSurgeon.surgeon$dispatch("-621137483", new Object[]{this, Boolean.FALSE});
        } else {
            this.a = false;
        }
    }

    public final void d(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-711265114")) {
            iSurgeon.surgeon$dispatch("-711265114", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "msg");
        if (this.a) {
            com.aliexpress.adc.utils.d.A(str);
        }
    }

    @Nullable
    public abstract h e(@NotNull com.aliexpress.adc.cache.upr.config.b bVar, @NotNull com.aliexpress.adc.cache.upr.config.c cVar, @Nullable e eVar);

    @Nullable
    public final h f(@NotNull com.aliexpress.adc.cache.upr.config.b bVar, @NotNull com.aliexpress.adc.cache.upr.config.c cVar, @Nullable e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-829784135")) {
            return (h) iSurgeon.surgeon$dispatch("-829784135", new Object[]{this, bVar, cVar, eVar});
        }
        kotlin.jvm.internal.i.f(cVar, "requestPage");
        if (b()) {
            return e(bVar, cVar, eVar);
        }
        return null;
    }
}
