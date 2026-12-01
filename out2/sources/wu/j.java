package wu;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final int a(@NotNull String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "470243119")) {
            return ((Integer) iSurgeon.surgeon$dispatch("470243119", new Object[]{str})).intValue();
        }
        kotlin.jvm.internal.i.f(str, "<this>");
        try {
            obj = Result.constructor-impl(Integer.valueOf(Integer.parseInt(str)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            obj = 1;
        }
        return ((Number) obj).intValue();
    }

    @Nullable
    public static final Long b(@NotNull String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-168105090")) {
            return (Long) iSurgeon.surgeon$dispatch("-168105090", new Object[]{str});
        }
        try {
            obj = Result.constructor-impl(Long.valueOf(Long.parseLong(str)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (Long) obj;
    }
}
