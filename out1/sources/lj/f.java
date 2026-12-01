package lj;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1757546422")) {
            iSurgeon.surgeon$dispatch("-1757546422", new Object[]{this, str, str2, str3, map});
            return;
        }
        i.f(str, "page");
        i.f(str3, "spm");
        ke.i.E(str, str2, "a1z65.".concat(str3), map);
    }

    public final void b(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "418359300")) {
            iSurgeon.surgeon$dispatch("418359300", new Object[]{this, str, str2, str3, map});
            return;
        }
        i.f(str, "page");
        i.f(str3, "spm");
        ke.i.e(str, str2, "a1z65.".concat(str3), map);
    }

    public final void c(@NotNull com.alibaba.global.verifysdk.base.a aVar, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1013402930")) {
            iSurgeon.surgeon$dispatch("1013402930", new Object[]{this, aVar, str});
        } else {
            ke.i.z(new a(aVar), false, null);
        }
    }

    public final void d(@NotNull com.alibaba.global.verifysdk.base.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-248641790")) {
            iSurgeon.surgeon$dispatch("-248641790", new Object[]{this, aVar});
        } else {
            ke.i.A(new a(aVar), false);
        }
    }

    public final void e(@NotNull com.alibaba.global.verifysdk.base.a aVar, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-962964877")) {
            iSurgeon.surgeon$dispatch("-962964877", new Object[]{this, aVar, str});
        }
    }
}
