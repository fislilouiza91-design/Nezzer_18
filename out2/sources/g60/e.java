package g60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$12;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIProductDetailFragment$initUltronEventRegistrar$12 c;

    public e(@NotNull AIProductDetailFragment$initUltronEventRegistrar$12 aIProductDetailFragment$initUltronEventRegistrar$12) {
        this.c = aIProductDetailFragment$initUltronEventRegistrar$12;
    }

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        IDMComponent iDMComponentA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "114188104")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("114188104", new Object[]{this, cVar});
        }
        invoke((cVar == null || (iDMComponentA = cVar.a()) == null) ? null : iDMComponentA.getFields());
        return EventStatus.SUCCESS;
    }
}
