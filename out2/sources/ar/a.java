package ar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.c;
import com.aliexpress.adc.manifest.model.SandboxResourceConfigModel;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String a;

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "780987956") ? (String) iSurgeon.surgeon$dispatch("780987956", new Object[]{this}) : this.a;
    }

    public final void b(@NotNull String str, @NotNull SandboxResourceConfigModel sandboxResourceConfigModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "727867139")) {
            iSurgeon.surgeon$dispatch("727867139", new Object[]{this, str, sandboxResourceConfigModel});
            return;
        }
        i.f(str, "solution");
        i.f(sandboxResourceConfigModel, "sandboxConfig");
        try {
            if (i.a(sandboxResourceConfigModel.enable, Boolean.TRUE)) {
                if (c.d.u(str)) {
                    this.a = sandboxResourceConfigModel.namespace;
                }
                Result.constructor-impl(l.a);
            }
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
