package g60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$2;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIProductDetailFragment$initUltronEventRegistrar$2 c;

    public l(@NotNull AIProductDetailFragment$initUltronEventRegistrar$2 aIProductDetailFragment$initUltronEventRegistrar$2) {
        this.c = aIProductDetailFragment$initUltronEventRegistrar$2;
    }

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "769000057")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("769000057", new Object[]{this, cVar});
        }
        if (cVar == null) {
            return EventStatus.FAIL;
        }
        try {
            Boolean bool = (Boolean) this.c.invoke();
            bool.getClass();
            obj = Result.constructor-impl(bool);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool2;
        }
        return ((Boolean) obj).booleanValue() ? EventStatus.SUCCESS : EventStatus.FAIL;
    }
}
