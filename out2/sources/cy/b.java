package cy;

import androidx.core.app.q;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a(@Nullable JSONObject jSONObject, @NotNull String str, @Nullable String str2, boolean z) {
        Set<Map.Entry> setEntrySet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-30941489")) {
            return (String) iSurgeon.surgeon$dispatch("-30941489", new Object[]{this, str, Boolean.valueOf(z), "https://m.aliexpress.com/app/aff_product_detail.html", jSONObject, str2});
        }
        i.f(str, "productId");
        if (z) {
            return "https://m.aliexpress.com/app/aff_product_detail.html";
        }
        String strB = android.taobao.windvane.extra.uc.i.b("https://m.aliexpress.com/s/item/", str, ".html");
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null && (setEntrySet = jSONObject.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                i.e(entry, "(k, v)");
                String str3 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    StringBuilder sbB = q.b(str3, '=');
                    sbB.append(URLEncoder.encode(value.toString(), "UTF-8"));
                    arrayList.add(sbB.toString());
                }
            }
        }
        if (str2 != null && str2.length() != 0) {
            arrayList.add("preselectSkuId=".concat(str2));
        }
        if (arrayList.isEmpty()) {
            return strB;
        }
        StringBuilder sbB2 = q.b(strB, '?');
        sbB2.append(y.N(arrayList, "&", (String) null, (String) null, (l) null, 62));
        return sbB2.toString();
    }

    @NotNull
    public final JSONObject b(@Nullable JSONObject jSONObject, @Nullable String str, long j, int i, @NotNull String str2, int i2, @NotNull String str3, @Nullable String str4, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1080609900")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1080609900", new Object[]{this, jSONObject, str, Long.valueOf(j), Integer.valueOf(i), str2, Integer.valueOf(i2), str3, str4, str5, str6, str7, jSONObject2});
        }
        i.f(str2, "productId");
        i.f(str3, "pagePos");
        i.f(str5, "xObjectType");
        JSONObject jSONObject3 = jSONObject != null ? jSONObject.getJSONObject("utLogMap") : null;
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        jSONObject3.put("spm-cnt", str);
        jSONObject3.put("x_object_id", str2);
        jSONObject3.put("x_object_type", str5);
        jSONObject3.put("pageSize", String.valueOf(i2));
        jSONObject3.put("pagePos", str3);
        jSONObject3.put("listno", String.valueOf(j));
        jSONObject3.put("pageIndex", String.valueOf(i));
        jSONObject3.put("scene", OrderSearchActivity.CLICK_CONTROL_SPM);
        if (str4 != null && !w.E(str4)) {
            jSONObject3.put("query", str4);
        }
        jSONObject3.put("countryId", str6);
        jSONObject3.put("language", str7);
        if (jSONObject2 != null) {
            jSONObject3.putAll(jSONObject2);
        }
        return jSONObject3;
    }

    @NotNull
    public final String c(@Nullable String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-242782353")) {
            return (String) iSurgeon.surgeon$dispatch("-242782353", new Object[]{this, str, str2});
        }
        i.f(str2, "productId");
        return (str == null || str.length() == 0) ? str2 : str;
    }

    @NotNull
    public final String d(@Nullable JSONObject jSONObject, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1461551196")) {
            return (String) iSurgeon.surgeon$dispatch("-1461551196", new Object[]{this, jSONObject, str});
        }
        if (jSONObject != null) {
            return "ad";
        }
        return i.a(str, "true") ? "gem_item" : "item";
    }

    public final boolean e(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-814638106")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-814638106", new Object[]{this, str})).booleanValue();
        }
        return str != null && str.length() < 131072;
    }
}
