package g60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIProductDetailFragment$initUltronEventRegistrar$1 c;

    public h(@NotNull AIProductDetailFragment$initUltronEventRegistrar$1 aIProductDetailFragment$initUltronEventRegistrar$1) {
        this.c = aIProductDetailFragment$initUltronEventRegistrar$1;
    }

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "219158943")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("219158943", new Object[]{this, cVar});
        }
        invoke();
        return EventStatus.SUCCESS;
    }
}
