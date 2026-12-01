package com.aliexpress.android.aehome.page.repo;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final String a(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1596466546")) {
            return (String) iSurgeon.surgeon$dispatch("1596466546", new Object[]{jSONObject});
        }
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString("source");
                if (string != null) {
                    if (string.length() <= 0) {
                        string = null;
                    }
                    if (string != null) {
                        return string;
                    }
                }
                String string2 = jSONObject.getString("target");
                if (string2 != null && string2.length() > 0) {
                    return string2;
                }
            } catch (Throwable th) {
                if (vw.e.a.f()) {
                    StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                    sb.append("[RtSession] extractServerModuleId threw: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                    System.out.println((Object) sb.toString());
                }
            }
        }
        return null;
    }

    public static final Map<String, String> b(f fVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "915786448")) {
            return (Map) iSurgeon.surgeon$dispatch("915786448", new Object[]{fVar, str});
        }
        Pair pair = new Pair("streamId", fVar.g());
        if (str == null) {
            str = fVar.d();
        }
        return i0.i(new Pair[]{pair, new Pair("moduleId", str), new Pair("requestModuleId", fVar.d()), new Pair("sceneId", fVar.f()), new Pair("hasTpp", String.valueOf(fVar.h() != null)), new Pair("hasCatNav", String.valueOf(fVar.b() != null)), new Pair("tppParams", fVar.h()), new Pair("categoryNavTppParams", fVar.b())});
    }
}
