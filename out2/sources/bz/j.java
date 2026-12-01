package bz;

import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import ec.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"bz/j$a", "Lcom/alibaba/aliexpress/gundam/ocean/netscene/GdmOceanNetScene;", InitSecurityBridge.BLANK_STRING, "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class a extends GdmOceanNetScene<String> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final Object parseResponse(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "837964524")) {
                return (String) iSurgeon.surgeon$dispatch("837964524", new Object[]{this, str});
            }
            kotlin.jvm.internal.i.f(str, "response");
            return str;
        }
    }

    @Override // bz.c
    public final void a(@NotNull hz.a aVar, @NotNull i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "853437486")) {
            iSurgeon.surgeon$dispatch("853437486", new Object[]{this, aVar, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "request");
        kotlin.jvm.internal.i.f(iVar, "callback");
        c(aVar, iVar);
    }

    @Override // bz.c
    public final void b(@NotNull hz.a aVar, @NotNull i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "192429822")) {
            iSurgeon.surgeon$dispatch("192429822", new Object[]{this, aVar, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "request");
        kotlin.jvm.internal.i.f(iVar, "callback");
        c(aVar, iVar);
    }

    public final void c(hz.a aVar, i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1732234808")) {
            iSurgeon.surgeon$dispatch("-1732234808", new Object[]{this, aVar, iVar});
            return;
        }
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdDataSource", ": ", "execute: alias=", sb);
            sbA.append(aVar.a());
            sbA.append(", appId=");
            sbA.append(aVar.b());
            sbA.append(", params=");
            sbA.append(aVar.c());
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        a aVar2 = new a(aVar.a(), aVar.a(), aVar.d(), NetType.POST);
        aVar2.setEnableThreadSwitchOpt(true);
        ISurgeon iSurgeon2 = $surgeonFlag;
        for (Map.Entry entry : (InstrumentAPI.support(iSurgeon2, "1783464249") ? (Map) iSurgeon2.surgeon$dispatch("1783464249", new Object[]{this, aVar}) : i0.i(new Pair[]{new Pair("appId", aVar.b()), new Pair("params", JSON.toJSONString(aVar.c()))})).entrySet()) {
            aVar2.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        if (GdmNetConfig.e().l()) {
            com.alibaba.aliexpress.gundam.ocean.netscene.i.b().onPreExecute(aVar2);
        }
        try {
            Object objB = oc.b.a.a().b(aVar2);
            String strD = d(aVar2);
            JSONObject object = objB instanceof JSONObject ? (JSONObject) objB : objB instanceof String ? JSON.parseObject((String) objB) : null;
            if (object == null) {
                if (ky.b.a.b()) {
                    ky.b.a("RcmdDataSource");
                }
                iVar.a(-1, null, InitSecurityBridge.BLANK_STRING, "response parse failed");
                return;
            }
            JSONObject jSONObjectE = e(object);
            if (ky.b.a.b()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(ky.b.a("RcmdDataSource"));
                sb2.append(": ");
                StringBuilder sb3 = new StringBuilder();
                sb3.append("execute success: traceId=");
                sb3.append(strD);
                sb3.append(", bodyKeys=");
                sb3.append(object.keySet());
                sb3.append(", pageKeys=");
                sb3.append(jSONObjectE != null ? jSONObjectE.keySet() : null);
                sb2.append(sb3.toString());
                System.out.println((Object) sb2.toString());
            }
            iVar.a(0, jSONObjectE, strD, InitSecurityBridge.BLANK_STRING);
        } catch (Exception e) {
            if (ky.b.a.b()) {
                ky.b.a("RcmdDataSource");
                e.getMessage();
            }
            String message = e.getMessage();
            if (message == null) {
                message = InitSecurityBridge.BLANK_STRING;
            }
            iVar.a(-1, null, InitSecurityBridge.BLANK_STRING, message);
        } catch (GdmBaseException e2) {
            if (ky.b.a.b()) {
                ky.b.a("RcmdDataSource");
                e2.getMessage();
            }
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = InitSecurityBridge.BLANK_STRING;
            }
            iVar.a(-1, null, InitSecurityBridge.BLANK_STRING, message2);
        } catch (GdmServerStatusException e3) {
            if (ky.b.a.b()) {
                ky.b.a("RcmdDataSource");
                e3.getMessage();
            }
            int i = e3.code;
            String message3 = e3.getMessage();
            if (message3 == null) {
                message3 = InitSecurityBridge.BLANK_STRING;
            }
            iVar.a(i, null, InitSecurityBridge.BLANK_STRING, message3);
        }
    }

    public final String d(a aVar) {
        com.alibaba.aliexpress.gundam.ocean.netscene.d dVar;
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-66114282")) {
            return (String) iSurgeon.surgeon$dispatch("-66114282", new Object[]{this, aVar});
        }
        try {
            com.alibaba.aliexpress.gundam.ocean.netscene.b bVar = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) aVar).rr;
            String str = (bVar == null || (dVar = bVar.b) == null || (lVar = dVar.b) == null) ? null : lVar.n;
            return str == null ? InitSecurityBridge.BLANK_STRING : str;
        } catch (Exception unused) {
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    public final JSONObject e(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1374950661")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1374950661", new Object[]{this, jSONObject});
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("body");
        if (jSONObject2 != null) {
            jSONObject = jSONObject2;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("result");
        if (jSONArray != null && !jSONArray.isEmpty()) {
            return jSONArray.getJSONObject(0);
        }
        if (ky.b.a.b()) {
            System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "RcmdDataSource", ": unwrapTppResponse: result array missing or empty, fallback to body"));
        }
        return jSONObject;
    }
}
