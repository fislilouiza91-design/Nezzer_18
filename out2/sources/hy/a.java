package hy;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import gy.j;
import gy.k;
import gy.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final JSONObject a(@Nullable JSONObject jSONObject) {
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1894922739")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1894922739", new Object[]{this, jSONObject});
        }
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObjectD = b.d(jSONObject, "head");
        if (jSONObjectD != null && !i.a(jSONObjectD.getString("code"), "200")) {
            return null;
        }
        JSONObject jSONObjectD2 = b.d(jSONObject, "body");
        if (jSONObjectD2 != null) {
            jSONObject = jSONObjectD2;
        }
        try {
            jSONArray = jSONObject.getJSONArray("result");
        } catch (Exception unused) {
            jSONArray = null;
        }
        if (jSONArray == null || jSONArray.isEmpty()) {
            return null;
        }
        Object objJ = y.J(0, jSONArray);
        if (objJ instanceof JSONObject) {
            return (JSONObject) objJ;
        }
        return null;
    }

    @NotNull
    public final gy.g b(@NotNull JSONObject jSONObject) {
        ArrayList arrayList;
        k kVar;
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722301452")) {
            return (gy.g) iSurgeon.surgeon$dispatch("-722301452", new Object[]{this, jSONObject});
        }
        List listB = b.b(jSONObject);
        if (listB != null) {
            ArrayList<JSONObject> arrayList2 = new ArrayList();
            Iterator it = listB.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                JSONObject jSONObject2 = next instanceof JSONObject ? (JSONObject) next : null;
                if (jSONObject2 != null) {
                    arrayList2.add(jSONObject2);
                }
            }
            arrayList = new ArrayList(s.m(arrayList2));
            for (JSONObject jSONObject3 : arrayList2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1221459414")) {
                    lVar = (l) iSurgeon2.surgeon$dispatch("-1221459414", new Object[]{this, jSONObject3});
                } else {
                    String string = jSONObject3.getString("query");
                    String string2 = jSONObject3.getString("placeholder");
                    String string3 = jSONObject3.getString("color");
                    JSONObject jSONObjectD = b.d(jSONObject3, "image");
                    j jVar = jSONObjectD != null ? new j(jSONObjectD.getString(DialogData.ActionBtn.ACTION_URL), jSONObjectD.getString("width"), jSONObjectD.getString("height")) : null;
                    JSONObject jSONObjectD2 = b.d(jSONObject3, "traceInfo");
                    if (jSONObjectD2 != null) {
                        Map mapC = b.c(jSONObjectD2, "exposure");
                        Map mapC2 = b.c(jSONObjectD2, "click");
                        JSONObject jSONObjectD3 = b.d(jSONObjectD2, "utLogMap");
                        kVar = new k(mapC, mapC2, jSONObjectD3 != null ? new LinkedHashMap((Map) jSONObjectD3) : null);
                    } else {
                        kVar = null;
                    }
                    lVar = new l(string, string2, string3, jVar, kVar, false, false);
                }
                arrayList.add(lVar);
            }
        } else {
            arrayList = EmptyList.INSTANCE;
        }
        return new gy.g(arrayList, b.a(jSONObject));
    }
}
