package iz;

import bz.f;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Map a(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1420106773")) {
            return (Map) iSurgeon.surgeon$dispatch("1420106773", new Object[]{this, str, str2, jSONObject, str3});
        }
        i.f(str, "scenario");
        i.f(str3, "spmUrl");
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : f.a.c(str).entrySet()) {
            jSONObject2.put((String) entry.getKey(), (String) entry.getValue());
        }
        if (jSONObject != null) {
            jSONObject2.put("themeRecommendInfoLv1", jSONObject);
        }
        if (str3.length() > 0) {
            jSONObject2.put("spm-url", str3);
        }
        l lVar = l.a;
        Pair pair = new Pair("tppParams", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        for (Map.Entry<String, String> entry2 : bz.a.a.a(str2).entrySet()) {
            jSONObject3.put(entry2.getKey(), entry2.getValue());
        }
        l lVar2 = l.a;
        return i0.i(new Pair[]{pair, new Pair("categoryNavTppParams", jSONObject3)});
    }
}
