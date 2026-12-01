package g60;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$10;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIProductDetailFragment$initUltronEventRegistrar$10 c;

    public a(@NotNull AIProductDetailFragment$initUltronEventRegistrar$10 aIProductDetailFragment$initUltronEventRegistrar$10) {
        this.c = aIProductDetailFragment$initUltronEventRegistrar$10;
    }

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1512105587")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("-1512105587", new Object[]{this, cVar});
        }
        JSONObject jSONObjectA = a();
        if (jSONObjectA == null || (jSONObject = jSONObjectA.getJSONObject("params")) == null) {
            return EventStatus.FAIL;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("couponMeta");
            this.c.invoke(jSONObject2 != null ? jSONObject2.getString("couponMeta") : null);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        return EventStatus.SUCCESS;
    }
}
