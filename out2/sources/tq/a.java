package tq;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1872246173") ? ((Boolean) iSurgeon.surgeon$dispatch("1872246173", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("adcPlayerDegrade", false);
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "90634424") ? ((Integer) iSurgeon.surgeon$dispatch("90634424", new Object[]{this})).intValue() : AdcConfigManager.a.f(4, "adcPlayerCount");
    }
}
