package e90;

import b80.d;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import d80.i;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.g;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final d a;

    public a(@NotNull d dVar) {
        this.a = dVar;
    }

    @Nullable
    public final i a(@Nullable JSONObject jSONObject, @NotNull LinkedHashMap linkedHashMap) {
        CharSequence charSequence;
        Object obj;
        String str;
        JSONObject jSONObject2;
        boolean z;
        boolean z2 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1581029093")) {
            return (i) iSurgeon.surgeon$dispatch("1581029093", new Object[]{this, linkedHashMap, jSONObject});
        }
        d dVar = this.a;
        if (!dVar.b()) {
            return null;
        }
        String str2 = (String) linkedHashMap.get("pageFrom");
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!(InstrumentAPI.support(iSurgeon2, "-1636451086") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1636451086", new Object[]{this, str2})).booleanValue() : str2.equals("cart") || str2.equals("addon"))) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (!(InstrumentAPI.support(iSurgeon3, "1807926315") ? ((Boolean) iSurgeon3.surgeon$dispatch("1807926315", new Object[]{this, linkedHashMap})).booleanValue() : (!dVar.a() || (charSequence = (CharSequence) linkedHashMap.get("_orderFlashData")) == null || charSequence.length() == 0) ? false : true)) {
                return null;
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "601651159")) {
                return (i) iSurgeon4.surgeon$dispatch("601651159", new Object[]{this, linkedHashMap});
            }
            String str3 = (String) linkedHashMap.get("_orderFlashData");
            if (str3 == null) {
                return null;
            }
            try {
                obj = Result.constructor-impl(JSON.parseObject(URLDecoder.decode(str3, "UTF-8")));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            JSONObject jSONObject3 = (JSONObject) obj;
            if (jSONObject3 == null) {
                return null;
            }
            boolean zA = kotlin.jvm.internal.i.a(jSONObject3.getString("choice"), "true");
            return new i(jSONObject3, new ArrayList(), zA, true, "pdp", (String) linkedHashMap.get("quantity"), jSONObject3, (String) linkedHashMap.get("storeName"));
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "275855679")) {
            return (i) iSurgeon5.surgeon$dispatch("275855679", new Object[]{this, linkedHashMap, jSONObject});
        }
        if (jSONObject == null || (str = (String) linkedHashMap.get("shopcartIds")) == null) {
            return null;
        }
        List listM = w.M(str, new String[]{","}, 0, 6);
        ArrayList arrayList = new ArrayList(s.m(listM));
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(w.X((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((String) obj2).length() > 0) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.isEmpty() || (jSONObject2 = jSONObject.getJSONObject("itemInfos")) == null || jSONObject2.size() == 0) {
            return null;
        }
        try {
            Iterator it2 = jSONObject2.keySet().iterator();
            z = true;
            while (it2.hasNext()) {
                try {
                    JSONObject jSONObject4 = jSONObject2.getJSONObject((String) it2.next());
                    String string = jSONObject4 != null ? jSONObject4.getString("ceilingTag") : null;
                    if (!kotlin.jvm.internal.i.a(string, "group_choice")) {
                        z2 = false;
                    }
                    if (!kotlin.jvm.internal.i.a(string, "local")) {
                        z = false;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Result.constructor-impl(g.a(th));
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th3) {
            th = th3;
            z = true;
        }
        return new i(jSONObject, y.j0(arrayList2), z2, z, "cart", null, null, null);
    }
}
