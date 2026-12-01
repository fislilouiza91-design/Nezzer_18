package i40;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.order.ui.l;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-582599617")) {
            iSurgeon.surgeon$dispatch("-582599617", new Object[]{aVar});
        } else {
            i.f(aVar, "$timer");
            c.c.remove(aVar);
        }
    }

    public static void b(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "510938070")) {
            iSurgeon.surgeon$dispatch("510938070", new Object[]{aVar});
            return;
        }
        i.f(aVar, "$timer");
        BaseConfigItem baseConfigItemB = aVar.b();
        c cVar = c.a;
        i.e(baseConfigItemB, "popConfig");
        if (c.c(baseConfigItemB, aVar)) {
            cVar.d();
            cVar.i(baseConfigItemB);
            c.c.remove(aVar);
        }
        if (cVar.f(Integer.valueOf(baseConfigItemB.times), baseConfigItemB.uuid)) {
            return;
        }
        aVar.h();
        c.c.remove(aVar);
    }

    public final void c(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-154577307")) {
            iSurgeon.surgeon$dispatch("-154577307", new Object[]{this, aVar});
        } else {
            i.f(aVar, "timer");
            c.e.post(new com.lazada.msg.ui.view.guide.b(aVar, 1));
        }
    }

    public final void d(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1968434033")) {
            iSurgeon.surgeon$dispatch("-1968434033", new Object[]{this, aVar});
        } else {
            i.f(aVar, "timer");
            c.e.post(new l(aVar, 3));
        }
    }

    public final void e(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-592874871")) {
            iSurgeon.surgeon$dispatch("-592874871", new Object[]{this, aVar});
        } else {
            i.f(aVar, "timer");
        }
    }
}
