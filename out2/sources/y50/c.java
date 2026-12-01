package y50;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.List;
import java.util.Map;
import kotlin.collections.y;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @Nullable
    public final JSONObject a(@Nullable JSONObject jSONObject, @NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "503482923")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("503482923", new Object[]{this, jSONObject, list});
        }
        kotlin.jvm.internal.i.f(list, "skuCompNames");
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject(AHEWrapperView.DATA) : null;
        if (jSONObject2 != null) {
            for (String str : list) {
                Map innerMap = jSONObject2.getInnerMap();
                kotlin.jvm.internal.i.e(innerMap, "dataJson.innerMap");
                for (Map.Entry entry : innerMap.entrySet()) {
                    Object key = entry.getKey();
                    kotlin.jvm.internal.i.e(key, "entry.key");
                    if (w.u((CharSequence) key, str, false)) {
                        Object value = entry.getValue();
                        JSONObject jSONObject3 = value instanceof JSONObject ? (JSONObject) value : null;
                        JSONObject jSONObject4 = jSONObject3 != null ? jSONObject3.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) : null;
                        JSONObject jSONObject5 = jSONObject4 != null ? jSONObject4.getJSONObject("extraInfo") : null;
                        if (jSONObject5 != null) {
                            return jSONObject5;
                        }
                    }
                }
            }
        }
        return null;
    }

    @Nullable
    public final JSONArray b(@Nullable JSONObject jSONObject, @NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1223665944")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("1223665944", new Object[]{this, jSONObject, list});
        }
        kotlin.jvm.internal.i.f(list, "skuCompNames");
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject(AHEWrapperView.DATA) : null;
        if (jSONObject2 != null) {
            for (String str : list) {
                Map innerMap = jSONObject2.getInnerMap();
                kotlin.jvm.internal.i.e(innerMap, "dataJson.innerMap");
                for (Map.Entry entry : innerMap.entrySet()) {
                    Object key = entry.getKey();
                    kotlin.jvm.internal.i.e(key, "entry.key");
                    if (w.u((CharSequence) key, str, false)) {
                        Object value = entry.getValue();
                        JSONObject jSONObject3 = value instanceof JSONObject ? (JSONObject) value : null;
                        JSONObject jSONObject4 = jSONObject3 != null ? jSONObject3.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) : null;
                        JSONArray jSONArray = jSONObject4 != null ? jSONObject4.getJSONArray("skuProperties") : null;
                        if (jSONArray != null) {
                            return jSONArray;
                        }
                    }
                }
            }
        }
        return null;
    }

    @Nullable
    public final h c(@NotNull String str, @Nullable String str2) {
        JSONObject jSONObject;
        String str3;
        String str4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1015934102")) {
            return (h) iSurgeon.surgeon$dispatch("1015934102", new Object[]{this, str, str2});
        }
        kotlin.jvm.internal.i.f(str, "rawJson");
        try {
            JSONObject object = JSON.parseObject(str);
            if (object != null && (jSONObject = object.getJSONObject("result")) != null) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("global");
                JSONObject jSONObject3 = jSONObject2 != null ? jSONObject2.getJSONObject("bizContext") : null;
                String string = jSONObject3 != null ? jSONObject3.getString("chunkType") : null;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (!InstrumentAPI.support(iSurgeon2, "68433179")) {
                    if (str2 != null && str2.length() != 0) {
                        List listM = w.M(str2, new String[]{"|"}, 0, 6);
                        if (listM.size() > 1) {
                            str4 = (String) y.P(listM);
                        }
                        return new h(jSONObject, string, str3, jSONObject3, jSONObject2);
                    }
                    str3 = null;
                    return new h(jSONObject, string, str3, jSONObject3, jSONObject2);
                }
                str4 = (String) iSurgeon2.surgeon$dispatch("68433179", new Object[]{this, str2});
                str3 = str4;
                return new h(jSONObject, string, str3, jSONObject3, jSONObject2);
            }
        } catch (Exception e) {
            if (str.length() > 200) {
                String strSubstring = str.substring(0, 200);
                kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                str = strSubstring.concat("...");
            }
            System.err.println("[ChunkDataParser] parse failed: " + e.getClass().getSimpleName() + '(' + e.getMessage() + "), resultMsg=" + str2 + ", rawJson=" + str);
        }
        return null;
    }
}
