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
import com.aliexpress.component.performance.DeviceEvaluateManager;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.framework.pojo.Province;
import com.aliexpress.module.module_store.SellerStoreActivity;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.iap.ac.android.rpc.multigateway.RpcGatewayConstants;
import com.taobao.accs.common.Constants;
import com.taobao.ju.track.param.BaseParamBuilder;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import com.taobao.tbdeviceevaluator.DeviceHelper;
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
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f18638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f18639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final c f18640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final AddCartOverlayFatigueRepoImpl f18641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f18642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final kv1.a<Integer> f18643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final kv1.a<JSONObject> f18644g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final kv1.a<JSONObject> f18645h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final kv1.a<Map<String, String>> f18646i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final kv1.a<String> f18647j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f18648k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public b f18649l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public jx.a f18650m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public volatile String f18651n;

    public a() {
        throw null;
    }

    public a(String str, String str2, AddCartOverlayFatigueRepoImpl addCartOverlayFatigueRepoImpl, String fatigueStoreKey, kv1.a aVar, kv1.a aVar2, SRPAddCartOverlayModule$addCartOverlayUseCase$2.AnonymousClass3 anonymousClass3, kv1.a aVar3, kv1.a sversionProvider, int i12) {
        RemoteAddCartOverlayDataSource remoteAddCartOverlayDataSource = new RemoteAddCartOverlayDataSource();
        kv1.a<JSONObject> overlayStyleProvider = anonymousClass3;
        overlayStyleProvider = (i12 & 128) != 0 ? new kv1.a() { // from class: com.aliexpress.android.aesearch.common.addcartoverlay.usecase.AddCartOverlayRequestUseCase$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // kv1.a
            @Nullable
            public final Void invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-944510626")) {
                    return (Void) iSurgeon.surgeon$dispatch("-944510626", new Object[]{this});
                }
                return null;
            }
        } : overlayStyleProvider;
        i.f(fatigueStoreKey, "fatigueStoreKey");
        i.f(overlayStyleProvider, "overlayStyleProvider");
        i.f(sversionProvider, "sversionProvider");
        this.f18638a = str;
        this.f18639b = str2;
        this.f18640c = remoteAddCartOverlayDataSource;
        this.f18641d = addCartOverlayFatigueRepoImpl;
        this.f18642e = fatigueStoreKey;
        this.f18643f = aVar;
        this.f18644g = aVar2;
        this.f18645h = overlayStyleProvider;
        this.f18646i = aVar3;
        this.f18647j = sversionProvider;
        this.f18650m = new jx.a(0, 0);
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
        Object objM197constructorimpl;
        Object objM197constructorimpl2;
        Object objM197constructorimpl3;
        Object objM197constructorimpl4;
        Object objM197constructorimpl5;
        Object objM197constructorimpl6;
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
        if (aVar.d(eVar.e()) && !aVar.f18648k) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1654243154")) {
                intValue = ((Integer) iSurgeon2.surgeon$dispatch("-1654243154", new Object[]{aVar})).intValue();
            } else {
                JSONObject jSONObjectInvoke = aVar.f18645h.invoke();
                if (jSONObjectInvoke != null) {
                    intValue = jSONObjectInvoke.getIntValue("fatigueByDayForOverlay");
                } else {
                    JSONObject jSONObjectInvoke2 = aVar.f18644g.invoke();
                    intValue = (jSONObjectInvoke2 == null || (jSONObject = jSONObjectInvoke2.getJSONObject(SellerStoreActivity.EXT_PARAMS)) == null) ? 0 : jSONObject.getIntValue("fatigueByDayForOverlay");
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "2007738539")) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("2007738539", new Object[]{aVar, Integer.valueOf(intValue)})).booleanValue();
            } else if (intValue <= 0) {
                zBooleanValue = true;
            } else {
                String strH = aVar.h();
                ix.a aVarA = aVar.f18641d.a(aVar.f18642e);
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
                    aVar.f18649l = null;
                    aVar.f18651n = null;
                    aVar.f18648k = true;
                    String str2 = aVar.f18638a;
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "2033144330")) {
                        map = (Map) iSurgeon4.surgeon$dispatch("2033144330", new Object[]{aVar, eVar});
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        kv1.a<JSONObject> aVar2 = aVar.f18644g;
                        JSONObject jSONObjectInvoke3 = aVar2.invoke();
                        JSONObject jSONObject6 = jSONObjectInvoke3 != null ? jSONObjectInvoke3.getJSONObject(SellerStoreActivity.EXT_PARAMS) : null;
                        linkedHashMap.put("scenario", "appOverlayRecommend");
                        linkedHashMap.put("originScenario", aVar.f18639b);
                        String string2 = jSONObject6 != null ? jSONObject6.getString("pvId") : null;
                        if (string2 == null) {
                            string2 = "";
                        }
                        if (string2.length() == 0) {
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon5, "1246636031")) {
                                string2 = (String) iSurgeon5.surgeon$dispatch("1246636031", new Object[]{aVar, jSONObjectInvoke3});
                            } else {
                                Object obj = (jSONObjectInvoke3 == null || (jSONObject4 = jSONObjectInvoke3.getJSONObject(AgooConstants.MESSAGE_TRACE)) == null || (jSONObject5 = jSONObject4.getJSONObject("utLogMap")) == null) ? null : jSONObject5.get("algo_pvid");
                                if (obj instanceof String) {
                                    string2 = (String) obj;
                                } else if (obj instanceof JSONArray) {
                                    Object objJ = y.J(0, (List) obj);
                                    string2 = objJ instanceof String ? (String) objJ : null;
                                    if (string2 == null) {
                                        string2 = "";
                                    }
                                } else {
                                    string2 = "";
                                }
                            }
                        }
                        linkedHashMap.put("originPvId", string2);
                        linkedHashMap.put("currentItemList", eVar.d());
                        linkedHashMap.put("cartItemList", eVar.d());
                        String string3 = jSONObjectInvoke3 != null ? jSONObjectInvoke3.getString("streamId") : null;
                        if (string3 == null) {
                            string3 = "";
                        }
                        linkedHashMap.put("streamId", string3);
                        linkedHashMap.put("originPageIndex", String.valueOf(aVar.f18643f.invoke().intValue()));
                        linkedHashMap.put("currentPosition", String.valueOf(eVar.c()));
                        if (aVar.f18650m.b() > 0) {
                            JSONObject jSONObject7 = new JSONObject();
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put(Constants.KEY_TIMES, Integer.valueOf(aVar.f18650m.b()));
                            jSONObject8.put("lastPosition", Integer.valueOf(aVar.f18650m.a()));
                            jSONObject7.put("queryInfo", jSONObject8);
                            String jSONString2 = jSONObject7.toJSONString();
                            i.e(jSONString2, "historyJson.toJSONString()");
                            linkedHashMap.put("insertHistory", jSONString2);
                        }
                        Map<String, String> mapInvoke = aVar.f18646i.invoke();
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        boolean zSupport = InstrumentAPI.support(iSurgeon6, "724397437");
                        kv1.a<String> aVar3 = aVar.f18647j;
                        if (zSupport) {
                            jSONString = (String) iSurgeon6.surgeon$dispatch("724397437", new Object[]{aVar, mapInvoke});
                        } else {
                            JSONObject jSONObjectA = u.a("supportMuise", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, "supportNJ", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                            jSONObjectA.put("supportTab", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                            jSONObjectA.put("sversion", aVar3.invoke());
                            for (Map.Entry<String, String> entry : mapInvoke.entrySet()) {
                                String key = entry.getKey();
                                String value = entry.getValue();
                                if (key.length() > 0 && value.length() > 0) {
                                    jSONObjectA.put(key, value);
                                }
                            }
                            jSONString = jSONObjectA.toJSONString();
                            i.e(jSONString, "config.toJSONString()");
                        }
                        linkedHashMap.put("extraConfig", jSONString);
                        linkedHashMap.put(RpcGatewayConstants.APP_ID, aVar.f18638a);
                        linkedHashMap.put("supportNJ", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                        linkedHashMap.put("n", "20");
                        linkedHashMap.put("page", "1");
                        linkedHashMap.put("chituBiz", "AliExpressPhoneSearch");
                        linkedHashMap.put("sversion", aVar3.invoke());
                        ISurgeon iSurgeon7 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon7, "416225458")) {
                            iSurgeon7.surgeon$dispatch("416225458", new Object[]{aVar, linkedHashMap});
                        } else {
                            String utdid = UTDevice.getUtdid(com.aidc.immortal.a.f8351a);
                            if (utdid == null) {
                                utdid = "";
                            }
                            linkedHashMap.put("utd_id", utdid);
                            String strC = ne.a.c(com.aidc.immortal.a.f8351a);
                            if (strC == null) {
                                strC = "";
                            }
                            linkedHashMap.put("deviceId", strC);
                            linkedHashMap.put("clientType", "android");
                            linkedHashMap.put("appVersion", String.valueOf(wa0.b.b()));
                            String strB = wa0.a.b();
                            if (strB == null) {
                                strB = "";
                            }
                            linkedHashMap.put("ttid", strB);
                            String strFindLocale = Env.findLocale();
                            if (strFindLocale == null) {
                                strFindLocale = "";
                            }
                            linkedHashMap.put("locale", strFindLocale);
                            try {
                                linkedHashMap.put(DeviceHelper.KEY_DEVICE_LEVEL, String.valueOf(DeviceEvaluateManager.f26418a.d()));
                            } catch (Throwable unused) {
                            }
                            String appLanguage = tg0.i.e().getAppLanguage();
                            if (appLanguage == null || (str = (String) y.I(w.M(appLanguage, new String[]{BaseParamBuilder.DIVIDER}, 0, 6))) == null) {
                                str = "en";
                            }
                            linkedHashMap.put(CommonConstant.ReqAccessTokenParam.LANGUAGE_LABEL, str);
                            try {
                                String strA = sc.c.a();
                                if (strA == null) {
                                    strA = "";
                                }
                                objM197constructorimpl = Result.m197constructorimpl(strA);
                            } catch (Throwable th2) {
                                objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
                            }
                            if (Result.m203isFailureimpl(objM197constructorimpl)) {
                                objM197constructorimpl = "";
                            }
                            linkedHashMap.put("_lang", objM197constructorimpl);
                            String strG = tg0.e.q().g();
                            if (strG == null) {
                                strG = "";
                            }
                            linkedHashMap.put("shpt_co", strG);
                            String str3 = Build.VERSION.RELEASE;
                            if (str3 == null) {
                                str3 = "";
                            }
                            linkedHashMap.put("os_version", str3);
                            String strC2 = wa0.b.c();
                            if (strC2 == null) {
                                strC2 = "";
                            }
                            linkedHashMap.put("app_client_v", strC2);
                            try {
                                City cityA = tg0.b.c().a();
                                String str4 = cityA != null ? cityA.code : null;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                objM197constructorimpl2 = Result.m197constructorimpl(str4);
                            } catch (Throwable th3) {
                                objM197constructorimpl2 = Result.m197constructorimpl(g.a(th3));
                            }
                            if (Result.m203isFailureimpl(objM197constructorimpl2)) {
                                objM197constructorimpl2 = "";
                            }
                            linkedHashMap.put("_city", objM197constructorimpl2);
                            try {
                                Province provinceB = k.a().b();
                                String str5 = provinceB != null ? provinceB.code : null;
                                if (str5 == null) {
                                    str5 = "";
                                }
                                objM197constructorimpl3 = Result.m197constructorimpl(str5);
                            } catch (Throwable th4) {
                                objM197constructorimpl3 = Result.m197constructorimpl(g.a(th4));
                            }
                            if (Result.m203isFailureimpl(objM197constructorimpl3)) {
                                objM197constructorimpl3 = "";
                            }
                            linkedHashMap.put("_state", objM197constructorimpl3);
                            try {
                                String strA2 = sc.a.a();
                                if (strA2 == null) {
                                    strA2 = "";
                                }
                                objM197constructorimpl4 = Result.m197constructorimpl(strA2);
                            } catch (Throwable th5) {
                                objM197constructorimpl4 = Result.m197constructorimpl(g.a(th5));
                            }
                            if (Result.m203isFailureimpl(objM197constructorimpl4)) {
                                objM197constructorimpl4 = "";
                            }
                            String str6 = (String) objM197constructorimpl4;
                            linkedHashMap.put(FirebaseAnalytics.Param.CURRENCY, str6);
                            linkedHashMap.put("_currency", str6);
                            try {
                                String strG2 = tg0.e.q().g();
                                if (strG2 == null) {
                                    strG2 = "";
                                }
                                objM197constructorimpl5 = Result.m197constructorimpl(strG2);
                            } catch (Throwable th6) {
                                objM197constructorimpl5 = Result.m197constructorimpl(g.a(th6));
                            }
                            if (Result.m203isFailureimpl(objM197constructorimpl5)) {
                                objM197constructorimpl5 = "";
                            }
                            linkedHashMap.put("shipToCountry", objM197constructorimpl5);
                            try {
                                if (j61.a.b().k()) {
                                    String strValueOf = String.valueOf(j61.a.b().c().memberSeq);
                                    linkedHashMap.put("userId", strValueOf);
                                    linkedHashMap.put("userMemberSeq", strValueOf);
                                }
                            } catch (Throwable unused2) {
                            }
                            try {
                                objM197constructorimpl6 = Result.m197constructorimpl(jy.a.f57342a.c());
                            } catch (Throwable th7) {
                                objM197constructorimpl6 = Result.m197constructorimpl(g.a(th7));
                            }
                            if (Result.m203isFailureimpl(objM197constructorimpl6)) {
                                objM197constructorimpl6 = "";
                            }
                            if (((String) objM197constructorimpl6).length() <= 0) {
                                objM197constructorimpl6 = null;
                            }
                            String str7 = (String) objM197constructorimpl6;
                            if (str7 != null) {
                                linkedHashMap.put("userid_algo", str7);
                            }
                        }
                        ISurgeon iSurgeon8 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon8, "-892741647")) {
                            jSONObject2 = (JSONObject) iSurgeon8.surgeon$dispatch("-892741647", new Object[]{aVar});
                        } else {
                            JSONObject jSONObjectInvoke4 = aVar.f18645h.invoke();
                            if (jSONObjectInvoke4 != null) {
                                jSONObject2 = jSONObjectInvoke4.getJSONObject("overlayParams");
                            } else {
                                JSONObject jSONObjectInvoke5 = aVar2.invoke();
                                jSONObject2 = (jSONObjectInvoke5 == null || (jSONObject3 = jSONObjectInvoke5.getJSONObject(SellerStoreActivity.EXT_PARAMS)) == null) ? null : jSONObject3.getJSONObject("overlayParams");
                            }
                        }
                        if (jSONObject2 != null) {
                            for (Map.Entry<String, Object> entry2 : jSONObject2.entrySet()) {
                                String key2 = entry2.getKey();
                                Object value2 = entry2.getValue();
                                i.e(key2, "key");
                                ISurgeon iSurgeon9 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon9, "-1829497297")) {
                                    string = (String) iSurgeon9.surgeon$dispatch("-1829497297", new Object[]{aVar, value2});
                                } else if (value2 instanceof String) {
                                    string = (String) value2;
                                } else {
                                    string = value2 == null ? "" : value2.toString();
                                }
                                linkedHashMap.put(key2, string);
                            }
                        }
                        map = linkedHashMap;
                    }
                    final l lVar = null;
                    aVar.f18640c.a(new jx.c(str2, map), new q<JSONObject, Integer, String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.common.addcartoverlay.usecase.AddCartOverlayRequestUseCase$trigger$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        @Override // kv1.q
                        public /* bridge */ /* synthetic */ kotlin.l invoke(JSONObject jSONObject9, Integer num, String str8) {
                            invoke(jSONObject9, num.intValue(), str8);
                            return kotlin.l.f58020a;
                        }

                        public final void invoke(@Nullable JSONObject jSONObject9, int i12, @NotNull String str8) {
                            ISurgeon iSurgeon10 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon10, "-1114966774")) {
                                iSurgeon10.surgeon$dispatch("-1114966774", new Object[]{this, jSONObject9, Integer.valueOf(i12), str8});
                                return;
                            }
                            i.f(str8, "<anonymous parameter 2>");
                            a aVar4 = this.this$0;
                            aVar4.f18648k = false;
                            if (jSONObject9 == null || i12 != 0) {
                                l<b, kotlin.l> lVar2 = lVar;
                                if (lVar2 != null) {
                                    lVar2.invoke(null);
                                    return;
                                }
                                return;
                            }
                            b bVarE = aVar4.e(jSONObject9, eVar);
                            if (bVarE != null) {
                                a aVar5 = this.this$0;
                                aVar5.f18649l = bVarE;
                                aVar5.f18650m = new jx.a(aVar5.f18650m.b() + 1, eVar.c());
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
            this.f18649l = null;
        }
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "155404074") ? (String) iSurgeon.surgeon$dispatch("155404074", new Object[]{this}) : this.f18651n;
    }

    @Nullable
    public final b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-748564512") ? (b) iSurgeon.surgeon$dispatch("-748564512", new Object[]{this}) : this.f18649l;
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
    public final b e(@Nullable JSONObject jSONObject, @NotNull e data) {
        Object objM197constructorimpl;
        JSONObject jSONObject2;
        boolean zBooleanValue;
        JSONArray jSONArray;
        d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2074839737")) {
            return (b) iSurgeon.surgeon$dispatch("2074839737", new Object[]{this, jSONObject, data});
        }
        i.f(data, "data");
        JSONObject jSONObject3 = jSONObject.getJSONObject("body");
        if (jSONObject3 != null) {
            try {
                if (!i.a(this.f18638a, "21006")) {
                    Object obj = jSONObject3.get("result");
                    if (obj instanceof JSONArray) {
                        if (((JSONArray) obj).isEmpty()) {
                            jSONObject3 = null;
                        } else {
                            jSONObject3 = ((JSONArray) obj).getJSONObject(0);
                        }
                    } else if (obj instanceof JSONObject) {
                        jSONObject3 = (JSONObject) obj;
                    } else {
                        jSONObject3 = null;
                    }
                }
                objM197constructorimpl = Result.m197constructorimpl(jSONObject3);
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
            }
            if (Result.m203isFailureimpl(objM197constructorimpl)) {
                objM197constructorimpl = null;
            }
            JSONObject jSONObject4 = (JSONObject) objM197constructorimpl;
            if (jSONObject4 != null && (jSONObject2 = jSONObject4.getJSONObject("mods")) != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1159517121")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1159517121", new Object[]{this, jSONObject2})).booleanValue();
                } else {
                    Object obj2 = jSONObject2.get("listItems");
                    if (!(obj2 instanceof JSONArray) || ((Collection) obj2).isEmpty()) {
                        Object obj3 = jSONObject2.get("itemList");
                        JSONObject jSONObject5 = obj3 instanceof JSONObject ? (JSONObject) obj3 : null;
                        if (jSONObject5 != null) {
                            Object obj4 = jSONObject5.get("content");
                            if ((obj4 instanceof JSONArray) && !((Collection) obj4).isEmpty()) {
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
                        for (int i12 = 0; i12 < size; i12++) {
                            JSONObject jSONObject7 = jSONArray.getJSONObject(i12);
                            if (jSONObject7 != null && i.a(jSONObject7.getString("templateName"), string)) {
                                String string2 = jSONObject7.getString("templateName");
                                if (string2 == null) {
                                    string2 = "";
                                }
                                String string3 = jSONObject7.getString("version");
                                if (string3 == null) {
                                    string3 = "";
                                }
                                String string4 = jSONObject7.getString("url");
                                dVar = new d(string2, string3, string4 != null ? string4 : "");
                                if (dVar != null) {
                                    return new b(jSONObject4, dVar, data.d(), data.c(), System.currentTimeMillis(), data.a());
                                }
                            }
                        }
                        dVar = null;
                        if (dVar != null) {
                            return new b(jSONObject4, dVar, data.d(), data.c(), System.currentTimeMillis(), data.a());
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
        AddCartOverlayFatigueRepoImpl addCartOverlayFatigueRepoImpl = this.f18641d;
        String str = this.f18642e;
        ix.a aVarA = addCartOverlayFatigueRepoImpl.a(str);
        addCartOverlayFatigueRepoImpl.b(str, new ix.a(strH, i.a(aVarA != null ? aVarA.b() : null, strH) ? 1 + aVarA.a() : 1));
    }

    public final void g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-419751692")) {
            iSurgeon.surgeon$dispatch("-419751692", new Object[]{this, str});
        } else {
            this.f18651n = str;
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
