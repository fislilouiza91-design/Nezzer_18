package ty;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final a a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "29208639")) {
            return (a) iSurgeon.surgeon$dispatch("29208639", new Object[]{this, str});
        }
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            JSONObject object = JSON.parseObject(str);
            if (object != null && i.a(object.getString("eventId"), "1001")) {
                return a.C0211a.a;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final a b(@Nullable String str) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-169212111")) {
            return (a) iSurgeon.surgeon$dispatch("-169212111", new Object[]{this, str});
        }
        if (str != null && str.length() != 0) {
            try {
                JSONObject object = JSON.parseObject(str);
                if (object != null) {
                    String string2 = object.getString("eventId");
                    if (i.a(string2, "1001")) {
                        return a.C0211a.a;
                    }
                    if (i.a(string2, "1002")) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "156267314")) {
                            return (a) iSurgeon2.surgeon$dispatch("156267314", new Object[]{this, object});
                        }
                        Object obj = object.get("param");
                        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                        if (jSONObject != null) {
                            if (jSONObject.isEmpty()) {
                                jSONObject = null;
                            }
                            if (jSONObject != null) {
                                MapBuilder mapBuilder = new MapBuilder();
                                for (Map.Entry entry : jSONObject.entrySet()) {
                                    String str2 = (String) entry.getKey();
                                    Object value = entry.getValue();
                                    i.e(str2, "key");
                                    if (!w.E(str2) && value != null) {
                                        ISurgeon iSurgeon3 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon3, "1922886330")) {
                                            string = (String) iSurgeon3.surgeon$dispatch("1922886330", new Object[]{this, value});
                                        } else if (value instanceof JSONObject ? true : value instanceof JSONArray) {
                                            string = JSON.toJSONString(value);
                                            i.e(string, "toJSONString(this)");
                                        } else {
                                            string = value.toString();
                                        }
                                        mapBuilder.put(str2, string);
                                    }
                                }
                                Map mapBuild = mapBuilder.build();
                                if (mapBuild.isEmpty()) {
                                    mapBuild = null;
                                }
                                if (mapBuild != null) {
                                    return new a.b(mapBuild);
                                }
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
