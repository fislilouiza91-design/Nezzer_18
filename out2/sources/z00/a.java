package z00;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a(@NotNull String str, int i, @NotNull String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1233123218")) {
            return (String) iSurgeon.surgeon$dispatch("-1233123218", new Object[]{this, str, str2, Integer.valueOf(i), Boolean.valueOf(z)});
        }
        return str + (w.u(str, "?", false) ? "&" : "?") + "lang=" + str2 + "&feedbackV3=true&contextId=" + i + "&dark_mode=" + z;
    }

    @NotNull
    public final Map<String, String> b(@NotNull Map<String, String> map, @NotNull Map<String, String> map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "297815891") ? (Map) iSurgeon.surgeon$dispatch("297815891", new Object[]{this, map, map2}) : i0.m(map2, map);
    }

    public final boolean c(int i, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "185794333")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("185794333", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)})).booleanValue();
        }
        return j != 0 && System.currentTimeMillis() - j < ((long) i) * 86400000;
    }

    public final boolean d(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-596903470")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-596903470", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
        }
        return 1 <= i && i < i2;
    }

    public final boolean e(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1747571863")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1747571863", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
        }
        return i >= 0 && i >= i2;
    }
}
