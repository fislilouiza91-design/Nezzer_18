package zq;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.netscene.e;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.utils.j;
import com.aliexpress.android.globalhouyiadapter.service.AsacHolder;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.Pack;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import ec.l;
import hc.f;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import mtopsdk.mtop.domain.MtopResponse;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:16:0x002c A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #0 {all -> 0x0024, blocks: (B:8:0x001d, B:10:0x0021, B:16:0x002c, B:19:0x0040, B:21:0x0046, B:23:0x0051, B:25:0x005a, B:27:0x0066, B:29:0x0073, B:31:0x007d, B:33:0x0084, B:35:0x008a, B:36:0x008b, B:38:0x009c, B:42:0x00a2), top: B:47:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:29:0x0073 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:8:0x001d, B:10:0x0021, B:16:0x002c, B:19:0x0040, B:21:0x0046, B:23:0x0051, B:25:0x005a, B:27:0x0066, B:29:0x0073, B:31:0x007d, B:33:0x0084, B:35:0x008a, B:36:0x008b, B:38:0x009c, B:42:0x00a2), top: B:47:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    /* JADX WARN: Code duplicated, block: B:38:0x009c A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:8:0x001d, B:10:0x0021, B:16:0x002c, B:19:0x0040, B:21:0x0046, B:23:0x0051, B:25:0x005a, B:27:0x0066, B:29:0x0073, B:31:0x007d, B:33:0x0084, B:35:0x008a, B:36:0x008b, B:38:0x009c, B:42:0x00a2), top: B:47:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a1  */
    public final void a(gb0.a aVar, JSONObject jSONObject) {
        com.alibaba.aliexpress.gundam.ocean.netscene.d dVar;
        Object obj;
        MtopResponse mtopResponse;
        String str;
        Object obj2;
        MtopResponse mtopResponse2;
        Object objValueOf;
        MtopResponse mtopResponse3;
        String str2;
        byte[] bytedata;
        Map headerFields;
        List list;
        int length = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-361609779")) {
            iSurgeon.surgeon$dispatch("-361609779", new Object[]{this, aVar, jSONObject});
            return;
        }
        if (aVar != null) {
            try {
                com.alibaba.aliexpress.gundam.ocean.netscene.b bVar = ((e) aVar).rr;
                if (bVar != null) {
                    dVar = bVar.b;
                } else {
                    dVar = null;
                }
                if (dVar == null) {
                    return;
                }
                jSONObject.put("N_RepTimestamp", Long.valueOf(System.currentTimeMillis()));
                mtopResponse = dVar.c;
                str = InitSecurityBridge.BLANK_STRING;
                if (mtopResponse != null || (headerFields = mtopResponse.getHeaderFields()) == null || (list = (List) headerFields.get("eagleeye-traceid")) == null || list.isEmpty()) {
                    obj2 = InitSecurityBridge.BLANK_STRING;
                } else {
                    obj2 = list.get(0);
                    i.e(obj2, "it[0]");
                }
                jSONObject.put("traceId", obj2);
                mtopResponse2 = dVar.c;
                if (mtopResponse2 != null) {
                    objValueOf = Integer.valueOf(mtopResponse2.getResponseCode());
                } else {
                    objValueOf = InitSecurityBridge.BLANK_STRING;
                }
                jSONObject.put("responseCode", objValueOf);
                mtopResponse3 = dVar.c;
                if (mtopResponse3 != null && (bytedata = mtopResponse3.getBytedata()) != null) {
                    length = bytedata.length;
                }
                jSONObject.put("key_size", Integer.valueOf(length));
                l lVar = dVar.b;
                str2 = lVar != null ? lVar.c : null;
                if (str2 == null) {
                    str = str2;
                }
                jSONObject.put("connectType", str);
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            dVar = null;
            if (dVar == null) {
                return;
            }
            jSONObject.put("N_RepTimestamp", Long.valueOf(System.currentTimeMillis()));
            mtopResponse = dVar.c;
            str = InitSecurityBridge.BLANK_STRING;
            if (mtopResponse != null) {
                obj2 = InitSecurityBridge.BLANK_STRING;
            } else {
                obj2 = InitSecurityBridge.BLANK_STRING;
            }
            jSONObject.put("traceId", obj2);
            mtopResponse2 = dVar.c;
            if (mtopResponse2 != null) {
                objValueOf = Integer.valueOf(mtopResponse2.getResponseCode());
            } else {
                objValueOf = InitSecurityBridge.BLANK_STRING;
            }
            jSONObject.put("responseCode", objValueOf);
            mtopResponse3 = dVar.c;
            if (mtopResponse3 != null) {
                length = bytedata.length;
            }
            jSONObject.put("key_size", Integer.valueOf(length));
            l lVar2 = dVar.b;
            if (lVar2 != null) {
            }
            if (str2 == null) {
                str = str2;
            }
            jSONObject.put("connectType", str);
            obj = Result.constructor-impl(kotlin.l.a);
        }
        Result.exceptionOrNull-impl(obj);
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0212  */
    public final void b(@Nullable JSONObject jSONObject, @Nullable a aVar, @Nullable a aVar2) {
        boolean z;
        d dVar;
        ec.g gVar;
        ec.g gVarC;
        String string;
        gb0.a aVar3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-862610754")) {
            iSurgeon.surgeon$dispatch("-862610754", new Object[]{this, jSONObject, aVar, aVar2});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zBooleanValue = InstrumentAPI.support(iSurgeon2, "690016517") ? ((Boolean) iSurgeon2.surgeon$dispatch("690016517", new Object[]{this, jSONObject})).booleanValue() : jSONObject != null ? jSONObject.getBooleanValue("isMajorRequest") : false;
        if ((jSONObject != null ? jSONObject.getString("api") : null) == null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ok", Boolean.FALSE);
            aVar2.a(jSONObject2);
            return;
        }
        if (j.a.f()) {
            com.aliexpress.adc.utils.d.f("request mtop: " + jSONObject.toJSONString());
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "114978930")) {
            aVar3 = (gb0.a) iSurgeon3.surgeon$dispatch("114978930", new Object[]{this, jSONObject});
            z = zBooleanValue;
        } else {
            boolean booleanValue = jSONObject.getBooleanValue("needLogin");
            boolean booleanValue2 = jSONObject.getBooleanValue("needMteeHeader");
            String string2 = jSONObject.getString(AsacHolder.ASAC);
            if (!TextUtils.isEmpty(string2)) {
                booleanValue2 = true;
            }
            boolean booleanValue3 = jSONObject.getBooleanValue("combineRequest");
            boolean booleanValue4 = jSONObject.getBooleanValue("needAlipayToken");
            String string3 = jSONObject.getString("prefetchKey");
            String string4 = jSONObject.getString("type");
            if (string4 == null || !string4.equalsIgnoreCase(NetType.GET)) {
                string4 = NetType.POST;
            }
            String string5 = jSONObject.getString("api");
            String string6 = jSONObject.getString("v");
            JSONObject jSONObject3 = jSONObject.getJSONObject(AHEWrapperView.DATA);
            String str = string4;
            HashMap map = new HashMap();
            if (jSONObject3 != null) {
                for (Object obj : jSONObject3.keySet()) {
                    string5 = string5;
                    zBooleanValue = zBooleanValue;
                    i.d(obj, "null cannot be cast to non-null type kotlin.String");
                    String str2 = (String) obj;
                    Object obj2 = jSONObject3.get(str2);
                    jSONObject3 = jSONObject3;
                    map.put(str2, String.valueOf(obj2));
                    if (TextUtils.isEmpty(string2) && str2.equalsIgnoreCase(AsacHolder.ASAC) && !TextUtils.isEmpty(String.valueOf(obj2))) {
                        string2 = String.valueOf(obj2);
                        booleanValue2 = true;
                    }
                }
            }
            String str3 = string5;
            z = zBooleanValue;
            if (!TextUtils.isEmpty(string2)) {
                i.e(string2, "asacKeyValue");
                map.put(AsacHolder.ASAC, string2);
            }
            if (booleanValue4) {
                String apdidToken = APSecuritySdk.getInstance(com.aidc.immortal.a.a).getApdidToken();
                i.e(apdidToken, "getInstance(ApplicationC….getContext()).apdidToken");
                if (!TextUtils.isEmpty(apdidToken)) {
                    map.put("alipayToken", apdidToken);
                }
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1380850109")) {
                gVarC = (ec.g) iSurgeon4.surgeon$dispatch("-1380850109", new Object[]{this, jSONObject});
            } else {
                JSONObject jSONObject4 = jSONObject.getJSONObject("ext_headers");
                if (jSONObject4 != null) {
                    ec.g.a aVar4 = new ec.g.a();
                    for (Map.Entry entry : jSONObject4.entrySet()) {
                        aVar4.a((String) entry.getKey(), entry.getValue().toString());
                    }
                    gVarC = aVar4.c();
                } else {
                    gVar = null;
                }
                dVar = new d(str3, string6, str, booleanValue, booleanValue2, map, gVar);
                b.b(dVar);
                dVar.setNeedCombineDuplicatedReqs(booleanValue3);
                dVar.b(string3);
                string = jSONObject.getString("mpHost");
                if (!TextUtils.isEmpty(string)) {
                    dVar.setHost(string);
                }
                aVar3 = dVar;
            }
            gVar = gVarC;
            dVar = new d(str3, string6, str, booleanValue, booleanValue2, map, gVar);
            b.b(dVar);
            dVar.setNeedCombineDuplicatedReqs(booleanValue3);
            dVar.b(string3);
            string = jSONObject.getString("mpHost");
            if (!TextUtils.isEmpty(string)) {
                dVar.setHost(string);
            }
            aVar3 = dVar;
        }
        f fVar = new f(0);
        Pack pack = new Pack();
        pack.put("successCallback", aVar);
        pack.put("failureCallback", aVar2);
        pack.put("netscene", aVar3);
        pack.put("isMajorRequest", Boolean.valueOf(z));
        fVar.i(pack);
        fVar.k(aVar3).j(false).h(this, true);
        fb0.a.a().executeTask(fVar.f());
    }

    public final void onBusinessResult(@Nullable BusinessResult businessResult) {
        Object obj;
        kotlin.l lVar;
        com.alibaba.aliexpress.gundam.ocean.netscene.b bVar;
        com.alibaba.aliexpress.gundam.ocean.netscene.d dVar;
        MtopResponse mtopResponse;
        byte[] bytedata;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-710055548")) {
            iSurgeon.surgeon$dispatch("-710055548", new Object[]{this, businessResult});
            return;
        }
        Integer numValueOf = businessResult != null ? Integer.valueOf(businessResult.id) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-690074571")) {
                iSurgeon2.surgeon$dispatch("-690074571", new Object[]{this, businessResult});
                return;
            }
            Object obj2 = businessResult.get("successCallback");
            a aVar = obj2 instanceof a ? (a) obj2 : null;
            Object obj3 = businessResult.get("failureCallback");
            a aVar2 = obj3 instanceof a ? (a) obj3 : null;
            try {
                gb0.a aVar3 = (gb0.a) businessResult.get("netscene");
                if (businessResult.mResultCode != 0) {
                    z = false;
                }
                if (j.a.f()) {
                    com.aliexpress.adc.utils.d.f("mtop request succeed: " + z);
                }
                if (z) {
                    JSONObject jSONObject = new JSONObject();
                    a(aVar3, jSONObject);
                    jSONObject.put("response", (aVar3 == null || (bVar = ((e) aVar3).rr) == null || (dVar = bVar.b) == null || (mtopResponse = dVar.c) == null || (bytedata = mtopResponse.getBytedata()) == null) ? null : new String(bytedata, kotlin.text.d.b));
                    jSONObject.put("ok", Boolean.TRUE);
                    if (aVar != null) {
                        aVar.a(jSONObject);
                        lVar = kotlin.l.a;
                    } else {
                        lVar = null;
                    }
                } else {
                    String resultMsg = businessResult.getResultMsg();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("ok", Boolean.FALSE);
                    jSONObject2.put(INoCaptchaComponent.errorCode, Integer.valueOf(businessResult.mResultCode));
                    jSONObject2.put("errorMsg", resultMsg);
                    jSONObject2.put("N_RepTimestamp", Long.valueOf(System.currentTimeMillis()));
                    if (aVar2 != null) {
                        aVar2.a(jSONObject2);
                    }
                    com.aliexpress.adc.utils.d.f("mtop request failed");
                    lVar = kotlin.l.a;
                }
                obj = Result.constructor-impl(lVar);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.adc.utils.d.l("Mtop" + th2);
                if (aVar2 != null) {
                    aVar2.a(null);
                }
            }
        }
    }
}
