package dr;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public boolean a(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-346817072")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-346817072", new Object[]{this, gVar})).booleanValue();
        }
        return true;
    }

    @NotNull
    public abstract String b();

    @Nullable
    public abstract Uri c(@NotNull g gVar);

    @Nullable
    public final Uri d(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-847619860")) {
            return (Uri) iSurgeon.surgeon$dispatch("-847619860", new Object[]{this, gVar});
        }
        if (a(gVar)) {
            return c(gVar);
        }
        return null;
    }
}
