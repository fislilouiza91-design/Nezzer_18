package ez;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final HashMap<String, JSONObject> f52512a = new HashMap<>();

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1329629003")) {
            iSurgeon.surgeon$dispatch("-1329629003", new Object[]{this});
        } else {
            this.f52512a.clear();
        }
    }

    @Nullable
    public final JSONObject b(@NotNull String productId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1082089526")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1082089526", new Object[]{this, productId});
        }
        i.f(productId, "productId");
        return this.f52512a.get(productId);
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1760020222") ? ((Integer) iSurgeon.surgeon$dispatch("1760020222", new Object[]{this})).intValue() : this.f52512a.size();
    }

    public final void d(@NotNull JSONObject data, @NotNull String productId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1809995885")) {
            iSurgeon.surgeon$dispatch("-1809995885", new Object[]{this, productId, data});
            return;
        }
        i.f(productId, "productId");
        i.f(data, "data");
        if (productId.length() == 0) {
            return;
        }
        this.f52512a.put(productId, data);
    }

    public final void e(@NotNull Map<String, ? extends JSONObject> entries) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-238108753")) {
            iSurgeon.surgeon$dispatch("-238108753", new Object[]{this, entries});
            return;
        }
        i.f(entries, "entries");
        HashMap<String, JSONObject> map = this.f52512a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends JSONObject> entry : entries.entrySet()) {
            String it = entry.getKey();
            i.e(it, "it");
            if (it.length() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        map.putAll(linkedHashMap);
    }
}
