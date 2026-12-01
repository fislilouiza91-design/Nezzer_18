package s70;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$registerEventBus$3;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AISkuPanelFragment$registerEventBus$3 c;

    public a(@NotNull AISkuPanelFragment$registerEventBus$3 aISkuPanelFragment$registerEventBus$3) {
        this.c = aISkuPanelFragment$registerEventBus$3;
    }

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "196135692")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("196135692", new Object[]{this, cVar});
        }
        try {
            JSONObject jSONObjectA = a();
            if (jSONObjectA == null) {
                Result.constructor-impl(l.a);
                return EventStatus.FAIL;
            }
            JSONObject jSONObject = jSONObjectA.getJSONObject("params");
            Object objClone = jSONObject != null ? jSONObject.clone() : null;
            JSONObject jSONObject2 = objClone instanceof JSONObject ? (JSONObject) objClone : null;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            this.c.invoke(jSONObject2);
            return EventStatus.SUCCESS;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
