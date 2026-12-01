package ez;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final HashMap<String, JSONObject> a = new HashMap<>();

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1329629003")) {
            iSurgeon.surgeon$dispatch("-1329629003", new Object[]{this});
        } else {
            this.a.clear();
        }
    }

    @Nullable
    public final JSONObject b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1082089526")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1082089526", new Object[]{this, str});
        }
        i.f(str, "productId");
        return this.a.get(str);
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1760020222") ? ((Integer) iSurgeon.surgeon$dispatch("1760020222", new Object[]{this})).intValue() : this.a.size();
    }

    public final void d(@NotNull JSONObject jSONObject, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1809995885")) {
            iSurgeon.surgeon$dispatch("-1809995885", new Object[]{this, str, jSONObject});
            return;
        }
        i.f(str, "productId");
        i.f(jSONObject, AHEWrapperView.DATA);
        if (str.length() == 0) {
            return;
        }
        this.a.put(str, jSONObject);
    }

    public final void e(@NotNull Map<String, ? extends JSONObject> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-238108753")) {
            iSurgeon.surgeon$dispatch("-238108753", new Object[]{this, map});
            return;
        }
        i.f(map, "entries");
        HashMap<String, JSONObject> map2 = this.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends JSONObject> entry : map.entrySet()) {
            String key = entry.getKey();
            i.e(key, "it");
            if (key.length() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        map2.putAll(linkedHashMap);
    }
}
