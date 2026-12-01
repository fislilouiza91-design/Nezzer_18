package g60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIProductDetailFragment$initUltronEventRegistrar$6 c;

    public g(@NotNull AIProductDetailFragment$initUltronEventRegistrar$6 aIProductDetailFragment$initUltronEventRegistrar$6) {
        this.c = aIProductDetailFragment$initUltronEventRegistrar$6;
    }

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-726047965")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("-726047965", new Object[]{this, cVar});
        }
        invoke("from_detail");
        return EventStatus.SUCCESS;
    }
}
