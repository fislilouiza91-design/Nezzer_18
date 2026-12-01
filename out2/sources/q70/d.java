package q70;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.util.z;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e a(@Nullable String str, boolean z, @Nullable String str2, long j, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable Map<String, String> map, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, boolean z2, @Nullable String str13, @Nullable String str14, @Nullable JSONObject jSONObject, @Nullable String str15, @Nullable String str16) {
        String str17;
        Set<Map.Entry<String, String>> setEntrySet;
        Set<Map.Entry<String, String>> setEntrySet2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-311977123")) {
            return (e) iSurgeon.surgeon$dispatch("-311977123", new Object[]{this, str, Boolean.valueOf(z), str2, Long.valueOf(j), str3, str4, str5, map, str6, str7, str8, str9, str10, str11, str12, Boolean.valueOf(z2), str13, str14, jSONObject, str15, str16});
        }
        i.f(str3, "quantity");
        Boolean bool = jSONObject != null ? jSONObject.getBoolean("canOcp") : null;
        boolean zBooleanValue = bool == null ? false : bool.booleanValue();
        g.a aVar = g.e;
        boolean z3 = zBooleanValue;
        if (z3) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "134625772")) {
                return (e) iSurgeon2.surgeon$dispatch("134625772", new Object[]{this, str, Boolean.valueOf(z), str2, Long.valueOf(j), str3, str4, str5, map, str6, str7, str8, str9, str10, str11, str12, Boolean.valueOf(z2), str13, str14, jSONObject, str15, str16});
            }
            Boolean bool2 = jSONObject != null ? jSONObject.getBoolean("canOcp") : null;
            boolean zBooleanValue2 = bool2 == null ? false : bool2.booleanValue();
            String string = jSONObject != null ? jSONObject.getString("ocpOrderUrl") : null;
            if (string == null) {
                string = "https://m.aliexpress.com/app/place_order_one_click.html";
            }
            String string2 = jSONObject != null ? jSONObject.getString("ocpOrderId") : null;
            String string3 = jSONObject != null ? jSONObject.getString("ocpAddressSnapshotId") : null;
            g gVar = new g(zBooleanValue2, string);
            gVar.b("q", str3);
            if (map != null && (setEntrySet2 = map.entrySet()) != null) {
                Iterator<T> it = setEntrySet2.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    gVar.b((String) entry.getKey(), (String) entry.getValue());
                }
            }
            gVar.b("productId", str);
            if (!TextUtils.isEmpty(str6)) {
                gVar.b("channel", str6);
            }
            gVar.b("skuAttr", str2);
            gVar.b("skuId", String.valueOf(j));
            gVar.b("logisticService", str4);
            if (!TextUtils.isEmpty(str5)) {
                gVar.b("logistic_service_group_type", str5);
            }
            gVar.b("isVirtualTypeProduct", String.valueOf(z));
            if (!TextUtils.isEmpty(str7)) {
                gVar.b("promotionId", str7);
                gVar.b("promotionType", str8);
            }
            gVar.b("actId", str9);
            gVar.b("channelInfo", aVar.a((!z.a.f() || str16 == null) ? str10 : str16));
            gVar.b("lastPagePriceInfo", str11);
            gVar.b("lastPageLogisticsInfo", str12);
            gVar.b("enablePreload", String.valueOf(z2));
            gVar.b("pageFrom", "pdp");
            if (str14 != null) {
                gVar.b("subPageFrom", str14);
            }
            gVar.b("ocpOrderId", string2);
            gVar.b("ocpAddressSnapshotId", string3);
            StringBuilder sb = new StringBuilder();
            sb.append(gVar.c());
            if (str13 != null) {
                sb.append(str13.toString());
            }
            String string4 = sb.toString();
            i.e(string4, "urlSb.toString()");
            return new e(string4);
        }
        String string5 = jSONObject != null ? jSONObject.getString("ocpOrderUrl") : null;
        if (string5 == null) {
            string5 = "https://m.aliexpress.com/app/place_order_one_click.html";
        }
        String string6 = jSONObject != null ? jSONObject.getString("ocpOrderId") : null;
        String string7 = jSONObject != null ? jSONObject.getString("ocpAddressSnapshotId") : null;
        g gVar2 = new g(z3, string5);
        gVar2.a("q", str3);
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it2 = setEntrySet.iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                gVar2.a((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        gVar2.a("productId", str);
        if (!TextUtils.isEmpty(str6)) {
            gVar2.a("channel", str6);
        }
        gVar2.a("skuAttr", str2);
        gVar2.a("skuId", String.valueOf(j));
        gVar2.a("logisticService", str4);
        if (!TextUtils.isEmpty(str5)) {
            gVar2.a("logistic_service_group_type", str5);
        }
        gVar2.a("isVirtualTypeProduct", String.valueOf(z));
        if (!TextUtils.isEmpty(str7)) {
            gVar2.a("promotionId", str7);
            gVar2.a("promotionType", str8);
        }
        gVar2.a("actId", str9);
        gVar2.a("channelInfo", aVar.a((!z.a.f() || str16 == null) ? str10 : str16));
        gVar2.a("lastPagePriceInfo", str11);
        gVar2.a("lastPageLogisticsInfo", str12);
        gVar2.a("enablePreload", String.valueOf(z2));
        gVar2.a("pageFrom", "pdp");
        if (str14 != null) {
            gVar2.a("subPageFrom", str14);
        }
        gVar2.a("ocpOrderId", string6);
        gVar2.a("ocpAddressSnapshotId", string7);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(gVar2.c());
        if (str13 != null) {
            sb2.append(str13.toString());
        }
        if (map != null) {
            try {
                str17 = map.get("pdpBuyParams");
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            str17 = null;
        }
        JSONObject object = JSON.parseObject(str17);
        String string8 = object != null ? object.getString("customizeInfoId") : null;
        if (string8 != null && string8.length() != 0) {
            sb2.append("&customizeInfoId=" + string8);
        }
        Result.constructor-impl(l.a);
        String string9 = sb2.toString();
        i.e(string9, "urlSb.toString()");
        return new e(string9);
    }
}
