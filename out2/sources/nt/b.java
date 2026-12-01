package nt;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    public final void a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1580339025")) {
            iSurgeon.surgeon$dispatch("1580339025", new Object[]{this, InitSecurityBridge.BLANK_STRING, str});
        } else {
            i.f(str, "msg");
            ke.i.u("ADC_NORMAL_ERROR", i0.g(new Pair[]{new Pair("pageName", InitSecurityBridge.BLANK_STRING), new Pair("msg", str)}));
        }
    }

    public final void b(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1808254542")) {
            iSurgeon.surgeon$dispatch("1808254542", new Object[]{this, str, str2});
            return;
        }
        i.f(str, "pageName");
        i.f(str2, "msg");
        ke.i.u("ADC_SP_ERROR", i0.g(new Pair[]{new Pair("pageName", str), new Pair("shipTo", tg0.e.q().g()), new Pair("msg", str2)}));
    }
}
