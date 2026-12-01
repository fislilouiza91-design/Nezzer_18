package a20;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.floor.base.LayoutAreaType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final Set<String> a = o.A(new String[]{"layoutInfo", "mods"});

    @NotNull
    public static final Set<String> b = o.A(new String[]{"bigSaleBanner", "deepInsight", "normalStoreChoice"});

    @NotNull
    public static final LinkedHashMap<String, LayoutAreaType> c = i0.h(new Pair[]{new Pair("stickTopHeader", LayoutAreaType.STICK_TOP_HEADER), new Pair("halfStickyHeader", LayoutAreaType.HALF_STICKY_HEADER), new Pair("listHeader", LayoutAreaType.LIST_HEADER), new Pair("stickyHeader", LayoutAreaType.STICKY_HEADER)});

    public static final Set a(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1031690597")) {
            return (Set) iSurgeon.surgeon$dispatch("1031690597", new Object[]{jSONObject});
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<String> it = c.keySet().iterator();
        while (it.hasNext()) {
            JSONArray jSONArray = jSONObject.getJSONArray(it.next());
            if (jSONArray != null) {
                int size = jSONArray.size();
                for (int i = 0; i < size; i++) {
                    String string = jSONArray.getString(i);
                    if (string != null) {
                        linkedHashSet.add(string);
                    }
                }
            }
        }
        return linkedHashSet;
    }

    @NotNull
    public static final fy.a b(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "141690689")) {
            return (fy.a) iSurgeon.surgeon$dispatch("141690689", new Object[]{jSONObject});
        }
        JSONObject jSONObject2 = new JSONObject();
        for (String str : jSONObject.keySet()) {
            if (!a.contains(str)) {
                jSONObject2.put(str, jSONObject.get(str));
            }
        }
        JSONObject jSONObject3 = jSONObject2.getJSONObject("modsStyle");
        if (jSONObject3 != null) {
            JSONObject jSONObject4 = jSONObject2.getJSONObject("pageInfo");
            if (jSONObject4 == null) {
                jSONObject4 = new JSONObject();
                jSONObject2.put("pageInfo", jSONObject4);
            }
            jSONObject4.put("modsStyle", jSONObject3);
        }
        return new fy.a(jSONObject2, null, null, 30);
    }
}
