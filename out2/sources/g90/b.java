package g90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Result;
import kotlin.g;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @Nullable
    public final String a() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "785867483")) {
            return (String) iSurgeon.surgeon$dispatch("785867483", new Object[]{this});
        }
        try {
            String strN = ib0.a.c().n("outside_original_url", InitSecurityBridge.BLANK_STRING);
            if (strN == null || w.E(strN)) {
                strN = null;
            }
            obj = Result.constructor-impl(strN);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }
}
