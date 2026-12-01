package com.aliexpress.android.moduleaidetail.usecase.sku;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$fireAdjust$1;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$fireAdjust$2;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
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

    @NotNull
    public final w50.g a;

    public c(@NotNull w50.g gVar) {
        this.a = gVar;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-133394436")) {
            iSurgeon.surgeon$dispatch("-133394436", new Object[]{this});
        } else {
            this.a.cancel();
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
    public final void b(@NotNull b bVar, @NotNull final AIProductDetailViewModel$fireAdjust$1 aIProductDetailViewModel$fireAdjust$1, @NotNull final AIProductDetailViewModel$fireAdjust$2 aIProductDetailViewModel$fireAdjust$2) {
        y50.e eVar;
        String jSONString;
        String strE;
        String strJ;
        String strI;
        String strB;
        String requestValue;
        Map map;
        char c;
        char c2;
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
            iSurgeon2.surgeon$dispatch("716099617", new Object[]{this, bVar, aIProductDetailViewModel$fireAdjust$1, aIProductDetailViewModel$fireAdjust$2});
            return;
        }
        i.f(bVar, "context");
        w50.g gVar = this.a;
        final int iA = gVar.a();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "773531794")) {
            map = (Map) iSurgeon3.surgeon$dispatch("773531794", new Object[]{this, bVar, Integer.valueOf(iA)});
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (bVar.o()) {
                String strN = bVar.c().n();
                if (strN.length() > 0) {
                    c = 1;
                    linkedHashMap2.put("queryParam", strN);
                    try {
                        JSONObject object = JSON.parseObject(strN);
                        if (object != null) {
                            for (Map.Entry entry : object.entrySet()) {
                                c2 = 0;
                                try {
                                    String str5 = (String) entry.getKey();
                                    Object value = entry.getValue();
                                    i.e(str5, "key");
                                    if (value == null || (string = value.toString()) == null) {
                                        string = InitSecurityBridge.BLANK_STRING;
                                    }
                                    linkedHashMap2.put(str5, string);
                                } catch (Throwable th) {
                                    th = th;
                                    Result.constructor-impl(kotlin.g.a(th));
                                    iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "-1708509062")) {
                                        Integer numValueOf = Integer.valueOf(iA);
                                        Object[] objArr = new Object[3];
                                        objArr[c2] = this;
                                        objArr[c] = bVar;
                                        objArr[2] = numValueOf;
                                        jSONString2 = (String) iSurgeon.surgeon$dispatch("-1708509062", objArr);
                                    } else {
                                        linkedHashMap = new LinkedHashMap();
                                        linkedHashMap.put("requestId", String.valueOf(iA));
                                        linkedHashMap.put("galaxyDetail", "true");
                                        Map<String, String> mapC = bVar.c().c();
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
                                        strF = bVar.f();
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
                                    linkedHashMap2.put(LoginRefererHolder.EXT_PARAM, jSONString2);
                                    mapD = bVar.d();
                                    if (mapD != null) {
                                        strC = j70.a.c(j70.a.a, (String) linkedHashMap2.get("pdp_ext_f"), null, null, null, bVar.d(), 14);
                                        if (strC == null) {
                                            strC = InitSecurityBridge.BLANK_STRING;
                                        }
                                        linkedHashMap2.put("pdp_ext_f", strC);
                                    }
                                    strE = bVar.e();
                                    if (strE != null) {
                                        linkedHashMap2.put("localSelectedSkuId", strE);
                                    }
                                    strJ = bVar.j();
                                    if (strJ != null) {
                                        linkedHashMap2.put("selectedSkuIds", strJ);
                                    }
                                    strI = bVar.i();
                                    if (strI != null) {
                                        linkedHashMap2.put("selectedDeliveryOptionCode", strI);
                                    }
                                    strB = bVar.b();
                                    if (strB != null) {
                                        linkedHashMap2.put("currentVehicleId", strB);
                                    }
                                    linkedHashMap2.put("quantity", String.valueOf(bVar.h()));
                                    requestValue = bVar.m().toRequestValue();
                                    if (requestValue != null) {
                                        linkedHashMap2.put("clientUserActionType", requestValue);
                                        linkedHashMap2.put("clientUserActionTimeStamp", String.valueOf(System.currentTimeMillis()));
                                    }
                                    map = linkedHashMap2;
                                    gVar.b(bVar.g(), map, new p<JSONObject, String, l>() { // from class: com.aliexpress.android.moduleaidetail.usecase.sku.SkuAdjustUseCase$executeAdjust$1
                                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((JSONObject) obj, (String) obj2);
                                            return l.a;
                                        }

                                        public final void invoke(@NotNull JSONObject jSONObject, @NotNull String str6) {
                                            JSONObject jSONObject2;
                                            String string2;
                                            ISurgeon iSurgeon4 = $surgeonFlag;
                                            if (InstrumentAPI.support(iSurgeon4, "-2101803959")) {
                                                iSurgeon4.surgeon$dispatch("-2101803959", new Object[]{this, jSONObject, str6});
                                                return;
                                            }
                                            i.f(jSONObject, "resultJson");
                                            i.f(str6, "rawJson");
                                            JSONObject jSONObject3 = jSONObject.getJSONObject("global");
                                            Integer numH = (jSONObject3 == null || (jSONObject2 = jSONObject3.getJSONObject("bizContext")) == null || (string2 = jSONObject2.getString("requestId")) == null) ? null : s.h(string2);
                                            if (numH == null || numH.intValue() == iA) {
                                                aIProductDetailViewModel$fireAdjust$1.invoke(jSONObject, str6);
                                                return;
                                            }
                                            aIProductDetailViewModel$fireAdjust$2.invoke("Stale adjust response: expected=" + iA + ", got=" + numH);
                                        }
                                    }, aIProductDetailViewModel$fireAdjust$2);
                                }
                            }
                            c2 = 0;
                            lVar = l.a;
                        } else {
                            c2 = 0;
                            lVar = null;
                        }
                        Result.constructor-impl(lVar);
                    } catch (Throwable th2) {
                        th = th2;
                        c2 = 0;
                    }
                } else {
                    c = 1;
                    c2 = 0;
                }
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1708509062")) {
                    Integer numValueOf2 = Integer.valueOf(iA);
                    Object[] objArr2 = new Object[3];
                    objArr2[c2] = this;
                    objArr2[c] = bVar;
                    objArr2[2] = numValueOf2;
                    jSONString2 = (String) iSurgeon.surgeon$dispatch("-1708509062", objArr2);
                } else {
                    linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("requestId", String.valueOf(iA));
                    linkedHashMap.put("galaxyDetail", "true");
                    Map<String, String> mapC2 = bVar.c().c();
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
                    strF = bVar.f();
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
                linkedHashMap2.put(LoginRefererHolder.EXT_PARAM, jSONString2);
                mapD = bVar.d();
                if (mapD != null && !mapD.isEmpty()) {
                    strC = j70.a.c(j70.a.a, (String) linkedHashMap2.get("pdp_ext_f"), null, null, null, bVar.d(), 14);
                    if (strC == null && (strC = (String) linkedHashMap2.get("pdp_ext_f")) == null) {
                        strC = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMap2.put("pdp_ext_f", strC);
                }
            } else {
                y50.e eVarC = bVar.c();
                linkedHashMap2.put("source", eVarC.p());
                linkedHashMap2.put("compareFields", eVarC.b());
                linkedHashMap2.put("sourceType", eVarC.q());
                linkedHashMap2.put("extRequestParams", eVarC.d());
                linkedHashMap2.put("channel", eVarC.a());
                linkedHashMap2.put("promotionId", eVarC.m());
                linkedHashMap2.put("socialShareParamJson", eVarC.o());
                linkedHashMap2.put("pdp_ext_f", eVarC.f());
                linkedHashMap2.put("preselectSkuId", eVarC.k());
                linkedHashMap2.put("preselectLogisticsCompany", eVarC.i());
                linkedHashMap2.put("preselectLogisticsGroup", eVarC.j());
                linkedHashMap2.put("pdpNPI", eVarC.g());
                linkedHashMap2.put("placeOrderParam", eVarC.h());
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-714042823")) {
                    jSONString = (String) iSurgeon4.surgeon$dispatch("-714042823", new Object[]{this, bVar, Integer.valueOf(iA)});
                    eVar = eVarC;
                } else {
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    for (Map.Entry<String, String> entry2 : bVar.c().c().entrySet()) {
                        y50.e eVar2 = eVarC;
                        String key = entry2.getKey();
                        String value2 = entry2.getValue();
                        if (value2.length() > 0) {
                            linkedHashMap3.put(key, value2);
                        }
                        eVarC = eVar2;
                    }
                    eVar = eVarC;
                    linkedHashMap3.put("requestId", String.valueOf(iA));
                    String strK = bVar.k();
                    if (strK != null) {
                        if (strK.length() <= 0) {
                            strK = null;
                        }
                        if (strK != null) {
                            linkedHashMap3.put("sizeCountry", strK);
                        }
                    }
                    String strF2 = bVar.f();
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
                linkedHashMap2.put(LoginRefererHolder.EXT_PARAM, jSONString);
                for (Map.Entry<String, String> entry3 : eVar.e().entrySet()) {
                    String key2 = entry3.getKey();
                    String value3 = entry3.getValue();
                    if (value3 == null) {
                        value3 = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMap2.put(key2, value3);
                }
                String strB2 = j70.a.a.b((String) linkedHashMap2.get("pdp_ext_f"), bVar.n(), bVar.b(), bVar.l(), bVar.d());
                if (strB2 == null && (strB2 = (String) linkedHashMap2.get("pdp_ext_f")) == null) {
                    strB2 = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMap2.put("pdp_ext_f", strB2);
            }
            strE = bVar.e();
            if (strE != null) {
                linkedHashMap2.put("localSelectedSkuId", strE);
            }
            strJ = bVar.j();
            if (strJ != null) {
                linkedHashMap2.put("selectedSkuIds", strJ);
            }
            strI = bVar.i();
            if (strI != null) {
                linkedHashMap2.put("selectedDeliveryOptionCode", strI);
            }
            strB = bVar.b();
            if (strB != null) {
                linkedHashMap2.put("currentVehicleId", strB);
            }
            linkedHashMap2.put("quantity", String.valueOf(bVar.h()));
            requestValue = bVar.m().toRequestValue();
            if (requestValue != null) {
                linkedHashMap2.put("clientUserActionType", requestValue);
                linkedHashMap2.put("clientUserActionTimeStamp", String.valueOf(System.currentTimeMillis()));
            }
            map = linkedHashMap2;
        }
        gVar.b(bVar.g(), map, new p<JSONObject, String, l>() { // from class: com.aliexpress.android.moduleaidetail.usecase.sku.SkuAdjustUseCase$executeAdjust$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((JSONObject) obj, (String) obj2);
                return l.a;
            }

            public final void invoke(@NotNull JSONObject jSONObject, @NotNull String str6) {
                JSONObject jSONObject2;
                String string2;
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-2101803959")) {
                    iSurgeon5.surgeon$dispatch("-2101803959", new Object[]{this, jSONObject, str6});
                    return;
                }
                i.f(jSONObject, "resultJson");
                i.f(str6, "rawJson");
                JSONObject jSONObject3 = jSONObject.getJSONObject("global");
                Integer numH = (jSONObject3 == null || (jSONObject2 = jSONObject3.getJSONObject("bizContext")) == null || (string2 = jSONObject2.getString("requestId")) == null) ? null : s.h(string2);
                if (numH == null || numH.intValue() == iA) {
                    aIProductDetailViewModel$fireAdjust$1.invoke(jSONObject, str6);
                    return;
                }
                aIProductDetailViewModel$fireAdjust$2.invoke("Stale adjust response: expected=" + iA + ", got=" + numH);
            }
        }, aIProductDetailViewModel$fireAdjust$2);
    }
}
