package hw;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    @NotNull
    public final JSONObject a(@NotNull Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1906605653")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1906605653", new Object[]{this, map});
        }
        i.f(map, "source");
        JSONObject jSONObject = new JSONObject();
        jSONObject.putAll(map);
        JSONObject jSONObject2 = jSONObject.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        if (jSONObject2 != null) {
            Boolean bool = Boolean.FALSE;
            jSONObject2.put("showMessage", bool);
            jSONObject2.put("isShowRedDot", bool);
            ISurgeon iSurgeon2 = $surgeonFlag;
            jSONObject2.put("isShowRedDot", Boolean.valueOf(InstrumentAPI.support(iSurgeon2, "-1441070647") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1441070647", new Object[]{this})).booleanValue() : ib0.a.c().a("search.new.feature", true)));
        }
        return jSONObject;
    }
}
