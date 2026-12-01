package s70;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import kotlin.jvm.internal.Lambda;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Lambda c;

    public e(@NotNull l<? super AHERuntimeContext, kotlin.l> lVar) {
        this.c = (Lambda) lVar;
    }

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "480195065")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("480195065", new Object[]{this, cVar});
        }
        this.c.invoke(cVar != null ? (AHERuntimeContext) cVar.e("runtimeContext") : null);
        return EventStatus.SUCCESS;
    }
}
