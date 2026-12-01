package hw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1728255196")) {
            return (String) iSurgeon.surgeon$dispatch("1728255196", new Object[]{this});
        }
        try {
            return x40.f.d.g("home_search_bar_data", null);
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[SearchBarSp] read failed: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                System.out.println((Object) sb.toString());
            }
            return null;
        }
    }

    public final void b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-156341957")) {
            iSurgeon.surgeon$dispatch("-156341957", new Object[]{this, str});
            return;
        }
        i.f(str, "payload");
        try {
            x40.f.d.o("home_search_bar_data", str);
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[SearchBarSp] write failed: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                System.out.println((Object) sb.toString());
            }
        }
    }
}
