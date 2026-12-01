package com.aliexpress.android.aesearch.common.addcartoverlay.usecase;

import android.os.Build;
import android.taobao.windvane.extra.uc.u;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.addcartoverlay.repo.AddCartOverlayFatigueRepoImpl;
import com.aliexpress.android.aesearch.common.addcartoverlay.repo.RemoteAddCartOverlayDataSource;
import com.aliexpress.android.aesearch.srp.module.addcartoverlay.SRPAddCartOverlayModule$addCartOverlayUseCase$2;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.performance.DeviceEvaluateManager;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.framework.pojo.Province;
import com.ut.device.UTDevice;
import ix.c;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import jx.b;
import jx.d;
import jx.e;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final c c;

    @NotNull
    public final AddCartOverlayFatigueRepoImpl d;

    @NotNull
    public final String e;

    @NotNull
    public final kv1.a<Integer> f;

    @NotNull
    public final kv1.a<JSONObject> g;

    @NotNull
    public final kv1.a<JSONObject> h;

    @NotNull
    public final kv1.a<Map<String, String>> i;

    @NotNull
    public final kv1.a<String> j;
    public boolean k;

    @Nullable
    public b l;

    @NotNull
    public jx.a m;

    @Nullable
    public volatile String n;

    public a() {
        throw null;
    }

    public a(String str, String str2, AddCartOverlayFatigueRepoImpl addCartOverlayFatigueRepoImpl, String str3, kv1.a aVar, kv1.a aVar2, SRPAddCartOverlayModule$addCartOverlayUseCase$2.AnonymousClass3 anonymousClass3, kv1.a aVar3, kv1.a aVar4, int i) {
        RemoteAddCartOverlayDataSource remoteAddCartOverlayDataSource = new RemoteAddCartOverlayDataSource();
        kv1.a<JSONObject> aVar5 = (i & 128) != 0 ? new kv1.a() { // from class: com.aliexpress.android.aesearch.common.addcartoverlay.usecase.AddCartOverlayRequestUseCase$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final Void invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-944510626")) {
                    return (Void) iSurgeon.surgeon$dispatch("-944510626", new Object[]{this});
                }
                return null;
            }
        } : anonymousClass3;
        i.f(str3, "fatigueStoreKey");
        i.f(aVar5, "overlayStyleProvider");
        i.f(aVar4, "sversionProvider");
        this.a = str;
        this.b = str2;
        this.c = remoteAddCartOverlayDataSource;
        this.d = addCartOverlayFatigueRepoImpl;
        this.e = str3;
        this.f = aVar;
        this.g = aVar2;
        this.h = aVar5;
        this.i = aVar3;
        this.j = aVar4;
        this.m = new jx.a(0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:91:0x0193  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v57, types: [com.aliexpress.android.aesearch.common.addcartoverlay.usecase.AddCartOverlayRequestUseCase$trigger$1] */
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
    public static void i(final a aVar, final e eVar) {
        int intValue;
        JSONObject jSONObject;
        int iA;
        boolean zBooleanValue;
        String jSONString;
        String str;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        Map map;
        String string;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1321974446")) {
            iSurgeon.surgeon$dispatch("1321974446", new Object[]{aVar, eVar, null});
            return;
        }
        if (aVar.d(eVar.e()) && !aVar.k) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1654243154")) {
                intValue = ((Integer) iSurgeon2.surgeon$dispatch("-1654243154", new Object[]{aVar})).intValue();
            } else {
                JSONObject jSONObject6 = (JSONObject) aVar.h.invoke();
                if (jSONObject6 != null) {
                    intValue = jSONObject6.getIntValue("fatigueByDayForOverlay");
                } else {
                    JSONObject jSONObject7 = (JSONObject) aVar.g.invoke();
                    intValue = (jSONObject7 == null || (jSONObject = jSONObject7.getJSONObject("extParams")) == null) ? 0 : jSONObject.getIntValue("fatigueByDayForOverlay");
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "2007738539")) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("2007738539", new Object[]{aVar, Integer.valueOf(intValue)})).booleanValue();
            } else if (intValue <= 0) {
                zBooleanValue = true;
            } else {
                String strH = aVar.h();
                ix.a aVarA = aVar.d.a(aVar.e);
                if (aVarA == null) {
                    iA = 0;
                } else {
                    if (!i.a(aVarA.b(), strH)) {
                        aVarA = null;
                    }
                    if (aVarA != null) {
                        iA = aVarA.a();
                    } else {
                        iA = 0;
                    }
                }
                if (iA < intValue) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = false;
                }
            }
            if (zBooleanValue) {
                if (!(eVar.d().length() == 0) && eVar.c() >= 0 && eVar.b() >= 0) {
                    aVar.l = null;
                    aVar.n = null;
                    aVar.k = true;
                    String str2 = aVar.a;
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "2033144330")) {
                        map = (Map) iSurgeon4.surgeon$dispatch("2033144330", new Object[]{aVar, eVar});
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        kv1.a<JSONObject> aVar2 = aVar.g;
                        JSONObject jSONObject8 = (JSONObject) aVar2.invoke();
                        JSONObject jSONObject9 = jSONObject8 != null ? jSONObject8.getJSONObject("extParams") : null;
                        linkedHashMap.put("scenario", "appOverlayRecommend");
                        linkedHashMap.put("originScenario", aVar.b);
                        String string2 = jSONObject9 != null ? jSONObject9.getString("pvId") : null;
                        if (string2 == null) {
                            string2 = InitSecurityBridge.BLANK_STRING;
                        }
                        if (string2.length() == 0) {
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon5, "1246636031")) {
                                string2 = (String) iSurgeon5.surgeon$dispatch("1246636031", new Object[]{aVar, jSONObject8});
                            } else {
                                Object obj7 = (jSONObject8 == null || (jSONObject4 = jSONObject8.getJSONObject("trace")) == null || (jSONObject5 = jSONObject4.getJSONObject("utLogMap")) == null) ? null : jSONObject5.get("algo_pvid");
                                if (obj7 instanceof String) {
                                    string2 = (String) obj7;
                                } else if (obj7 instanceof JSONArray) {
                                    Object objJ = y.J(0, (List) obj7);
                                    string2 = objJ instanceof String ? (String) objJ : null;
                                    if (string2 == null) {
                                        string2 = InitSecurityBridge.BLANK_STRING;
                                    }
                                } else {
                                    string2 = InitSecurityBridge.BLANK_STRING;
                                }
                            }
                        }
                        linkedHashMap.put("originPvId", string2);
                        linkedHashMap.put("currentItemList", eVar.d());
                        linkedHashMap.put("cartItemList", eVar.d());
                        String string3 = jSONObject8 != null ? jSONObject8.getString("streamId") : null;
                        if (string3 == null) {
                            string3 = InitSecurityBridge.BLANK_STRING;
                        }
                        linkedHashMap.put("streamId", string3);
                        linkedHashMap.put("originPageIndex", String.valueOf(((Number) aVar.f.invoke()).intValue()));
                        linkedHashMap.put("currentPosition", String.valueOf(eVar.c()));
                        if (aVar.m.b() > 0) {
                            JSONObject jSONObject10 = new JSONObject();
                            JSONObject jSONObject11 = new JSONObject();
                            jSONObject11.put("times", Integer.valueOf(aVar.m.b()));
                            jSONObject11.put("lastPosition", Integer.valueOf(aVar.m.a()));
                            jSONObject10.put("queryInfo", jSONObject11);
                            String jSONString2 = jSONObject10.toJSONString();
                            i.e(jSONString2, "historyJson.toJSONString()");
                            linkedHashMap.put("insertHistory", jSONString2);
                        }
                        Map map2 = (Map) aVar.i.invoke();
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        boolean zSupport = InstrumentAPI.support(iSurgeon6, "724397437");
                        kv1.a<String> aVar3 = aVar.j;
                        if (zSupport) {
                            jSONString = (String) iSurgeon6.surgeon$dispatch("724397437", new Object[]{aVar, map2});
                        } else {
                            JSONObject jSONObjectA = u.a("supportMuise", "true", "supportNJ", "true");
                            jSONObjectA.put("supportTab", "true");
                            jSONObjectA.put("sversion", aVar3.invoke());
                            for (Map.Entry entry : map2.entrySet()) {
                                String str3 = (String) entry.getKey();
                                String str4 = (String) entry.getValue();
                                if (str3.length() > 0 && str4.length() > 0) {
                                    jSONObjectA.put(str3, str4);
                                }
                            }
                            jSONString = jSONObjectA.toJSONString();
                            i.e(jSONString, "config.toJSONString()");
                        }
                        linkedHashMap.put("extraConfig", jSONString);
                        linkedHashMap.put("appId", aVar.a);
                        linkedHashMap.put("supportNJ", "true");
                        linkedHashMap.put("n", "20");
                        linkedHashMap.put("page", "1");
                        linkedHashMap.put("chituBiz", "AliExpressPhoneSearch");
                        linkedHashMap.put("sversion", aVar3.invoke());
                        ISurgeon iSurgeon7 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon7, "416225458")) {
                            iSurgeon7.surgeon$dispatch("416225458", new Object[]{aVar, linkedHashMap});
                        } else {
                            String utdid = UTDevice.getUtdid(com.aidc.immortal.a.a);
                            if (utdid == null) {
                                utdid = InitSecurityBridge.BLANK_STRING;
                            }
                            linkedHashMap.put("utd_id", utdid);
                            String strC = ne.a.c(com.aidc.immortal.a.a);
                            if (strC == null) {
                                strC = InitSecurityBridge.BLANK_STRING;
                            }
                            linkedHashMap.put("deviceId", strC);
                            linkedHashMap.put("clientType", "android");
                            linkedHashMap.put("appVersion", String.valueOf(wa0.b.b()));
                            String strB = wa0.a.b();
                            if (strB == null) {
                                strB = InitSecurityBridge.BLANK_STRING;
                            }
                            linkedHashMap.put("ttid", strB);
                            String strFindLocale = Env.findLocale();
                            if (strFindLocale == null) {
                                strFindLocale = InitSecurityBridge.BLANK_STRING;
                            }
                            linkedHashMap.put("locale", strFindLocale);
                            try {
                                linkedHashMap.put("deviceLevel", String.valueOf(DeviceEvaluateManager.a.d()));
                            } catch (Throwable unused) {
                            }
                            String appLanguage = tg0.i.e().getAppLanguage();
                            if (appLanguage == null || (str = (String) y.I(w.M(appLanguage, new String[]{"_"}, 0, 6))) == null) {
                                str = "en";
                            }
                            linkedHashMap.put("lang", str);
                            try {
                                String strA = sc.c.a();
                                if (strA == null) {
                                    strA = InitSecurityBridge.BLANK_STRING;
                                }
                                obj = Result.constructor-impl(strA);
                            } catch (Throwable th) {
                                obj = Result.constructor-impl(g.a(th));
                            }
                            if (Result.isFailure-impl(obj)) {
                                obj = InitSecurityBridge.BLANK_STRING;
                            }
                            linkedHashMap.put("_lang", obj);
                            String strG = tg0.e.q().g();
                            if (strG == null) {
                                strG = InitSecurityBridge.BLANK_STRING;
                            }
                            linkedHashMap.put("shpt_co", strG);
                            String str5 = Build.VERSION.RELEASE;
                            if (str5 == null) {
                                str5 = InitSecurityBridge.BLANK_STRING;
                            }
                            linkedHashMap.put("os_version", str5);
                            String strC2 = wa0.b.c();
                            if (strC2 == null) {
                                strC2 = InitSecurityBridge.BLANK_STRING;
                            }
                            linkedHashMap.put("app_client_v", strC2);
                            try {
                                City cityA = tg0.b.c().a();
                                String str6 = cityA != null ? cityA.code : null;
                                if (str6 == null) {
                                    str6 = InitSecurityBridge.BLANK_STRING;
                                }
                                obj2 = Result.constructor-impl(str6);
                            } catch (Throwable th2) {
                                obj2 = Result.constructor-impl(g.a(th2));
                            }
                            if (Result.isFailure-impl(obj2)) {
                                obj2 = InitSecurityBridge.BLANK_STRING;
                            }
                            linkedHashMap.put("_city", obj2);
                            try {
                                Province provinceB = k.a().b();
                                String str7 = provinceB != null ? provinceB.code : null;
                                if (str7 == null) {
                                    str7 = InitSecurityBridge.BLANK_STRING;
                                }
                                obj3 = Result.constructor-impl(str7);
                            } catch (Throwable th3) {
                                obj3 = Result.constructor-impl(g.a(th3));
                            }
                            if (Result.isFailure-impl(obj3)) {
                                obj3 = InitSecurityBridge.BLANK_STRING;
                            }
                            linkedHashMap.put("_state", obj3);
                            try {
                                String strA2 = sc.a.a();
                                if (strA2 == null) {
                                    strA2 = InitSecurityBridge.BLANK_STRING;
                                }
                                obj4 = Result.constructor-impl(strA2);
                            } catch (Throwable th4) {
                                obj4 = Result.constructor-impl(g.a(th4));
                            }
                            if (Result.isFailure-impl(obj4)) {
                                obj4 = InitSecurityBridge.BLANK_STRING;
                            }
                            String str8 = (String) obj4;
                            linkedHashMap.put("currency", str8);
                            linkedHashMap.put("_currency", str8);
                            try {
                                String strG2 = tg0.e.q().g();
                                if (strG2 == null) {
                                    strG2 = InitSecurityBridge.BLANK_STRING;
                                }
                                obj5 = Result.constructor-impl(strG2);
                            } catch (Throwable th5) {
                                obj5 = Result.constructor-impl(g.a(th5));
                            }
                            if (Result.isFailure-impl(obj5)) {
                                obj5 = InitSecurityBridge.BLANK_STRING;
                            }
                            linkedHashMap.put("shipToCountry", obj5);
                            try {
                                if (j61.a.b().k()) {
                                    String strValueOf = String.valueOf(j61.a.b().c().memberSeq);
                                    linkedHashMap.put(InitSecurityBridge.ARGS_USER_ID, strValueOf);
                                    linkedHashMap.put("userMemberSeq", strValueOf);
                                }
                            } catch (Throwable unused2) {
                            }
                            try {
                                obj6 = Result.constructor-impl(jy.a.a.c());
                            } catch (Throwable th6) {
                                obj6 = Result.constructor-impl(g.a(th6));
                            }
                            if (Result.isFailure-impl(obj6)) {
                                obj6 = InitSecurityBridge.BLANK_STRING;
                            }
                            if (((String) obj6).length() <= 0) {
                                obj6 = null;
                            }
                            String str9 = (String) obj6;
                            if (str9 != null) {
                                linkedHashMap.put("userid_algo", str9);
                            }
                        }
                        ISurgeon iSurgeon8 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon8, "-892741647")) {
                            jSONObject2 = (JSONObject) iSurgeon8.surgeon$dispatch("-892741647", new Object[]{aVar});
                        } else {
                            JSONObject jSONObject12 = (JSONObject) aVar.h.invoke();
                            if (jSONObject12 != null) {
                                jSONObject2 = jSONObject12.getJSONObject("overlayParams");
                            } else {
                                JSONObject jSONObject13 = (JSONObject) aVar2.invoke();
                                jSONObject2 = (jSONObject13 == null || (jSONObject3 = jSONObject13.getJSONObject("extParams")) == null) ? null : jSONObject3.getJSONObject("overlayParams");
                            }
                        }
                        if (jSONObject2 != null) {
                            for (Map.Entry entry2 : jSONObject2.entrySet()) {
                                String str10 = (String) entry2.getKey();
                                Object value = entry2.getValue();
                                i.e(str10, "key");
                                ISurgeon iSurgeon9 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon9, "-1829497297")) {
                                    string = (String) iSurgeon9.surgeon$dispatch("-1829497297", new Object[]{aVar, value});
                                } else if (value instanceof String) {
                                    string = (String) value;
                                } else {
                                    string = value == null ? InitSecurityBridge.BLANK_STRING : value.toString();
                                }
                                linkedHashMap.put(str10, string);
                            }
                        }
                        map = linkedHashMap;
                    }
                    final l lVar = null;
                    aVar.c.a(new jx.c(str2, map), new q<JSONObject, Integer, String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.common.addcartoverlay.usecase.AddCartOverlayRequestUseCase$trigger$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj8, Object obj9, Object obj10) {
                            invoke((JSONObject) obj8, ((Number) obj9).intValue(), (String) obj10);
                            return kotlin.l.a;
                        }

                        public final void invoke(@Nullable JSONObject jSONObject14, int i, @NotNull String str11) {
                            ISurgeon iSurgeon10 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon10, "-1114966774")) {
                                iSurgeon10.surgeon$dispatch("-1114966774", new Object[]{this, jSONObject14, Integer.valueOf(i), str11});
                                return;
                            }
                            i.f(str11, "<anonymous parameter 2>");
                            a aVar4 = this.this$0;
                            aVar4.k = false;
                            if (jSONObject14 == null || i != 0) {
                                l<b, kotlin.l> lVar2 = lVar;
                                if (lVar2 != null) {
                                    lVar2.invoke((Object) null);
                                    return;
                                }
                                return;
                            }
                            b bVarE = aVar4.e(jSONObject14, eVar);
                            if (bVarE != null) {
                                a aVar5 = this.this$0;
                                aVar5.l = bVarE;
                                aVar5.m = new jx.a(aVar5.m.b() + 1, eVar.c());
                            }
                            l<b, kotlin.l> lVar3 = lVar;
                            if (lVar3 != null) {
                                lVar3.invoke(bVarE);
                            }
                        }
                    });
                }
            }
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1904483694")) {
            iSurgeon.surgeon$dispatch("-1904483694", new Object[]{this});
        } else {
            this.l = null;
        }
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "155404074") ? (String) iSurgeon.surgeon$dispatch("155404074", new Object[]{this}) : this.n;
    }

    @Nullable
    public final b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-748564512") ? (b) iSurgeon.surgeon$dispatch("-748564512", new Object[]{this}) : this.l;
    }

    public final boolean d(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1526531002")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1526531002", new Object[]{this, jSONObject})).booleanValue();
        }
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("extraParams") : null;
        if (jSONObject2 == null) {
            return false;
        }
        return i.a(jSONObject2.getString("cardDisplayType"), "overlay");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:93:0x0151  */
    @Nullable
    public final b e(@Nullable JSONObject jSONObject, @NotNull e eVar) {
        Object obj;
        JSONObject jSONObject2;
        boolean zBooleanValue;
        JSONArray jSONArray;
        d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2074839737")) {
            return (b) iSurgeon.surgeon$dispatch("2074839737", new Object[]{this, jSONObject, eVar});
        }
        i.f(eVar, AHEWrapperView.DATA);
        JSONObject jSONObject3 = jSONObject.getJSONObject("body");
        if (jSONObject3 != null) {
            try {
                if (!i.a(this.a, "21006")) {
                    Object obj2 = jSONObject3.get("result");
                    if (obj2 instanceof JSONArray) {
                        if (((JSONArray) obj2).isEmpty()) {
                            jSONObject3 = null;
                        } else {
                            jSONObject3 = ((JSONArray) obj2).getJSONObject(0);
                        }
                    } else if (obj2 instanceof JSONObject) {
                        jSONObject3 = (JSONObject) obj2;
                    } else {
                        jSONObject3 = null;
                    }
                }
                obj = Result.constructor-impl(jSONObject3);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            JSONObject jSONObject4 = (JSONObject) obj;
            if (jSONObject4 != null && (jSONObject2 = jSONObject4.getJSONObject("mods")) != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1159517121")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1159517121", new Object[]{this, jSONObject2})).booleanValue();
                } else {
                    Object obj3 = jSONObject2.get("listItems");
                    if (!(obj3 instanceof JSONArray) || ((Collection) obj3).isEmpty()) {
                        Object obj4 = jSONObject2.get("itemList");
                        JSONObject jSONObject5 = obj4 instanceof JSONObject ? (JSONObject) obj4 : null;
                        if (jSONObject5 != null) {
                            Object obj5 = jSONObject5.get("content");
                            if ((obj5 instanceof JSONArray) && !((Collection) obj5).isEmpty()) {
                                zBooleanValue = true;
                            }
                        }
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = true;
                    }
                }
                if (zBooleanValue) {
                    JSONObject jSONObject6 = jSONObject2.getJSONObject("pageTitle");
                    String string = jSONObject6 != null ? jSONObject6.getString("tItemType") : null;
                    if (!(string == null || string.length() == 0) && (jSONArray = jSONObject4.getJSONArray("templates")) != null) {
                        int size = jSONArray.size();
                        for (int i = 0; i < size; i++) {
                            JSONObject jSONObject7 = jSONArray.getJSONObject(i);
                            if (jSONObject7 != null && i.a(jSONObject7.getString("templateName"), string)) {
                                String string2 = jSONObject7.getString("templateName");
                                String str = InitSecurityBridge.BLANK_STRING;
                                if (string2 == null) {
                                    string2 = InitSecurityBridge.BLANK_STRING;
                                }
                                String string3 = jSONObject7.getString("version");
                                if (string3 == null) {
                                    string3 = InitSecurityBridge.BLANK_STRING;
                                }
                                String string4 = jSONObject7.getString(DialogData.ActionBtn.ACTION_URL);
                                if (string4 != null) {
                                    str = string4;
                                }
                                dVar = new d(string2, string3, str);
                                if (dVar != null) {
                                    return new b(jSONObject4, dVar, eVar.d(), eVar.c(), System.currentTimeMillis(), eVar.a());
                                }
                            }
                        }
                        dVar = null;
                        if (dVar != null) {
                            return new b(jSONObject4, dVar, eVar.d(), eVar.c(), System.currentTimeMillis(), eVar.a());
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1449165140")) {
            iSurgeon.surgeon$dispatch("1449165140", new Object[]{this});
            return;
        }
        String strH = h();
        AddCartOverlayFatigueRepoImpl addCartOverlayFatigueRepoImpl = this.d;
        String str = this.e;
        ix.a aVarA = addCartOverlayFatigueRepoImpl.a(str);
        addCartOverlayFatigueRepoImpl.b(str, new ix.a(strH, i.a(aVarA != null ? aVarA.b() : null, strH) ? 1 + aVarA.a() : 1));
    }

    public final void g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-419751692")) {
            iSurgeon.surgeon$dispatch("-419751692", new Object[]{this, str});
        } else {
            this.n = str;
        }
    }

    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1037957208")) {
            return (String) iSurgeon.surgeon$dispatch("1037957208", new Object[]{this});
        }
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
        i.e(str, "SimpleDateFormat(DAY_KEY…Locale.US).format(Date())");
        return str;
    }
}
