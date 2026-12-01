package com.aliexpress.android.moduleaidetail.usecase.sku;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$fireAdjust$1;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$fireAdjust$2;
import com.aliexpress.module.widget.service.constant.WidgetConstant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.s;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final w50.g f22054a;

    public c(@NotNull w50.g gVar) {
        this.f22054a = gVar;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-133394436")) {
            iSurgeon.surgeon$dispatch("-133394436", new Object[]{this});
        } else {
            this.f22054a.cancel();
        }
    }

    /* JADX WARN: Code duplicated, block: B:135:0x035c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0368  */
    /* JADX WARN: Code duplicated, block: B:141:0x0374  */
    /* JADX WARN: Code duplicated, block: B:144:0x0380  */
    /* JADX WARN: Code duplicated, block: B:147:0x039e  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:41:0x0102  */
    /* JADX WARN: Code duplicated, block: B:43:0x012a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0131  */
    /* JADX WARN: Code duplicated, block: B:48:0x0135  */
    /* JADX WARN: Code duplicated, block: B:51:0x0143  */
    /* JADX WARN: Code duplicated, block: B:54:0x014a  */
    /* JADX WARN: Code duplicated, block: B:56:0x014e  */
    /* JADX WARN: Code duplicated, block: B:59:0x015c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0163  */
    /* JADX WARN: Code duplicated, block: B:64:0x0167  */
    /* JADX WARN: Code duplicated, block: B:67:0x0175  */
    /* JADX WARN: Code duplicated, block: B:70:0x017c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0180  */
    /* JADX WARN: Code duplicated, block: B:75:0x0189  */
    /* JADX WARN: Code duplicated, block: B:78:0x0190  */
    /* JADX WARN: Code duplicated, block: B:80:0x0194  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v52, types: [com.aliexpress.android.moduleaidetail.usecase.sku.SkuAdjustUseCase$executeAdjust$1] */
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
    public final void b(@NotNull b context, @NotNull final AIProductDetailViewModel$fireAdjust$1 aIProductDetailViewModel$fireAdjust$1, @NotNull final AIProductDetailViewModel$fireAdjust$2 aIProductDetailViewModel$fireAdjust$2) {
        y50.e eVar;
        String jSONString;
        String strE;
        String strJ;
        String strI;
        String strB;
        String requestValue;
        Map map;
        char c12;
        char c13;
        ISurgeon iSurgeon;
        LinkedHashMap linkedHashMap;
        String str;
        String str2;
        String str3;
        String str4;
        String strF;
        String jSONString2;
        Map<String, Object> mapD;
        String strC;
        l lVar;
        String string;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "716099617")) {
            iSurgeon2.surgeon$dispatch("716099617", new Object[]{this, context, aIProductDetailViewModel$fireAdjust$1, aIProductDetailViewModel$fireAdjust$2});
            return;
        }
        i.f(context, "context");
        w50.g gVar = this.f22054a;
        final int iA = gVar.a();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "773531794")) {
            map = (Map) iSurgeon3.surgeon$dispatch("773531794", new Object[]{this, context, Integer.valueOf(iA)});
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (context.o()) {
                String strN = context.c().n();
                if (strN.length() > 0) {
                    c12 = 1;
                    linkedHashMap2.put("queryParam", strN);
                    try {
                        JSONObject object = JSON.parseObject(strN);
                        if (object != null) {
                            for (Map.Entry<String, Object> entry : object.entrySet()) {
                                c13 = 0;
                                try {
                                    String key = entry.getKey();
                                    Object value = entry.getValue();
                                    i.e(key, "key");
                                    if (value == null || (string = value.toString()) == null) {
                                        string = "";
                                    }
                                    linkedHashMap2.put(key, string);
                                } catch (Throwable th2) {
                                    th = th2;
                                    Result.m197constructorimpl(kotlin.g.a(th));
                                    iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "-1708509062")) {
                                        Integer numValueOf = Integer.valueOf(iA);
                                        Object[] objArr = new Object[3];
                                        objArr[c13] = this;
                                        objArr[c12] = context;
                                        objArr[2] = numValueOf;
                                        jSONString2 = (String) iSurgeon.surgeon$dispatch("-1708509062", objArr);
                                    } else {
                                        linkedHashMap = new LinkedHashMap();
                                        linkedHashMap.put("requestId", String.valueOf(iA));
                                        linkedHashMap.put("galaxyDetail", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                                        Map<String, String> mapC = context.c().c();
                                        str = mapC.get("devicePerformance");
                                        if (str != null) {
                                            if (str.length() <= 0) {
                                                str = null;
                                            }
                                            if (str != null) {
                                                linkedHashMap.put("devicePerformance", str);
                                            }
                                        }
                                        str2 = mapC.get("newPdp");
                                        if (str2 != null) {
                                            if (str2.length() <= 0) {
                                                str2 = null;
                                            }
                                            if (str2 != null) {
                                                linkedHashMap.put("newPdp", str2);
                                            }
                                        }
                                        str3 = mapC.get("newBottomBar");
                                        if (str3 != null) {
                                            if (str3.length() <= 0) {
                                                str3 = null;
                                            }
                                            if (str3 != null) {
                                                linkedHashMap.put("newBottomBar", str3);
                                            }
                                        }
                                        str4 = mapC.get("longImageExp");
                                        if (str4 != null) {
                                            if (str4.length() <= 0) {
                                                str4 = null;
                                            }
                                            if (str4 != null) {
                                                linkedHashMap.put("longImageExp", str4);
                                            }
                                        }
                                        strF = context.f();
                                        if (strF != null) {
                                            if (strF.length() <= 0) {
                                                strF = null;
                                            }
                                            if (strF != null) {
                                                linkedHashMap.put("pdp2pdpParam", strF);
                                            }
                                        }
                                        jSONString2 = JSON.toJSONString(linkedHashMap);
                                        i.e(jSONString2, "toJSONString(extMap)");
                                    }
                                    linkedHashMap2.put("ext", jSONString2);
                                    mapD = context.d();
                                    if (mapD != null) {
                                        strC = j70.a.c(j70.a.f56973a, (String) linkedHashMap2.get("pdp_ext_f"), null, null, null, context.d(), 14);
                                        if (strC == null) {
                                            strC = "";
                                        }
                                        linkedHashMap2.put("pdp_ext_f", strC);
                                    }
                                    strE = context.e();
                                    if (strE != null) {
                                        linkedHashMap2.put("localSelectedSkuId", strE);
                                    }
                                    strJ = context.j();
                                    if (strJ != null) {
                                        linkedHashMap2.put("selectedSkuIds", strJ);
                                    }
                                    strI = context.i();
                                    if (strI != null) {
                                        linkedHashMap2.put("selectedDeliveryOptionCode", strI);
                                    }
                                    strB = context.b();
                                    if (strB != null) {
                                        linkedHashMap2.put("currentVehicleId", strB);
                                    }
                                    linkedHashMap2.put("quantity", String.valueOf(context.h()));
                                    requestValue = context.m().toRequestValue();
                                    if (requestValue != null) {
                                        linkedHashMap2.put("clientUserActionType", requestValue);
                                        linkedHashMap2.put("clientUserActionTimeStamp", String.valueOf(System.currentTimeMillis()));
                                    }
                                    map = linkedHashMap2;
                                    gVar.b(context.g(), map, new p<JSONObject, String, l>() { // from class: com.aliexpress.android.moduleaidetail.usecase.sku.SkuAdjustUseCase$executeAdjust$1
                                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kv1.p
                                        /* JADX INFO: renamed from: invoke */
                                        public /* bridge */ /* synthetic */ l mo0invoke(JSONObject jSONObject, String str5) {
                                            invoke2(jSONObject, str5);
                                            return l.f58020a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(@NotNull JSONObject resultJson, @NotNull String rawJson) {
                                            JSONObject jSONObject;
                                            String string2;
                                            ISurgeon iSurgeon4 = $surgeonFlag;
                                            if (InstrumentAPI.support(iSurgeon4, "-2101803959")) {
                                                iSurgeon4.surgeon$dispatch("-2101803959", new Object[]{this, resultJson, rawJson});
                                                return;
                                            }
                                            i.f(resultJson, "resultJson");
                                            i.f(rawJson, "rawJson");
                                            JSONObject jSONObject2 = resultJson.getJSONObject(ProtocolConst.KEY_GLOBAL);
                                            Integer numH = (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("bizContext")) == null || (string2 = jSONObject.getString("requestId")) == null) ? null : s.h(string2);
                                            if (numH == null || numH.intValue() == iA) {
                                                aIProductDetailViewModel$fireAdjust$1.mo0invoke(resultJson, rawJson);
                                                return;
                                            }
                                            aIProductDetailViewModel$fireAdjust$2.invoke("Stale adjust response: expected=" + iA + ", got=" + numH);
                                        }
                                    }, aIProductDetailViewModel$fireAdjust$2);
                                }
                            }
                            c13 = 0;
                            lVar = l.f58020a;
                        } else {
                            c13 = 0;
                            lVar = null;
                        }
                        Result.m197constructorimpl(lVar);
                    } catch (Throwable th3) {
                        th = th3;
                        c13 = 0;
                    }
                } else {
                    c12 = 1;
                    c13 = 0;
                }
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1708509062")) {
                    Integer numValueOf2 = Integer.valueOf(iA);
                    Object[] objArr2 = new Object[3];
                    objArr2[c13] = this;
                    objArr2[c12] = context;
                    objArr2[2] = numValueOf2;
                    jSONString2 = (String) iSurgeon.surgeon$dispatch("-1708509062", objArr2);
                } else {
                    linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("requestId", String.valueOf(iA));
                    linkedHashMap.put("galaxyDetail", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                    Map<String, String> mapC2 = context.c().c();
                    str = mapC2.get("devicePerformance");
                    if (str != null) {
                        if (str.length() <= 0) {
                            str = null;
                        }
                        if (str != null) {
                            linkedHashMap.put("devicePerformance", str);
                        }
                    }
                    str2 = mapC2.get("newPdp");
                    if (str2 != null) {
                        if (str2.length() <= 0) {
                            str2 = null;
                        }
                        if (str2 != null) {
                            linkedHashMap.put("newPdp", str2);
                        }
                    }
                    str3 = mapC2.get("newBottomBar");
                    if (str3 != null) {
                        if (str3.length() <= 0) {
                            str3 = null;
                        }
                        if (str3 != null) {
                            linkedHashMap.put("newBottomBar", str3);
                        }
                    }
                    str4 = mapC2.get("longImageExp");
                    if (str4 != null) {
                        if (str4.length() <= 0) {
                            str4 = null;
                        }
                        if (str4 != null) {
                            linkedHashMap.put("longImageExp", str4);
                        }
                    }
                    strF = context.f();
                    if (strF != null) {
                        if (strF.length() <= 0) {
                            strF = null;
                        }
                        if (strF != null) {
                            linkedHashMap.put("pdp2pdpParam", strF);
                        }
                    }
                    jSONString2 = JSON.toJSONString(linkedHashMap);
                    i.e(jSONString2, "toJSONString(extMap)");
                }
                linkedHashMap2.put("ext", jSONString2);
                mapD = context.d();
                if (mapD != null && !mapD.isEmpty()) {
                    strC = j70.a.c(j70.a.f56973a, (String) linkedHashMap2.get("pdp_ext_f"), null, null, null, context.d(), 14);
                    if (strC == null && (strC = (String) linkedHashMap2.get("pdp_ext_f")) == null) {
                        strC = "";
                    }
                    linkedHashMap2.put("pdp_ext_f", strC);
                }
            } else {
                y50.e eVarC = context.c();
                linkedHashMap2.put("source", eVarC.p());
                linkedHashMap2.put("compareFields", eVarC.b());
                linkedHashMap2.put("sourceType", eVarC.q());
                linkedHashMap2.put("extRequestParams", eVarC.d());
                linkedHashMap2.put(WidgetConstant.CHANNEL, eVarC.a());
                linkedHashMap2.put(kg0.a.PARA_FROM_PROMOTION_ID, eVarC.m());
                linkedHashMap2.put("socialShareParamJson", eVarC.o());
                linkedHashMap2.put("pdp_ext_f", eVarC.f());
                linkedHashMap2.put("preselectSkuId", eVarC.k());
                linkedHashMap2.put("preselectLogisticsCompany", eVarC.i());
                linkedHashMap2.put("preselectLogisticsGroup", eVarC.j());
                linkedHashMap2.put("pdpNPI", eVarC.g());
                linkedHashMap2.put("placeOrderParam", eVarC.h());
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-714042823")) {
                    jSONString = (String) iSurgeon4.surgeon$dispatch("-714042823", new Object[]{this, context, Integer.valueOf(iA)});
                    eVar = eVarC;
                } else {
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    for (Map.Entry<String, String> entry2 : context.c().c().entrySet()) {
                        y50.e eVar2 = eVarC;
                        String key2 = entry2.getKey();
                        String value2 = entry2.getValue();
                        if (value2.length() > 0) {
                            linkedHashMap3.put(key2, value2);
                        }
                        eVarC = eVar2;
                    }
                    eVar = eVarC;
                    linkedHashMap3.put("requestId", String.valueOf(iA));
                    String strK = context.k();
                    if (strK != null) {
                        if (strK.length() <= 0) {
                            strK = null;
                        }
                        if (strK != null) {
                            linkedHashMap3.put("sizeCountry", strK);
                        }
                    }
                    String strF2 = context.f();
                    if (strF2 != null) {
                        if (strF2.length() <= 0) {
                            strF2 = null;
                        }
                        if (strF2 != null) {
                            linkedHashMap3.put("pdp2pdpParam", strF2);
                        }
                    }
                    jSONString = JSON.toJSONString(linkedHashMap3);
                    i.e(jSONString, "toJSONString(extMap)");
                }
                linkedHashMap2.put("ext", jSONString);
                for (Map.Entry<String, String> entry3 : eVar.e().entrySet()) {
                    String key3 = entry3.getKey();
                    String value3 = entry3.getValue();
                    if (value3 == null) {
                        value3 = "";
                    }
                    linkedHashMap2.put(key3, value3);
                }
                String strB2 = j70.a.f56973a.b((String) linkedHashMap2.get("pdp_ext_f"), context.n(), context.b(), context.l(), context.d());
                if (strB2 == null && (strB2 = (String) linkedHashMap2.get("pdp_ext_f")) == null) {
                    strB2 = "";
                }
                linkedHashMap2.put("pdp_ext_f", strB2);
            }
            strE = context.e();
            if (strE != null) {
                linkedHashMap2.put("localSelectedSkuId", strE);
            }
            strJ = context.j();
            if (strJ != null) {
                linkedHashMap2.put("selectedSkuIds", strJ);
            }
            strI = context.i();
            if (strI != null) {
                linkedHashMap2.put("selectedDeliveryOptionCode", strI);
            }
            strB = context.b();
            if (strB != null) {
                linkedHashMap2.put("currentVehicleId", strB);
            }
            linkedHashMap2.put("quantity", String.valueOf(context.h()));
            requestValue = context.m().toRequestValue();
            if (requestValue != null) {
                linkedHashMap2.put("clientUserActionType", requestValue);
                linkedHashMap2.put("clientUserActionTimeStamp", String.valueOf(System.currentTimeMillis()));
            }
            map = linkedHashMap2;
        }
        gVar.b(context.g(), map, new p<JSONObject, String, l>() { // from class: com.aliexpress.android.moduleaidetail.usecase.sku.SkuAdjustUseCase$executeAdjust$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kv1.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ l mo0invoke(JSONObject jSONObject, String str5) {
                invoke2(jSONObject, str5);
                return l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull JSONObject resultJson, @NotNull String rawJson) {
                JSONObject jSONObject;
                String string2;
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-2101803959")) {
                    iSurgeon5.surgeon$dispatch("-2101803959", new Object[]{this, resultJson, rawJson});
                    return;
                }
                i.f(resultJson, "resultJson");
                i.f(rawJson, "rawJson");
                JSONObject jSONObject2 = resultJson.getJSONObject(ProtocolConst.KEY_GLOBAL);
                Integer numH = (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("bizContext")) == null || (string2 = jSONObject.getString("requestId")) == null) ? null : s.h(string2);
                if (numH == null || numH.intValue() == iA) {
                    aIProductDetailViewModel$fireAdjust$1.mo0invoke(resultJson, rawJson);
                    return;
                }
                aIProductDetailViewModel$fireAdjust$2.invoke("Stale adjust response: expected=" + iA + ", got=" + numH);
            }
        }, aIProductDetailViewModel$fireAdjust$2);
    }
}
