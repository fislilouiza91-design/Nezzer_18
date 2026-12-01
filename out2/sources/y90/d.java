package y90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    public static void a() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-118840185")) {
            iSurgeon.surgeon$dispatch("-118840185", new Object[0]);
            return;
        }
        try {
            a.a.a(com.aidc.immortal.a.a);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-431499094")) {
            iSurgeon.surgeon$dispatch("-431499094", new Object[]{this});
            return;
        }
        Thread thread = new Thread(new com.aliexpress.app.util.a(1));
        thread.setPriority(10);
        thread.setName("high_priority_sp");
        thread.start();
    }
}
