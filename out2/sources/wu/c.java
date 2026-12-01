package wu;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import com.aliexpress.track.TrackHelper;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.text.Regex;
import kotlin.text.s;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    /* JADX WARN: Code duplicated, block: B:75:0x012d A[Catch: Exception -> 0x009e, TRY_LEAVE, TryCatch #0 {Exception -> 0x009e, blocks: (B:18:0x0033, B:21:0x0048, B:25:0x0059, B:27:0x0062, B:30:0x0069, B:32:0x0075, B:73:0x0127, B:75:0x012d, B:38:0x00a8, B:40:0x00b1, B:41:0x00be, B:42:0x00c4, B:44:0x00ca, B:46:0x00d2, B:48:0x00d6, B:51:0x00dc, B:54:0x00e4, B:57:0x00ec, B:60:0x00f5, B:63:0x0100, B:65:0x0109, B:67:0x010f, B:70:0x0119, B:71:0x0123, B:72:0x0126), top: B:79:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static void b(Map map, JSONObject jSONObject, JSONArray jSONArray, int i) {
        String str;
        Map map2 = (i & 1) != 0 ? null : map;
        JSONObject jSONObject2 = (i & 2) != 0 ? null : jSONObject;
        JSONArray jSONArray2 = (i & 4) != 0 ? null : jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2004624173")) {
            iSurgeon.surgeon$dispatch("2004624173", new Object[]{map2, jSONObject2, jSONArray2});
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            String strA = InitSecurityBridge.BLANK_STRING;
            if (map2 == null) {
                if (jSONArray2 != null && jSONObject2 != null) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("addPriceInfo");
                    if (jSONObject3 != null) {
                        strA = a.a(jSONObject3.getString("curPriceInfo"));
                    }
                    str = strA;
                    int i2 = 0;
                    for (Object obj : jSONArray2) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            r.l();
                            throw null;
                        }
                        JSONObject jSONObject4 = obj instanceof JSONObject ? (JSONObject) obj : null;
                        String string = jSONObject4 != null ? jSONObject4.getString("quantity") : null;
                        Long lI = string != null ? s.i(string) : null;
                        arrayList.add(new TrackHelper.FirebaseItem(jSONObject4 != null ? jSONObject4.getString("itemId") : null, InitSecurityBridge.BLANK_STRING, str, 0.0d, lI != null ? lI.longValue() : 0L, jSONObject4 != null ? jSONObject4.getString("skuId") : null, jSONObject4 != null ? jSONObject4.getString("skuAttr") : null));
                        i2 = i3;
                    }
                }
                if (arrayList.isEmpty()) {
                }
                TrackHelper.n(strA, 0.0d, arrayList);
            }
            JSONObject jSONObject5 = new JSONObject(map2);
            String string2 = jSONObject5.getString("_currency");
            str = string2 == null ? InitSecurityBridge.BLANK_STRING : string2;
            String string3 = jSONObject5.getString("addItems");
            if (string3 != null && string3.length() != 0) {
                org.json.JSONArray jSONArray3 = new org.json.JSONArray(string3);
                int length = jSONArray3.length();
                for (int i4 = 0; i4 < length; i4++) {
                    org.json.JSONObject jSONObject6 = jSONArray3.getJSONObject(i4);
                    String string4 = jSONObject6.getString("itemId");
                    String string5 = jSONObject6.getString("quantity");
                    String string6 = jSONObject6.getString("skuId");
                    String string7 = jSONObject6.getString("skuAttr");
                    kotlin.jvm.internal.i.e(string5, "quantity");
                    arrayList.add(new TrackHelper.FirebaseItem(string4, InitSecurityBridge.BLANK_STRING, str, 0.0d, Long.parseLong(string5), string6, string7));
                }
            }
            strA = str;
            if (arrayList.isEmpty()) {
                TrackHelper.n(strA, 0.0d, arrayList);
            }
        } catch (Exception e) {
            HashMap mapC = com.alibaba.sky.auth.user.pojo.a.c("CartFirebaseEvent", a8.a.a("trackAddToCartEvent error: ", e), new Object[0]);
            mapC.put("errorMsg", e.getMessage());
            ke.i.t("Page_Cart", "trackFirebaseAddToCartEvent_Error", mapC);
        }
    }

    @JvmStatic
    public static final void c(@Nullable JSONObject jSONObject) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-446710594")) {
            iSurgeon.surgeon$dispatch("-446710594", new Object[]{jSONObject});
            return;
        }
        if (jSONObject == null) {
            return;
        }
        try {
            Object obj = jSONObject.get("global");
            JSONObject jSONObject2 = obj instanceof JSONObject ? (JSONObject) obj : null;
            if (jSONObject2 == null) {
                return;
            }
            Object obj2 = jSONObject2.get("priceLogInfo");
            JSONObject jSONObject3 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
            if (jSONObject3 == null) {
                return;
            }
            Object obj3 = jSONObject3.get("cartPriceInfo");
            JSONObject jSONObject4 = obj3 instanceof JSONObject ? (JSONObject) obj3 : null;
            if (jSONObject4 == null) {
                return;
            }
            JSONArray jSONArray = jSONObject4.getJSONArray("summary");
            JSONArray jSONArray2 = jSONObject4.getJSONArray("summaryPriceInfo");
            ArrayList arrayList = new ArrayList();
            double d = 0.0d;
            if (jSONArray != null && jSONArray.size() > 0) {
                JSONObject jSONObject5 = jSONArray.getJSONObject(0);
                String string = jSONObject5.getString("summaryPrice");
                kotlin.jvm.internal.i.e(string, "summaryPrice");
                List listM = w.M(string, new String[]{"!"}, 0, 6);
                if (listM.size() >= 3) {
                    str = (String) listM.get(0);
                    kotlin.text.j jVarFind$default = Regex.find$default(new Regex("\\d+(\\.\\d+)?"), t.p((String) listM.get(2), ",", "."), 0, 2, (Object) null);
                    if (jVarFind$default != null) {
                        d = Double.parseDouble(jVarFind$default.getValue());
                    }
                } else {
                    str = InitSecurityBridge.BLANK_STRING;
                }
                JSONArray jSONArray3 = jSONObject5.getJSONArray("productPrice");
                if (jSONArray3 != null && jSONArray3.size() > 0) {
                    for (Object obj4 : jSONArray3) {
                        if (obj4 instanceof String) {
                            List listM2 = w.M((CharSequence) obj4, new String[]{"!"}, 0, 6);
                            if (!listM2.isEmpty()) {
                                arrayList.add(new TrackHelper.FirebaseItem((String) listM2.get(0), InitSecurityBridge.BLANK_STRING));
                            }
                        }
                    }
                }
                TrackHelper.n(str, d, arrayList);
                return;
            }
            if (jSONArray2 == null || jSONArray2.size() <= 0) {
                return;
            }
            JSONObject jSONObject6 = jSONArray2.getJSONObject(0);
            String string2 = jSONObject6 != null ? jSONObject6.getString("payCurrency") : null;
            if (string2 == null) {
                string2 = InitSecurityBridge.BLANK_STRING;
            }
            JSONArray jSONArray4 = jSONObject6 != null ? jSONObject6.getJSONArray("productPriceInfo") : null;
            if (jSONArray4 != null && jSONArray4.size() > 0) {
                JSONObject jSONObject7 = jSONArray4.getJSONObject(0);
                String string3 = jSONObject7.getString("productId");
                String string4 = jSONObject7.getString("discountPriceStr");
                String string5 = jSONObject7.getString("quantity");
                Matcher matcher = Pattern.compile("(\\d+(?:\\.\\d+)?)").matcher(string4);
                String strGroup = InitSecurityBridge.BLANK_STRING;
                while (matcher.find()) {
                    strGroup = matcher.group();
                    kotlin.jvm.internal.i.e(strGroup, "matcher.group()");
                }
                double d2 = Double.parseDouble(strGroup);
                kotlin.jvm.internal.i.e(string5, "quantity");
                d = Long.parseLong(string5) * d2;
                arrayList.add(new TrackHelper.FirebaseItem(string3, InitSecurityBridge.BLANK_STRING));
            }
            TrackHelper.n(string2, d, arrayList);
        } catch (Exception e) {
            l.c("CartFirebaseEvent", a8.a.a("trackItemAsyncEvent error: ", e), new Object[0]);
        }
    }

    public final String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "949068773")) {
            return (String) iSurgeon.surgeon$dispatch("949068773", new Object[]{this, str});
        }
        if (str == null || w.E(str)) {
            return InitSecurityBridge.BLANK_STRING;
        }
        try {
            String strDecode = URLDecoder.decode(str, StandardCharsets.UTF_8.name());
            kotlin.jvm.internal.i.e(strDecode, "decoded");
            List listM = w.M(strDecode, new String[]{"!"}, 0, 6);
            return listM.size() >= 2 ? (String) listM.get(1) : InitSecurityBridge.BLANK_STRING;
        } catch (Exception e) {
            l.c("CartFirebaseEvent", a8.a.a("extractCurrency error: ", e), new Object[0]);
            return InitSecurityBridge.BLANK_STRING;
        }
    }
}
