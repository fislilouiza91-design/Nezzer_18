package hw;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f55329a = new d();

    @NotNull
    public final JSONObject a(@NotNull Map<String, ? extends Object> source) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1906605653")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1906605653", new Object[]{this, source});
        }
        i.f(source, "source");
        JSONObject jSONObject = new JSONObject();
        jSONObject.putAll(source);
        JSONObject jSONObject2 = jSONObject.getJSONObject("fields");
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
