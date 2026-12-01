package com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.repo;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.ae_dai_wrapper.service.DaiModel;
import com.aliexpress.android.ae_dai_wrapper.service.ModelPriority;
import com.aliexpress.android.ae_dai_wrapper.service.TrackDO;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import com.aliexpress.module.update.service.IUpdateService;
import du.b;
import du.c;
import du.e;
import fz.f;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static String b = "-1";

    @NotNull
    public final TrackDO a = new TrackDO(19999, "Rcmd_Product_Sort", null);

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.repo.a$a, reason: collision with other inner class name */
    public static final class C0044a implements e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Lambda b;
        public final /* synthetic */ Lambda c;

        public C0044a(l<? super f, kotlin.l> lVar, l<? super String, kotlin.l> lVar2) {
            this.b = (Lambda) lVar;
            this.c = (Lambda) lVar2;
        }

        @Override // du.e
        public final void a(@NotNull Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "164795364")) {
                iSurgeon.surgeon$dispatch("164795364", new Object[]{this, objArr});
                return;
            }
            i.f(objArr, "p0");
            f fVarA = a.a(a.this, objArr);
            if (fVarA != null) {
                this.b.invoke(fVarA);
            } else {
                this.c.invoke("result parse failed");
            }
        }

        @Override // du.e
        public final void error(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2003242130")) {
                iSurgeon.surgeon$dispatch("2003242130", new Object[]{this, str});
                return;
            }
            if (str == null) {
                str = "unknown error";
            }
            this.c.invoke(str);
        }
    }

    public static final f a(a aVar, Object[] objArr) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "117855034")) {
            return (f) iSurgeon.surgeon$dispatch("117855034", new Object[]{aVar, objArr});
        }
        if (objArr.length != 0) {
            Object obj = objArr[0];
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map != null) {
                Object obj2 = map.get("success");
                Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                Object obj3 = map.get("shouldReRank");
                Boolean bool2 = obj3 instanceof Boolean ? (Boolean) obj3 : null;
                boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
                Object obj4 = map.get("msg");
                String str = obj4 instanceof String ? (String) obj4 : null;
                if (str == null) {
                    str = "calculate complete";
                }
                String str2 = str;
                Object obj5 = map.get("itemList");
                JSONArray jSONArray = obj5 instanceof JSONArray ? (JSONArray) obj5 : null;
                Object obj6 = map.get(TrackConst.TRACK);
                return new f(zBooleanValue, zBooleanValue2, str2, jSONArray, obj6 instanceof JSONObject ? (JSONObject) obj6 : null);
            }
        }
        return null;
    }

    public final void b(@NotNull fz.e eVar, @NotNull l<? super f, kotlin.l> lVar, @NotNull l<? super String, kotlin.l> lVar2) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1918467289")) {
            iSurgeon.surgeon$dispatch("-1918467289", new Object[]{this, eVar, lVar, lVar2});
            return;
        }
        i.f(eVar, "input");
        b bVarA = c.b.a();
        if (bVarA == null) {
            lVar2.invoke("wrapperService is null");
            return;
        }
        DaiModel daiModelFindDaiModel = bVarA.findDaiModel(this.a);
        if (daiModelFindDaiModel == null) {
            lVar2.invoke("model not found");
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "743720129")) {
            jSONObject = (JSONObject) iSurgeon2.surgeon$dispatch("743720129", new Object[]{this, eVar});
        } else {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("jarvisContext", eVar.d());
            jSONObject2.put("uttid", eVar.j());
            jSONObject2.put("netWorkType", eVar.e());
            String strI = eVar.i();
            if (strI != null) {
                jSONObject2.put(InitSecurityBridge.ARGS_USER_ID, strI);
            }
            jSONObject2.put("deviceLevel", eVar.c());
            jSONObject2.put("cells", eVar.b());
            jSONObject2.put("osType", "android");
            jSONObject2.put("appVersion", eVar.a());
            jSONObject2.put("triggerAction", eVar.h());
            String strF = eVar.f();
            if (strF != null) {
                jSONObject2.put(INoCaptchaComponent.sessionId, strF);
            }
            String strG = eVar.g();
            if (strG != null) {
                jSONObject2.put("traceId", strG);
            }
            jSONObject = jSONObject2;
        }
        HashMap map = new HashMap();
        String jSONString = JSON.toJSONString(jSONObject, new SerializerFeature[]{SerializerFeature.DisableCircularReferenceDetect});
        i.e(jSONString, "toJSONString(walleInput,…eCircularReferenceDetect)");
        map.put("walleInput", jSONString);
        bVarA.addComputeTask(daiModelFindDaiModel, map, ModelPriority.NORMAL, new C0044a(lVar, lVar2));
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1855208734")) {
            return (String) iSurgeon.surgeon$dispatch("1855208734", new Object[]{this});
        }
        if (!i.a(b, ImageSet.ID_ALL_MEDIA)) {
            return b;
        }
        try {
            IUpdateService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IUpdateService.class);
            if (serviceInstance != null) {
                b = String.valueOf(serviceInstance.getDeviceLevel());
            }
        } catch (Exception unused) {
        }
        return b;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "370703255")) {
            return (String) iSurgeon.surgeon$dispatch("370703255", new Object[]{this, "Page_Home"});
        }
        b bVarA = c.b.a();
        if (bVarA != null) {
            return bVarA.getLatestNewPVSessionId("Page_Home");
        }
        return null;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "840777751")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("840777751", new Object[]{this})).booleanValue();
        }
        b bVarA = c.b.a();
        return (bVarA == null || !bVarA.isMNNEnable() || !bVarA.isDaiEnable() || bVarA.isModelsEmpty() || bVarA.findDaiModel(this.a) == null) ? false : true;
    }
}
