package da0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.utils.u;
import dh0.o;
import dh0.p;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    public static void a(BaseInitApplication baseInitApplication) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1851978204")) {
            iSurgeon.surgeon$dispatch("1851978204", new Object[]{baseInitApplication});
        } else {
            new a().a(baseInitApplication);
        }
    }

    public final void b(@NotNull BaseInitApplication baseInitApplication) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1700229119")) {
            iSurgeon.surgeon$dispatch("-1700229119", new Object[]{this, baseInitApplication});
            return;
        }
        i.f(baseInitApplication, "context");
        if (p.e() && u.a(baseInitApplication)) {
            o.b.b(new com.alibaba.aliexpress.android.search.core.ahe.holder.o(baseInitApplication, 6));
        }
    }
}
