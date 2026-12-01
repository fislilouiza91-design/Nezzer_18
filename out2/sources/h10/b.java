package h10;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.cards.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Map<String, String> a(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593443271")) {
            return (Map) iSurgeon.surgeon$dispatch("593443271", new Object[]{this, str, str2});
        }
        i.f(str, "filterKey");
        i.f(str2, "filterValue");
        return d.a(str, str2);
    }

    @Nullable
    public final a b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1417397120")) {
            return (a) iSurgeon.surgeon$dispatch("-1417397120", new Object[]{this, str});
        }
        if (str != null && str.length() != 0) {
            try {
                JSONObject object = JSON.parseObject(str);
                if (object == null) {
                    return null;
                }
                return d(object, false);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Nullable
    public final a c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1587071410")) {
            return (a) iSurgeon.surgeon$dispatch("1587071410", new Object[]{this, str});
        }
        if (str != null && str.length() != 0) {
            try {
                JSONObject object = JSON.parseObject(str);
                if (object == null) {
                    return null;
                }
                return d(object, true);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final a d(JSONObject jSONObject, boolean z) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1236764253")) {
            return (a) iSurgeon.surgeon$dispatch("-1236764253", new Object[]{this, jSONObject, Boolean.valueOf(z)});
        }
        String string2 = jSONObject.getString("eventId");
        if (string2 != null) {
            switch (string2.hashCode()) {
                case 1507423:
                    if (string2.equals("1000") && z) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "622505557")) {
                            return (a) iSurgeon2.surgeon$dispatch("622505557", new Object[]{this, jSONObject});
                        }
                        for (Map.Entry entry : jSONObject.entrySet()) {
                            String str = (String) entry.getKey();
                            Object value = entry.getValue();
                            if (!i.a(str, "eventId") && (value instanceof String) && ((CharSequence) value).length() > 0) {
                                i.e(str, "key");
                                return new a.C0126a(str, (String) value);
                            }
                        }
                    }
                    break;
                case 1507424:
                    if (string2.equals("1001")) {
                        return a.b.a;
                    }
                    break;
                case 1507425:
                    if (string2.equals("1002") && z) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "739117363")) {
                            return (a) iSurgeon3.surgeon$dispatch("739117363", new Object[]{this, jSONObject});
                        }
                        Object obj = jSONObject.get("param");
                        JSONObject jSONObject2 = obj instanceof JSONObject ? (JSONObject) obj : null;
                        if (jSONObject2 != null) {
                            if (jSONObject2.isEmpty()) {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 != null) {
                                MapBuilder mapBuilder = new MapBuilder();
                                for (Map.Entry entry2 : jSONObject2.entrySet()) {
                                    String str2 = (String) entry2.getKey();
                                    Object value2 = entry2.getValue();
                                    i.e(str2, "key");
                                    if (!w.E(str2) && value2 != null) {
                                        ISurgeon iSurgeon4 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon4, "1001242839")) {
                                            string = (String) iSurgeon4.surgeon$dispatch("1001242839", new Object[]{this, value2});
                                        } else if (value2 instanceof JSONObject ? true : value2 instanceof JSONArray) {
                                            string = JSON.toJSONString(value2);
                                            i.e(string, "toJSONString(this)");
                                        } else {
                                            string = value2.toString();
                                        }
                                        mapBuilder.put(str2, string);
                                    }
                                }
                                Map mapBuild = mapBuilder.build();
                                if (mapBuild.isEmpty()) {
                                    mapBuild = null;
                                }
                                if (mapBuild != null) {
                                    return new a.c(mapBuild);
                                }
                            }
                        }
                    }
                    break;
            }
        }
        return null;
    }
}
