package xg;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final void a(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1350231359")) {
            iSurgeon.surgeon$dispatch("1350231359", new Object[]{str, str2});
        } else {
            i.f(str2, "msg");
            sf.a.a("FullScreenLogUtil::->".concat(str), str2);
        }
    }

    @JvmStatic
    public static final void b(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1483155938")) {
            iSurgeon.surgeon$dispatch("-1483155938", new Object[]{str, str2});
        } else {
            i.f(str2, "msg");
            sf.a.b("FullScreenLogUtil::->".concat(str), str2);
        }
    }
}
