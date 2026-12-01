package t70;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();

    @NotNull
    public static final LinkedHashMap b = new LinkedHashMap();

    @Nullable
    public final Boolean a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-828116363")) {
            return (Boolean) iSurgeon.surgeon$dispatch("-828116363", new Object[]{this, str});
        }
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                return (Boolean) b.remove(str);
            }
        }
        return null;
    }

    public final void b(@Nullable String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "733153071")) {
            iSurgeon.surgeon$dispatch("733153071", new Object[]{this, str, Boolean.valueOf(z)});
            return;
        }
        if (str.length() <= 0) {
            str = null;
        }
        if (str == null) {
            return;
        }
        b.put(str, Boolean.valueOf(z));
    }
}
