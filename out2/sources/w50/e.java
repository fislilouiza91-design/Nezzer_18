package w50;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$startRequest$1;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$startRequest$2;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$startRequest$3;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.Map;
import kotlin.Result;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(Handler handler, final e eVar, final y50.g gVar, final BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2036331774")) {
            iSurgeon.surgeon$dispatch("2036331774", new Object[]{handler, eVar, gVar, businessResult});
        } else {
            kotlin.jvm.internal.i.f(eVar, "this$0");
            handler.post(new Runnable() { // from class: w50.c
                @Override // java.lang.Runnable
                public final void run() {
                    e.b(this.a, businessResult, gVar);
                }
            });
        }
    }

    public static void b(e eVar, BusinessResult businessResult, y50.g gVar) {
        String jSONString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-924095678")) {
            iSurgeon.surgeon$dispatch("-924095678", new Object[]{eVar, businessResult, gVar});
            return;
        }
        kotlin.jvm.internal.i.f(eVar, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1405400192")) {
            iSurgeon2.surgeon$dispatch("-1405400192", new Object[]{eVar, businessResult, gVar});
            return;
        }
        if (businessResult != null) {
            try {
                if (businessResult.mResultCode == 0 && businessResult.getData() != null) {
                    Object data = businessResult.getData();
                    if (data instanceof String) {
                        jSONString = (String) data;
                    } else {
                        jSONString = JSON.toJSONString(data);
                        if (jSONString == null) {
                            jSONString = InitSecurityBridge.BLANK_STRING;
                        }
                    }
                    Object obj = businessResult.get("StatisticData");
                    ec.l lVar = obj instanceof ec.l ? (ec.l) obj : null;
                    gVar.a(jSONString, lVar != null ? lVar.n : null);
                    return;
                }
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null) {
                    message = "Parse gop result error";
                }
                gVar.b(new y50.j.b(message, e));
                return;
            }
        }
        gVar.b(new y50.j.b("Gop request failed", null));
    }

    public static final void c(e eVar, GdmMtopStreamResponse gdmMtopStreamResponse, AIProductDetailViewModel$startRequest$1 aIProductDetailViewModel$startRequest$1, AIProductDetailViewModel$startRequest$2 aIProductDetailViewModel$startRequest$2) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        eVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "724714335")) {
            iSurgeon.surgeon$dispatch("724714335", new Object[]{eVar, gdmMtopStreamResponse, aIProductDetailViewModel$startRequest$1, aIProductDetailViewModel$startRequest$2});
            return;
        }
        try {
            JSONObject jSONObject4 = gdmMtopStreamResponse.jsonObject;
            if (!gdmMtopStreamResponse.isSuccess) {
                aIProductDetailViewModel$startRequest$2.invoke(new y50.j.b("Stream response not successful", null));
                return;
            }
            y50.d dVarA = y50.d.a.a((jSONObject4 == null || (jSONObject = jSONObject4.getJSONObject("result")) == null || (jSONObject2 = jSONObject.getJSONObject("global")) == null || (jSONObject3 = jSONObject2.getJSONObject("bizContext")) == null) ? null : jSONObject3.getString("chunkType"));
            String jSONString = JSON.toJSONString(jSONObject4);
            if (jSONString == null) {
                jSONString = InitSecurityBridge.BLANK_STRING;
            }
            ec.l lVar = gdmMtopStreamResponse.statisticData;
            aIProductDetailViewModel$startRequest$1.invoke(new y50.j.a(dVarA, jSONString, lVar != null ? lVar.n : null));
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Parse chunk error";
            }
            aIProductDetailViewModel$startRequest$2.invoke(new y50.j.b(message, e));
        }
    }

    public final void d(GdmOceanNetScene<?> gdmOceanNetScene, y50.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1979346998")) {
            iSurgeon.surgeon$dispatch("1979346998", new Object[]{this, gdmOceanNetScene, eVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-193652763")) {
            iSurgeon2.surgeon$dispatch("-193652763", new Object[]{this, gdmOceanNetScene, eVar});
        } else {
            gdmOceanNetScene.putRequest("source", eVar.p());
            gdmOceanNetScene.putRequest("sourceType", eVar.q());
            gdmOceanNetScene.putRequest("channel", eVar.a());
            gdmOceanNetScene.putRequest("promotionId", eVar.m());
            gdmOceanNetScene.putRequest("compareFields", eVar.b());
            gdmOceanNetScene.putRequest("extRequestParams", eVar.d());
            gdmOceanNetScene.putRequest("preselectSkuId", eVar.k());
            gdmOceanNetScene.putRequest("preselectLogisticsCompany", eVar.i());
            gdmOceanNetScene.putRequest("preselectLogisticsGroup", eVar.j());
            gdmOceanNetScene.putRequest("pdpNPI", eVar.g());
            gdmOceanNetScene.putRequest("pdp_ext_f", eVar.f());
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "274823587")) {
            iSurgeon3.surgeon$dispatch("274823587", new Object[]{this, gdmOceanNetScene, eVar});
        } else {
            gdmOceanNetScene.putRequest("socialShareParamJson", eVar.o());
            gdmOceanNetScene.putRequest("placeOrderParam", eVar.h());
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1238260105")) {
            iSurgeon4.surgeon$dispatch("-1238260105", new Object[]{this, gdmOceanNetScene, eVar});
            return;
        }
        for (Map.Entry<String, String> entry : eVar.e().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value == null) {
                value = InitSecurityBridge.BLANK_STRING;
            }
            gdmOceanNetScene.putRequest(key, value);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e(GdmOceanNetScene<?> gdmOceanNetScene, y50.e eVar) {
        int iIntValue;
        Object objValueOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "908813628")) {
            iSurgeon.surgeon$dispatch("908813628", new Object[]{this, gdmOceanNetScene, eVar});
            return;
        }
        JSONObject jSONObject = new JSONObject(true);
        for (Map.Entry<String, String> entry : eVar.c().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value.length() != 0) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "603518065")) {
                    objValueOf = iSurgeon2.surgeon$dispatch("603518065", new Object[]{this, key, value});
                } else if (kotlin.jvm.internal.i.a(key, "longImageExp")) {
                    objValueOf = Boolean.valueOf(Boolean.parseBoolean(value));
                } else if (kotlin.jvm.internal.i.a(key, "workingDayViewCount")) {
                    Integer numH = s.h(value);
                    if (numH != null) {
                        objValueOf = value;
                        iIntValue = numH.intValue();
                    } else {
                        objValueOf = value;
                        iIntValue = 0;
                    }
                    objValueOf = Integer.valueOf(iIntValue);
                }
                objValueOf = value;
                jSONObject.put(key, objValueOf);
            }
        }
        gdmOceanNetScene.putRequest(LoginRefererHolder.EXT_PARAM, jSONObject.toJSONString());
    }

    public final void f(i iVar, y50.e eVar) {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "738034165")) {
            iSurgeon.surgeon$dispatch("738034165", new Object[]{this, iVar, eVar});
            return;
        }
        if (eVar.n().length() == 0) {
            return;
        }
        iVar.putRequest("queryParam", eVar.n());
        try {
            JSONObject object = JSON.parseObject(eVar.n());
            if (object != null) {
                for (Map.Entry entry : object.entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        iVar.putRequest(str, value.toString());
                    }
                }
                lVar = kotlin.l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "898548736")) {
            iSurgeon.surgeon$dispatch("898548736", new Object[]{this});
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void h(@NotNull y50.e eVar, @NotNull AIProductDetailViewModel$startRequest$1 aIProductDetailViewModel$startRequest$1, @NotNull AIProductDetailViewModel$startRequest$2 aIProductDetailViewModel$startRequest$2, @NotNull AIProductDetailViewModel$startRequest$3 aIProductDetailViewModel$startRequest$3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1243758317")) {
            iSurgeon.surgeon$dispatch("1243758317", new Object[]{this, eVar, aIProductDetailViewModel$startRequest$1, aIProductDetailViewModel$startRequest$2, aIProductDetailViewModel$startRequest$3});
            return;
        }
        kotlin.jvm.internal.i.f(eVar, "params");
        try {
            String strL = eVar.l();
            z zVar = z.a;
            h hVar = new h(zVar.n1(), zVar.o1(), strL, zVar.w1());
            d(hVar, eVar);
            e(hVar, eVar);
            hVar.asyncStreamModeRequest(new d(this, aIProductDetailViewModel$startRequest$1, aIProductDetailViewModel$startRequest$2, aIProductDetailViewModel$startRequest$3));
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            aIProductDetailViewModel$startRequest$2.invoke(new y50.j.b(message, e));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void i(@NotNull y50.e eVar, @NotNull final y50.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-539421183")) {
            iSurgeon.surgeon$dispatch("-539421183", new Object[]{this, eVar, gVar});
            return;
        }
        kotlin.jvm.internal.i.f(eVar, "params");
        try {
            i iVar = new i(eVar.l());
            d(iVar, eVar);
            e(iVar, eVar);
            f(iVar, eVar);
            final Handler handler = new Handler(Looper.getMainLooper());
            iVar.asyncRequest(new b61.b() { // from class: w50.b
                public final void onBusinessResult(BusinessResult businessResult) {
                    e.a(handler, this, gVar, businessResult);
                }
            });
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            gVar.b(new y50.j.b(message, e));
        }
    }
}
