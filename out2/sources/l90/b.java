package l90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final HashMap<String, String> a = new HashMap<>();

    @Nullable
    public String b;

    @NotNull
    public final HashMap<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1708107085") ? (HashMap) iSurgeon.surgeon$dispatch("1708107085", new Object[]{this}) : this.a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-742081492") ? (String) iSurgeon.surgeon$dispatch("-742081492", new Object[]{this}) : this.b;
    }

    public final void c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1593482802")) {
            iSurgeon.surgeon$dispatch("1593482802", new Object[]{this, str});
        } else {
            this.b = str;
        }
    }
}
