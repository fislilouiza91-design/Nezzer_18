package t80;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.WithUtParams;
import com.aliexpress.android.placeorder.viewmodel.i;
import kotlin.Result;
import kotlin.g;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int d;

    @Nullable
    public final WithUtParams.UtParams e;

    public c(@NotNull IGalaxyComponent iGalaxyComponent) {
        Object obj;
        String string;
        Integer numH;
        super(iGalaxyComponent);
        JSONObject fields = getData().getFields();
        this.d = (fields == null || (string = fields.getString("stepGuide")) == null || (numH = s.h(string)) == null) ? 3 : numH.intValue();
        try {
            JSONObject fields2 = getData().getFields();
            JSONObject jSONObject = fields2 != null ? fields2.getJSONObject("utParams") : null;
            obj = Result.constructor-impl(jSONObject == null ? null : (WithUtParams.UtParams) JSON.parseObject(jSONObject.toJSONString(), WithUtParams.UtParams.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        this.e = (WithUtParams.UtParams) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final int a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1188021563") ? ((Integer) iSurgeon.surgeon$dispatch("-1188021563", new Object[]{this})).intValue() : this.d;
    }

    @Nullable
    public final WithUtParams.UtParams b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1500280869") ? (WithUtParams.UtParams) iSurgeon.surgeon$dispatch("1500280869", new Object[]{this}) : this.e;
    }
}
