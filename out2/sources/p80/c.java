package p80;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.PickUpPointData;
import com.aliexpress.android.placeorder.usecase.floors.f;
import com.aliexpress.android.placeorder.viewmodel.g;
import com.aliexpress.android.placeorder.viewmodel.i;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public PickUpPointData d;

    @Nullable
    public f e;

    @Override // com.aliexpress.android.placeorder.viewmodel.i, e80.b
    public final boolean G0(@NotNull e80.a aVar) {
        f fVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "410995720")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("410995720", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if ((aVar instanceof e80.a.f) && (fVar = this.e) != null) {
            e80.a.f fVar2 = (e80.a.f) aVar;
            fVar.b(fVar2.b(), fVar2.c(), fVar2.a());
        }
        return false;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull g gVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-450186239")) {
            iSurgeon.surgeon$dispatch("-450186239", new Object[]{this, gVar});
            return;
        }
        try {
            JSONObject fields = getData().getFields();
            String jSONString = fields != null ? fields.toJSONString() : null;
            obj = Result.constructor-impl(jSONString == null ? null : (PickUpPointData) JSON.parseObject(jSONString, PickUpPointData.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        this.d = (PickUpPointData) (Result.isFailure-impl(obj) ? null : obj);
        this.e = new f(getData(), gVar, this.d);
    }

    @Nullable
    public final PickUpPointData a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-660259518") ? (PickUpPointData) iSurgeon.surgeon$dispatch("-660259518", new Object[]{this}) : this.d;
    }
}
