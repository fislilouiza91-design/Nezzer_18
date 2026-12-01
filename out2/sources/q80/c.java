package q80;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.PickupTimeData;
import com.aliexpress.android.placeorder.usecase.floors.g;
import com.aliexpress.android.placeorder.viewmodel.i;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public PickupTimeData d;

    @Nullable
    public g e;

    @Override // com.aliexpress.android.placeorder.viewmodel.i, e80.b
    public final boolean G0(@NotNull e80.a aVar) {
        g gVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2117483816")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2117483816", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if (!(aVar instanceof e80.a.j) || (gVar = this.e) == null) {
            return false;
        }
        return gVar.a((e80.a.j) aVar);
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-37972255")) {
            iSurgeon.surgeon$dispatch("-37972255", new Object[]{this, gVar});
            return;
        }
        try {
            JSONObject fields = getData().getFields();
            String jSONString = fields != null ? fields.toJSONString() : null;
            obj = Result.constructor-impl(jSONString == null ? null : (PickupTimeData) JSON.parseObject(jSONString, PickupTimeData.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        this.d = (PickupTimeData) (Result.isFailure-impl(obj) ? null : obj);
        this.e = new g(getData(), gVar);
    }

    @Nullable
    public final PickupTimeData a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1806740106") ? (PickupTimeData) iSurgeon.surgeon$dispatch("1806740106", new Object[]{this}) : this.d;
    }
}
