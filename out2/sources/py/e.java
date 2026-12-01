package py;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.MapBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x0067 A[RETURN] */
    @Nullable
    public final oy.e a(@NotNull JSONObject jSONObject, @NotNull String str) {
        JSONArray jSONArray;
        JSONObject jSONObject2;
        String str2;
        Map mapBuild;
        Set<Map.Entry> setEntrySet;
        String string;
        JSONArray jSONArray2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "331690846")) {
            return (oy.e) iSurgeon.surgeon$dispatch("331690846", new Object[]{this, jSONObject, str});
        }
        kotlin.jvm.internal.i.f(str, "traceId");
        JSONObject jSONObject3 = jSONObject.getJSONObject("body");
        if (jSONObject3 == null || (jSONArray2 = jSONObject3.getJSONArray("result")) == null) {
            jSONArray = jSONObject.getJSONArray("result");
            if (jSONArray == null) {
                jSONObject2 = null;
            } else {
                if (jSONArray.isEmpty()) {
                    jSONArray = null;
                }
                if (jSONArray != null) {
                    jSONObject2 = jSONArray.getJSONObject(0);
                } else {
                    jSONObject2 = null;
                }
            }
            if (jSONObject2 == null) {
                return null;
            }
        } else {
            if (jSONArray2.isEmpty()) {
                jSONArray2 = null;
            }
            if (jSONArray2 == null || (jSONObject2 = jSONArray2.getJSONObject(0)) == null) {
                jSONArray = jSONObject.getJSONArray("result");
                if (jSONArray == null) {
                    jSONObject2 = null;
                } else {
                    if (jSONArray.isEmpty()) {
                        jSONArray = null;
                    }
                    if (jSONArray != null) {
                        jSONObject2 = jSONArray.getJSONObject(0);
                    } else {
                        jSONObject2 = null;
                    }
                }
                if (jSONObject2 == null) {
                    return null;
                }
            }
        }
        JSONObject jSONObject4 = jSONObject2;
        JSONObject jSONObject5 = jSONObject4.getJSONObject("mods");
        List<JSONObject> listB = b(jSONObject4.getJSONArray("models"));
        JSONArray jSONArray3 = jSONObject4.getJSONArray("cells");
        if (jSONArray3 == null) {
            jSONArray3 = jSONObject5 != null ? jSONObject5.getJSONArray("listItems") : null;
        }
        List<JSONObject> listB2 = b(jSONArray3);
        JSONObject jSONObject6 = jSONObject4.getJSONObject("pageInfo");
        boolean z = !kotlin.jvm.internal.i.a(jSONObject6 != null ? jSONObject6.getString("finished") : null, "true");
        if (str.length() == 0) {
            String string2 = jSONObject3 != null ? jSONObject3.getString("tpp_trace") : null;
            if (string2 == null) {
                string = jSONObject.getString("tpp_trace");
                if (string == null) {
                    string = InitSecurityBridge.BLANK_STRING;
                }
            } else {
                string = string2;
            }
            str2 = string;
        } else {
            str2 = str;
        }
        JSONObject jSONObject7 = jSONObject4.getJSONObject("extInfo");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2036604024")) {
            mapBuild = (Map) iSurgeon2.surgeon$dispatch("2036604024", new Object[]{this, jSONObject7});
        } else {
            MapBuilder mapBuilder = new MapBuilder();
            if (jSONObject7 != null && (setEntrySet = jSONObject7.entrySet()) != null) {
                for (Map.Entry entry : setEntrySet) {
                    Object key = entry.getKey();
                    kotlin.jvm.internal.i.e(key, "entry.key");
                    Object value = entry.getValue();
                    String string3 = value != null ? value.toString() : null;
                    if (string3 == null) {
                        string3 = InitSecurityBridge.BLANK_STRING;
                    }
                    mapBuilder.put(key, string3);
                }
            }
            mapBuild = mapBuilder.build();
        }
        return new oy.e(jSONObject4, listB, listB2, z, str2, mapBuild, jSONObject5 != null ? jSONObject5.getJSONObject("rcmdTitle") : null);
    }

    public final List<JSONObject> b(JSONArray jSONArray) {
        ArrayList arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-31074957")) {
            return (List) iSurgeon.surgeon$dispatch("-31074957", new Object[]{this, jSONArray});
        }
        if (jSONArray != null) {
            arrayList = new ArrayList();
            for (Object obj : jSONArray) {
                if (obj instanceof JSONObject) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        return arrayList == null ? EmptyList.INSTANCE : arrayList;
    }
}
