package oa;

import androidx.appcompat.widget.k;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(JSONObject jSONObject, String str, String str2, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1003981607")) {
            iSurgeon.surgeon$dispatch("-1003981607", new Object[]{str, str2, map, jSONObject});
            return;
        }
        if (i.f14428c == null) {
            return;
        }
        if (map == null) {
            map = k.b("exposureKw", str2);
        }
        if (jSONObject != null) {
            jSONObject.put("fromCache", "false");
            jSONObject.put("fromMemoryCache", "false");
            map.put("utLogMap", CodeInputView.EMPTY_TEXT + jSONObject);
        }
        if (za.b.f17439a.g()) {
            i.f(str, "Shading_Keyword_Show", map);
        } else {
            i.f(null, "Shading_Keyword_Show", map);
        }
    }

    public static void b(JSONObject jSONObject, String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1718304783")) {
            iSurgeon.surgeon$dispatch("1718304783", new Object[]{str, map, jSONObject});
        } else {
            a(jSONObject, null, str, map);
        }
    }
}
