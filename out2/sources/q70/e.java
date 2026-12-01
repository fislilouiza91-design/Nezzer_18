package q70;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    public e(@NotNull String str) {
        this.a = str;
    }

    public static /* synthetic */ String c(e eVar, String str, int i) {
        if ((i & 1) != 0) {
            str = eVar.a;
        }
        return eVar.b(str, false);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "942233557") ? (String) iSurgeon.surgeon$dispatch("942233557", new Object[]{this}) : this.a;
    }

    @Nullable
    public final String b(@Nullable String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1817835305") ? (String) iSurgeon.surgeon$dispatch("-1817835305", new Object[]{this, str, Boolean.valueOf(z)}) : str;
    }
}
