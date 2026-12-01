package g60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$8;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIProductDetailFragment$initUltronEventRegistrar$8 c;

    public n(@NotNull AIProductDetailFragment$initUltronEventRegistrar$8 aIProductDetailFragment$initUltronEventRegistrar$8) {
        this.c = aIProductDetailFragment$initUltronEventRegistrar$8;
    }

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "722254383")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("722254383", new Object[]{this, cVar});
        }
        this.c.invoke();
        return EventStatus.SUCCESS;
    }
}
