package gd1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final void a(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-870405906")) {
            iSurgeon.surgeon$dispatch("-870405906", new Object[]{str, str2, str3, map});
            return;
        }
        i.f(map, "kvMap");
        if (str == null || str2 == null) {
            return;
        }
        ke.i.E(str, str2, str3, map);
    }

    public static final void b(@Nullable String str, @Nullable String str2, @NotNull String str3, @NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1474871621")) {
            iSurgeon.surgeon$dispatch("1474871621", new Object[]{str, str2, str3, map});
            return;
        }
        i.f(map, "kvMap");
        if (str == null || str2 == null) {
            return;
        }
        ke.i.e(str, str2, str3, map);
    }
}
