package com.aliexpress.android.globalhouyiadapter.view.ahetool;

import aj1.j;
import android.net.Uri;
import android.text.TextUtils;
import c40.l;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.pojo.EmptyBody;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.service.task.task.BusinessResult;
import d61.e;
import d61.f;
import ec.g;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.v;
import okhttp3.x;
import okhttp3.y;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHERunCurlEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_RUNCURL = 5289015006744084210L;

    public class a implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ HashMap a;

        public a(HashMap map) {
            this.a = map;
        }

        public final void onBusinessResult(BusinessResult businessResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-502101730")) {
                iSurgeon.surgeon$dispatch("-502101730", new Object[]{this, businessResult});
                return;
            }
            HashMap map = this.a;
            if (businessResult == null) {
                j.e("p4pClickFail", map);
                return;
            }
            if (businessResult.isSuccessful()) {
                j.e("p4pClickSuccess", map);
                return;
            }
            if (businessResult.getException() != null && businessResult.getException().getMessage() != null) {
                map.put("error", businessResult.getException().getMessage());
            }
            j.e("p4pClickFail", map);
        }
    }

    public static class b extends va0.a<EmptyBody> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final String getCustomUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1727308697") ? (String) iSurgeon.surgeon$dispatch("1727308697", new Object[]{this}) : super/*com.alibaba.aliexpress.gundam.ocean.netscene.e*/.getCustomUrl();
        }

        public final g getExtraHeaders() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1267055469") ? (g) iSurgeon.surgeon$dispatch("1267055469", new Object[]{this}) : g.f(new String[]{"ali_did", Uri.encode(ne.a.c(com.aidc.immortal.a.a))});
        }

        public final void setCustomUrl(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "41757181")) {
                iSurgeon.surgeon$dispatch("41757181", new Object[]{this, str});
            } else {
                super/*com.alibaba.aliexpress.gundam.ocean.netscene.e*/.setCustomUrl(AHERunCurlEventHandler.checkUrl(str));
            }
        }
    }

    public static String checkUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1017269769")) {
            return (String) iSurgeon.surgeon$dispatch("-1017269769", new Object[]{str});
        }
        if (str == null) {
            return InitSecurityBridge.BLANK_STRING;
        }
        if (!str.startsWith("http")) {
            str = str.startsWith("//") ? "https:".concat(str) : "https://".concat(str);
        }
        return str.trim();
    }

    private String getBaseUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1334336216")) {
            return (String) iSurgeon.surgeon$dispatch("1334336216", new Object[]{this, str});
        }
        return str.contains("?") ? str.substring(0, str.indexOf("?")) : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object lambda$requestHttp$0(boolean z, String str, String str2, HashMap map, f.b bVar) {
        y yVarB;
        try {
            x xVar = new x();
            if (z) {
                JSONObject jSONObject = new JSONObject(parseQueryString(str));
                v.f.getClass();
                v vVarB = v.a.b("application/json");
                String string = jSONObject.toString();
                c0.a.getClass();
                i.f(string, "content");
                b0 b0VarA = c0.a.a(string, vVarB);
                y.a aVar = new y.a();
                aVar.g(getBaseUrl(str));
                aVar.a("ali_did", str2);
                aVar.e(NetType.POST, b0VarA);
                yVarB = aVar.b();
            } else {
                y.a aVar2 = new y.a();
                aVar2.g(str);
                aVar2.e(NetType.GET, (c0) null);
                yVarB = aVar2.b();
            }
            d0 d0VarExecute = xVar.a(yVarB).execute();
            if (d0VarExecute.h()) {
                map.put(INoCaptchaComponent.status, "success");
                j.e("AHERunCurlEvent", map);
            } else {
                map.put(INoCaptchaComponent.status, "fail");
                String str3 = d0VarExecute.d;
                if (str3 != null) {
                    map.put("errorMsg", str3);
                }
                j.e("AHERunCurlEvent", map);
            }
            d0VarExecute.close();
        } catch (Throwable th) {
            l.b("AHERunCurlEvent_TryCatch", th);
        }
        return null;
    }

    public static void p4pClick(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1111137908")) {
            iSurgeon.surgeon$dispatch("1111137908", new Object[]{str});
            return;
        }
        if (str == null) {
            HashMap map = new HashMap();
            map.put("popTrackTag", "true");
            j.e("DetailP4P_URLNull", map);
            return;
        }
        try {
            HashMap map2 = new HashMap();
            map2.put(DialogData.ActionBtn.ACTION_URL, str);
            map2.put("popTrackTag", "true");
            map2.put("did", ne.a.c(com.aidc.immortal.a.a));
            j.e("p4pClick", map2);
            b bVar = new b(null);
            bVar.setCustomUrl(str);
            bVar.asyncRequest(new a(map2));
        } catch (Exception e) {
            l.a("p4pClick", e);
        }
    }

    private Map<String, Object> parseQueryString(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1030496289")) {
            return (Map) iSurgeon.surgeon$dispatch("-1030496289", new Object[]{this, str});
        }
        HashMap map = new HashMap();
        String query = Uri.parse(str).getQuery();
        if (query != null && !query.isEmpty()) {
            for (String str2 : query.split("&")) {
                String[] strArrSplit = str2.split("=", 2);
                map.put(strArrSplit[0], strArrSplit.length > 1 ? strArrSplit[1] : InitSecurityBridge.BLANK_STRING);
            }
        }
        return map;
    }

    private void requestHttp(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-965182269")) {
            iSurgeon.surgeon$dispatch("-965182269", new Object[]{this, jSONObject});
            return;
        }
        try {
            final HashMap map = new HashMap();
            map.put("popTrackTag", "true");
            if (jSONObject != null && !jSONObject.isEmpty()) {
                final String strCheckUrl = checkUrl(jSONObject.getString("requestUrl"));
                final boolean zBooleanValue = jSONObject.getBoolean("isPost").booleanValue();
                if (TextUtils.isEmpty(strCheckUrl)) {
                    map.put(INoCaptchaComponent.status, "paramsError");
                    map.put("args", jSONObject.toString());
                    j.e("AHERunCurlEvent", map);
                    return;
                }
                String strC = ne.a.c(com.aidc.immortal.a.a);
                if (TextUtils.isEmpty(strC)) {
                    map.put(INoCaptchaComponent.status, "emptyUtdid");
                    map.put("args", jSONObject.toString());
                    j.e("AHERunCurlEvent", map);
                } else {
                    map.put(InitSecurityBridge.ARGS_UTDID, strC);
                }
                final String strEncode = Uri.encode(strC);
                e.b().b(new f.a() { // from class: d40.b
                    public final Object run(f.b bVar) {
                        HashMap map2 = map;
                        return this.a.lambda$requestHttp$0(zBooleanValue, strCheckUrl, strEncode, map2, (f.e) bVar);
                    }
                });
                map.put(INoCaptchaComponent.status, "httpSend");
                j.e("AHERunCurlEvent", map);
                return;
            }
            map.put(INoCaptchaComponent.status, "paramsError");
            map.put("args", "null");
            j.e("AHERunCurlEvent", map);
        } catch (Throwable th) {
            l.b("AHERunCurlEvent_TryCatch", th);
        }
    }

    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1255436814")) {
            iSurgeon.surgeon$dispatch("-1255436814", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (objArr == null || objArr.length < 1) {
            return;
        }
        if (objArr.length >= 3) {
            Object obj = objArr[1];
            if ((obj instanceof String) && (objArr[2] instanceof JSONObject)) {
                if (TextUtils.equals((String) obj, "requestHttp")) {
                    requestHttp((JSONObject) objArr[2]);
                    return;
                }
                return;
            }
        }
        Object obj2 = objArr[0];
        if (obj2 instanceof String) {
            p4pClick((String) obj2);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1379134544")) {
            iSurgeon.surgeon$dispatch("1379134544", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
