package i70;

import aa0.z0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONObject a;
    public boolean b;

    @NotNull
    public final LinkedHashMap c;

    /* JADX INFO: renamed from: i70.a$a, reason: collision with other inner class name */
    public static final class C0141a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @Nullable
        public final String b;

        public C0141a(@NotNull String str, @Nullable String str2) {
            kotlin.jvm.internal.i.f(str, "itemId");
            this.a = str;
            this.b = str2;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1979571127") ? (String) iSurgeon.surgeon$dispatch("-1979571127", new Object[]{this}) : this.a;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2094739699") ? (String) iSurgeon.surgeon$dispatch("2094739699", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-900326864")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-900326864", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0141a)) {
                return false;
            }
            C0141a c0141a = (C0141a) obj;
            return kotlin.jvm.internal.i.a(this.a, c0141a.a) && kotlin.jvm.internal.i.a(this.b, c0141a.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1556320793")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1556320793", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            String str = this.b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1028652803")) {
                return (String) iSurgeon.surgeon$dispatch("-1028652803", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("BuyTogetherProduct(itemId=");
            sb.append(this.a);
            sb.append(", skuId=");
            return z0.b(sb, this.b, ')');
        }
    }

    public a(@NotNull JSONObject jSONObject, @NotNull String str) {
        kotlin.jvm.internal.i.f(str, "randomId");
        this.a = jSONObject;
        this.c = new LinkedHashMap();
        this.b = kotlin.jvm.internal.i.a(jSONObject.getString("fold"), "true");
        jSONObject.put("randomId", str);
    }

    @NotNull
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-261612110") ? (JSONObject) iSurgeon.surgeon$dispatch("-261612110", new Object[]{this}) : this.a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2059745329") ? ((Boolean) iSurgeon.surgeon$dispatch("2059745329", new Object[]{this})).booleanValue() : this.b;
    }

    @NotNull
    public final Map<String, C0141a> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1328650179") ? (Map) iSurgeon.surgeon$dispatch("1328650179", new Object[]{this}) : this.c;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1117116864") ? ((Boolean) iSurgeon.surgeon$dispatch("-1117116864", new Object[]{this})).booleanValue() : true ^ this.c.isEmpty();
    }

    @NotNull
    public final a e(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1337426186")) {
            return (a) iSurgeon.surgeon$dispatch("1337426186", new Object[]{this, Boolean.valueOf(z)});
        }
        this.b = z;
        this.a.put("fold", String.valueOf(z));
        return this;
    }

    @NotNull
    public final a f(@NotNull String str) {
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-142198962")) {
            return (a) iSurgeon.surgeon$dispatch("-142198962", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "selectedId");
        JSONObject jSONObject = this.a.getJSONObject("bizData");
        if (jSONObject != null && (jSONArray = jSONObject.getJSONArray("fusionItems")) != null) {
            for (Object obj : jSONArray) {
                JSONObject jSONObject2 = obj instanceof JSONObject ? (JSONObject) obj : null;
                JSONObject jSONObject3 = jSONObject2 != null ? jSONObject2.getJSONObject("productBaseView") : null;
                if (kotlin.jvm.internal.i.a(jSONObject3 != null ? jSONObject3.getString("itemId") : null, str)) {
                    boolean zA = kotlin.jvm.internal.i.a(jSONObject3.get("_client_selected_"), "true");
                    LinkedHashMap linkedHashMap = this.c;
                    if (zA) {
                        jSONObject3.put("_client_selected_", "false");
                        linkedHashMap.remove(str);
                    } else {
                        jSONObject3.put("_client_selected_", "true");
                        linkedHashMap.put(str, new C0141a(str, jSONObject3.getString("skuId")));
                    }
                }
            }
        }
        return this;
    }
}
