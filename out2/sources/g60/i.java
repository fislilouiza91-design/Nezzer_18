package g60;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$11;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIProductDetailFragment$initUltronEventRegistrar$11 c;

    public i(@NotNull AIProductDetailFragment$initUltronEventRegistrar$11 aIProductDetailFragment$initUltronEventRegistrar$11) {
        this.c = aIProductDetailFragment$initUltronEventRegistrar$11;
    }

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1775137241")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("-1775137241", new Object[]{this, cVar});
        }
        JSONObject jSONObjectA = a();
        if (jSONObjectA == null || (string = jSONObjectA.getString("installmentInfo")) == null) {
            return EventStatus.FAIL;
        }
        try {
            JSONObject object = JSON.parseObject(string);
            if (object != null) {
                invoke(object);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        return EventStatus.SUCCESS;
    }
}
