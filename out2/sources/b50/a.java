package b50;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventMode;
import me0.b;
import me0.c;
import org.jetbrains.annotations.Nullable;
import vm.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@Nullable c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1602430918")) {
            iSurgeon.surgeon$dispatch("1602430918", new Object[]{this, cVar});
            return;
        }
        xm.a aVar = new xm.a();
        aVar.b = cVar;
        aVar.a = cVar.d();
        e.a().e(aVar, EventMode.BROADCAST);
    }
}
