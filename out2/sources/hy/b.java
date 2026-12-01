package hy;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final gy.e a(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1343001991")) {
            return (gy.e) iSurgeon.surgeon$dispatch("-1343001991", new Object[]{jSONObject, "shading_carousel", "carousel_interval"});
        }
        try {
            return new gy.e(jSONObject.getBooleanValue("shading_carousel"), jSONObject.getIntValue("carousel_interval"));
        } catch (Exception unused) {
            return new gy.e(false, 0);
        }
    }

    public static final List b(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "387270542")) {
            return (List) iSurgeon.surgeon$dispatch("387270542", new Object[]{jSONObject, "querys"});
        }
        try {
            return jSONObject.getJSONArray("querys");
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Map c(JSONObject jSONObject, String str) {
        Set<Map.Entry> setEntrySet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1523745720")) {
            return (Map) iSurgeon.surgeon$dispatch("-1523745720", new Object[]{jSONObject, str});
        }
        JSONObject jSONObjectD = d(jSONObject, str);
        if (jSONObjectD == null || (setEntrySet = jSONObjectD.entrySet()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            i.e(entry, "(k, v)");
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            String str3 = value instanceof String ? (String) value : null;
            Pair pair = str3 != null ? new Pair(str2, str3) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return i0.p(arrayList);
    }

    public static final JSONObject d(JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2020083401")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("2020083401", new Object[]{jSONObject, str});
        }
        try {
            return jSONObject.getJSONObject(str);
        } catch (Exception unused) {
            return null;
        }
    }
}
