package g60;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$4;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIProductDetailFragment$initUltronEventRegistrar$4 c;

    public c(@NotNull AIProductDetailFragment$initUltronEventRegistrar$4 aIProductDetailFragment$initUltronEventRegistrar$4) {
        this.c = aIProductDetailFragment$initUltronEventRegistrar$4;
    }

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1540285070")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("-1540285070", new Object[]{this, cVar});
        }
        try {
            JSONObject jSONObjectA = a();
            if (jSONObjectA == null) {
                Result.constructor-impl(kotlin.l.a);
                return EventStatus.FAIL;
            }
            JSONObject jSONObject = jSONObjectA.getJSONObject("params");
            Object objClone = jSONObject != null ? jSONObject.clone() : null;
            JSONObject jSONObject2 = objClone instanceof JSONObject ? (JSONObject) objClone : null;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            invoke(jSONObject2);
            return EventStatus.SUCCESS;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
