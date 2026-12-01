package bs0;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0074a f6129a = new C0074a();

    /* JADX INFO: renamed from: bs0.a$a, reason: collision with other inner class name */
    public static final class C0074a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean a(int i12, @Nullable JSONObject jSONObject) {
            JSONObject jSONObject2;
            JSONArray jSONArray;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-218640644")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-218640644", new Object[]{this, Integer.valueOf(i12), jSONObject})).booleanValue();
            }
            if (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("fields")) == null) {
                return true;
            }
            int intValue = jSONObject2.getIntValue("selectedTab");
            JSONArray jSONArray2 = jSONObject2.getJSONArray(FirebaseAnalytics.Param.ITEMS);
            JSONObject jSONObject3 = null;
            jSONObject3 = null;
            jSONObject3 = null;
            jSONObject3 = null;
            jSONObject3 = null;
            jSONObject3 = null;
            jSONObject3 = null;
            if (jSONArray2 != null && !jSONArray2.isEmpty() && intValue < jSONArray2.size()) {
                Object obj = jSONArray2.get(intValue);
                if (!(obj instanceof JSONObject)) {
                    obj = null;
                }
                JSONObject jSONObject4 = (JSONObject) obj;
                if (jSONObject4 != null && (jSONArray = jSONObject4.getJSONArray("products")) != null && i12 < jSONArray.size() && i12 >= 0) {
                    Object obj2 = jSONArray.get(i12);
                    jSONObject3 = (JSONObject) (obj2 instanceof JSONObject ? obj2 : null);
                }
            }
            return (jSONObject3 != null ? jSONObject3.getIntValue("reminderMe") : 0) <= 0;
        }

        @NotNull
        public final String b(@Nullable JSONObject jSONObject) {
            JSONObject jSONObject2;
            String string;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1857965041")) {
                return (String) iSurgeon.surgeon$dispatch("-1857965041", new Object[]{this, jSONObject});
            }
            if (jSONObject != null && (jSONObject2 = jSONObject.getJSONObject("fields")) != null) {
                int intValue = jSONObject2.getIntValue("selectedTab");
                JSONArray jSONArray = jSONObject2.getJSONArray(FirebaseAnalytics.Param.ITEMS);
                if (jSONArray != null && !jSONArray.isEmpty() && intValue < jSONArray.size()) {
                    Object obj = jSONArray.get(intValue);
                    if (!(obj instanceof JSONObject)) {
                        obj = null;
                    }
                    JSONObject jSONObject3 = (JSONObject) obj;
                    if (jSONObject3 != null && (string = jSONObject3.getString("activityId")) != null) {
                        return string;
                    }
                }
            }
            return "";
        }

        @NotNull
        public final Map c(int i12, @NotNull LinkedHashMap linkedHashMap, @Nullable JSONObject jSONObject) {
            JSONObject jSONObject2;
            String string;
            String string2;
            String string3;
            JSONArray jSONArray;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1366741633")) {
                return (Map) iSurgeon.surgeon$dispatch("-1366741633", new Object[]{this, Integer.valueOf(i12), linkedHashMap, jSONObject});
            }
            HashMap map = new HashMap(linkedHashMap);
            if (jSONObject != null && (jSONObject2 = jSONObject.getJSONObject("fields")) != null) {
                int intValue = jSONObject2.getIntValue("selectedTab");
                String string4 = jSONObject2.getString("landingPage");
                if (string4 == null) {
                    string4 = "";
                }
                JSONArray jSONArray2 = jSONObject2.getJSONArray(FirebaseAnalytics.Param.ITEMS);
                JSONObject jSONObject3 = null;
                jSONObject3 = null;
                jSONObject3 = null;
                jSONObject3 = null;
                jSONObject3 = null;
                if (jSONArray2 == null || jSONArray2.isEmpty() || intValue >= jSONArray2.size()) {
                    string = "";
                    string2 = string;
                    string3 = string2;
                } else {
                    Object obj = jSONArray2.get(intValue);
                    if (!(obj instanceof JSONObject)) {
                        obj = null;
                    }
                    JSONObject jSONObject4 = (JSONObject) obj;
                    if (jSONObject4 == null || (string = jSONObject4.getString("startTime")) == null) {
                        string = "";
                    }
                    if (jSONObject4 == null || (string2 = jSONObject4.getString("endTime")) == null) {
                        string2 = "";
                    }
                    if (jSONObject4 == null || (string3 = jSONObject4.getString("activityId")) == null) {
                        string3 = "";
                    }
                    if (jSONObject4 != null && (jSONArray = jSONObject4.getJSONArray("products")) != null && i12 < jSONArray.size() && i12 >= 0) {
                        Object obj2 = jSONArray.get(i12);
                        jSONObject3 = (JSONObject) (obj2 instanceof JSONObject ? obj2 : null);
                    }
                }
                if (jSONObject3 != null) {
                    String string5 = jSONObject3.getString("id");
                    if (string5 == null) {
                        string5 = "";
                    }
                    map.put("itemId", string5);
                    String string6 = jSONObject3.getString("minPrice");
                    if (string6 == null) {
                        string6 = "";
                    }
                    map.put("minPrice", string6);
                    String string7 = jSONObject3.getString("minPrice");
                    if (string7 == null) {
                        string7 = "";
                    }
                    map.put("itemMinPrice", string7);
                    String string8 = jSONObject3.getString("productTitle");
                    map.put("item_title", string8 != null ? string8 : "");
                    map.put("landingPage", string4);
                    map.put("startTime", string);
                    map.put("endTime", string2);
                    map.put("activityId", string3);
                }
            }
            return map;
        }

        @NotNull
        public final String d(@Nullable JSONObject jSONObject, boolean z12) {
            JSONObject jSONObject2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-756189123")) {
                return (String) iSurgeon.surgeon$dispatch("-756189123", new Object[]{this, jSONObject, Boolean.valueOf(z12)});
            }
            if (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("fields")) == null) {
                return "";
            }
            if (z12) {
                String string = jSONObject2.getString("subSuccessToast");
                return string != null ? string : "";
            }
            String string2 = jSONObject2.getString("subFailToast");
            return string2 != null ? string2 : "";
        }

        @NotNull
        public final JSONObject e(int i12, @NotNull JSONObject jSONObject) {
            JSONArray jSONArray;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1475640811")) {
                return (JSONObject) iSurgeon.surgeon$dispatch("1475640811", new Object[]{this, Integer.valueOf(i12), jSONObject});
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("fields");
            if (jSONObject2 != null) {
                int intValue = jSONObject2.getIntValue("selectedTab");
                JSONArray jSONArray2 = jSONObject2.getJSONArray(FirebaseAnalytics.Param.ITEMS);
                if (jSONArray2 != null && !jSONArray2.isEmpty() && intValue < jSONArray2.size()) {
                    Object obj = jSONArray2.get(intValue);
                    JSONObject jSONObject3 = null;
                    jSONObject3 = null;
                    if (!(obj instanceof JSONObject)) {
                        obj = null;
                    }
                    JSONObject jSONObject4 = (JSONObject) obj;
                    if (jSONObject4 != null && (jSONArray = jSONObject4.getJSONArray("products")) != null) {
                        if (i12 < jSONArray.size() && i12 >= 0) {
                            Object obj2 = jSONArray.get(i12);
                            jSONObject3 = (JSONObject) (obj2 instanceof JSONObject ? obj2 : null);
                        }
                        if (jSONObject3 != null) {
                            jSONObject3.put("reminderMe", (Object) 1);
                        }
                    }
                }
            }
            return new JSONObject(jSONObject);
        }
    }
}
