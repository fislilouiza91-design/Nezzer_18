package gm;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public static b f53769a;

    @JvmStatic
    @NotNull
    public static final String a(@NotNull String str) {
        String value;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "990575862")) {
            return (String) iSurgeon.surgeon$dispatch("990575862", new Object[]{str});
        }
        b bVar = f53769a;
        return (bVar == null || (value = bVar.getValue(str)) == null) ? "" : value;
    }

    @JvmStatic
    public static final void b(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811200530")) {
            iSurgeon.surgeon$dispatch("811200530", new Object[]{bVar});
        } else {
            f53769a = bVar;
        }
    }
}
