package ts;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.globalhouyiadapter.service.AsacHolder;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.ahe.jscore.uniapi.util.AHEUniAPIUtil;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.Pack;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import hc.f;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.l;
import mtopsdk.mtop.domain.MtopResponse;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();

    /* JADX WARN: Code duplicated, block: B:53:0x00cb  */
    public static final void a(BusinessResult businessResult) {
        Object obj;
        l lVar;
        String string;
        com.alibaba.aliexpress.gundam.ocean.netscene.b bVar;
        com.alibaba.aliexpress.gundam.ocean.netscene.d dVar;
        com.alibaba.aliexpress.gundam.ocean.netscene.b bVar2;
        com.alibaba.aliexpress.gundam.ocean.netscene.d dVar2;
        MtopResponse mtopResponse;
        MtopResponse.ResponseSource source;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1498119175")) {
            iSurgeon.surgeon$dispatch("-1498119175", new Object[]{a, businessResult});
            return;
        }
        Object obj2 = businessResult.get("successCallback");
        if (!(obj2 instanceof a)) {
            obj2 = null;
        }
        a aVar = (a) obj2;
        Object obj3 = businessResult.get("apinInfo");
        if (!(obj3 instanceof JSONObject)) {
            obj3 = null;
        }
        JSONObject jSONObject = (JSONObject) obj3;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            gb0.a aVar2 = (gb0.a) businessResult.get("netscene");
            if (businessResult.mResultCode != 0) {
                z = false;
            }
            Object data = businessResult.getData();
            bt.b bVar3 = bt.b.a;
            if (bVar3.b()) {
                bVar3.a("mtop request successd: " + z);
            }
            if (z) {
                JSONObject jSONObject2 = new JSONObject();
                if (data instanceof String) {
                    jSONObject2.put(AHEWrapperView.DATA, JSON.parseObject((String) data));
                }
                if (aVar2 == null || (bVar2 = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) aVar2).rr) == null || (dVar2 = bVar2.b) == null || (mtopResponse = dVar2.c) == null || (source = mtopResponse.getSource()) == null || (string = source.toString()) == null) {
                    string = MtopResponse.ResponseSource.NETWORK_REQUEST.toString();
                }
                jSONObject2.put("source", string);
                jSONObject2.put("ok", Boolean.TRUE);
                if (aVar != null) {
                    aVar.a(jSONObject2, jSONObject, (aVar2 == null || (bVar = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) aVar2).rr) == null || (dVar = bVar.b) == null) ? null : dVar.c);
                    lVar = l.a;
                } else {
                    lVar = null;
                }
            } else {
                String resultMsg = businessResult.getResultMsg();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("ok", Boolean.FALSE);
                jSONObject3.put(INoCaptchaComponent.errorCode, Integer.valueOf(businessResult.mResultCode));
                jSONObject3.put("errorMsg", resultMsg);
                if (aVar != null) {
                    aVar.a(jSONObject3, jSONObject, null);
                    lVar = l.a;
                } else {
                    lVar = null;
                }
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.d("Mtop", th2, new Object[0]);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("ok", Boolean.FALSE);
            if (aVar != null) {
                aVar.a(jSONObject4, jSONObject, null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x021b  */
    @JvmStatic
    public static final void b(@Nullable JSONObject jSONObject, @Nullable AHEUniAPIUtil.b bVar) {
        c cVar;
        ec.g gVarC;
        String string;
        gb0.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1089932046")) {
            iSurgeon.surgeon$dispatch("1089932046", new Object[]{jSONObject, bVar});
            return;
        }
        e eVar = a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zBooleanValue = InstrumentAPI.support(iSurgeon2, "-1978382399") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1978382399", new Object[]{eVar, jSONObject})).booleanValue() : jSONObject.getBooleanValue("isMajorRequest");
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject.getString("api") == null) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("ok", Boolean.FALSE);
            bVar.a(jSONObject3, jSONObject2, null);
            return;
        }
        bt.b bVar2 = bt.b.a;
        if (bVar2.b()) {
            bVar2.a("request mtop: " + jSONObject.toJSONString());
        }
        b bVarA = ps.a.a.a();
        if (i.a(bVarA != null ? Boolean.valueOf(bVarA.a()) : null, Boolean.TRUE)) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1075098422")) {
            aVar = (gb0.a) iSurgeon3.surgeon$dispatch("1075098422", new Object[]{eVar, jSONObject});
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
            JSONObject jSONObject4 = jSONObject.getJSONObject(AHEWrapperView.DATA);
            String str = string4;
            HashMap map = new HashMap();
            if (jSONObject4 != null) {
                for (Object obj : jSONObject4.keySet()) {
                    if (obj == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    e eVar2 = eVar;
                    String str2 = (String) obj;
                    Object obj2 = jSONObject4.get(str2);
                    JSONObject jSONObject5 = jSONObject4;
                    map.put(str2, String.valueOf(obj2));
                    if (TextUtils.isEmpty(string2) && str2.equalsIgnoreCase(AsacHolder.ASAC) && !TextUtils.isEmpty(String.valueOf(obj2))) {
                        string2 = String.valueOf(obj2);
                        booleanValue2 = true;
                    }
                    eVar = eVar2;
                    jSONObject4 = jSONObject5;
                }
            }
            e eVar3 = eVar;
            if (!TextUtils.isEmpty(string2)) {
                i.e(string2, "asacKeyValue");
                map.put(AsacHolder.ASAC, string2);
            }
            if (booleanValue4) {
                APSecuritySdk aPSecuritySdk = APSecuritySdk.getInstance(com.aidc.immortal.a.a);
                i.e(aPSecuritySdk, "APSecuritySdk.getInstanc…tionContext.getContext())");
                String apdidToken = aPSecuritySdk.getApdidToken();
                i.e(apdidToken, "APSecuritySdk.getInstanc….getContext()).apdidToken");
                if (!TextUtils.isEmpty(apdidToken)) {
                    map.put("alipayToken", apdidToken);
                }
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1440428799")) {
                gVarC = (ec.g) iSurgeon4.surgeon$dispatch("1440428799", new Object[]{eVar3, jSONObject});
            } else {
                JSONObject jSONObject6 = jSONObject.getJSONObject("ext_headers");
                if (jSONObject6 != null) {
                    ec.g.a aVar2 = new ec.g.a();
                    for (Map.Entry entry : jSONObject6.entrySet()) {
                        aVar2.a((String) entry.getKey(), entry.getValue().toString());
                    }
                    gVarC = aVar2.c();
                } else {
                    gVarC = null;
                }
                cVar = new c(string5, string6, str, map, booleanValue);
                cVar.c = null;
                cVar.d = gVarC;
                cVar.b = booleanValue2;
                cVar.setNeedCombineDuplicatedReqs(booleanValue3);
                cVar.b(string3);
                string = jSONObject.getString("mpHost");
                if (!TextUtils.isEmpty(string)) {
                    cVar.setHost(string);
                }
                aVar = cVar;
            }
            cVar = new c(string5, string6, str, map, booleanValue);
            cVar.c = null;
            cVar.d = gVarC;
            cVar.b = booleanValue2;
            cVar.setNeedCombineDuplicatedReqs(booleanValue3);
            cVar.b(string3);
            string = jSONObject.getString("mpHost");
            if (!TextUtils.isEmpty(string)) {
                cVar.setHost(string);
            }
            aVar = cVar;
        }
        f fVar = new f(0);
        Pack pack = new Pack();
        pack.put("netscene", aVar);
        pack.put("isMajorRequest", Boolean.valueOf(zBooleanValue));
        pack.put("successCallback", bVar);
        pack.put("apinInfo", jSONObject2);
        fVar.i(pack);
        fVar.k(aVar).j(false).h(d.a, true);
        fb0.a.a().executeTask(fVar.f());
    }
}
