package sf;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.config.IAppConfig;
import com.aliexpress.service.utils.l;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final void a(@NotNull String tag, @Nullable String str) {
        IAppConfig iAppConfigA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "708625970")) {
            iSurgeon.surgeon$dispatch("708625970", new Object[]{tag, str});
            return;
        }
        kotlin.jvm.internal.i.f(tag, "tag");
        y51.c cVarB = y51.c.b();
        if (cVarB == null || (iAppConfigA = cVarB.a()) == null || !iAppConfigA.isDebug() || str == null) {
            return;
        }
        l.a(tag, str, new Object[0]);
    }

    @JvmStatic
    public static final void b(@NotNull String tag, @Nullable String str) {
        IAppConfig iAppConfigA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2124761327")) {
            iSurgeon.surgeon$dispatch("-2124761327", new Object[]{tag, str});
            return;
        }
        kotlin.jvm.internal.i.f(tag, "tag");
        y51.c cVarB = y51.c.b();
        if (cVarB == null || (iAppConfigA = cVarB.a()) == null || !iAppConfigA.isDebug() || str == null) {
            return;
        }
        l.c(tag, str, new Object[0]);
        kotlin.jvm.internal.i.l(kotlin.l.f58020a, str);
    }
}
