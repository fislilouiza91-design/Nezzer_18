package com.aliexpress.android.global.experiment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.alibaba.aliexpresshd.home.ui.j0;
import com.alibaba.aliexpresshd.home.ui.k0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.t;
import com.taobao.orange.OrangeConfig;
import com.ut.mini.UTAnalytics;
import dh0.q;
import dh0.u;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.s;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AEGlobalExperimentSDK {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static int d;

    @Nullable
    public static String e;

    @Nullable
    public static String k;
    public static long l;

    @NotNull
    public static final AEGlobalExperimentSDK a = new AEGlobalExperimentSDK();

    @NotNull
    public static final LinkedHashMap b = new LinkedHashMap();

    @NotNull
    public static final ConcurrentHashMap<String, String> c = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, String> f = new ConcurrentHashMap<>();

    @NotNull
    public static final LinkedHashMap g = new LinkedHashMap();

    @NotNull
    public static final LinkedHashMap h = new LinkedHashMap();

    @NotNull
    public static final Handler i = new Handler(Looper.getMainLooper());

    @NotNull
    public static final MtopRepo j = new MtopRepo();

    public static abstract class a {

        /* JADX INFO: renamed from: com.aliexpress.android.global.experiment.AEGlobalExperimentSDK$a$a, reason: collision with other inner class name */
        public static final class C0052a extends a {

            @NotNull
            public static final C0052a a = new C0052a();
        }

        public static final class b extends a {

            @NotNull
            public static final b a = new b();
        }
    }

    public static void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "530836037")) {
            iSurgeon.surgeon$dispatch("530836037", new Object[]{str});
        } else {
            y(a, "Global_AB_Experiment_Load_Empty", i0.k(new Pair[]{new Pair("from", str)}));
        }
    }

    public static void b(String str, String str2, p pVar, BusinessResult businessResult) {
        Object obj;
        Object obj2;
        AEGlobalExperimentSDK aEGlobalExperimentSDK = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "932104487")) {
            iSurgeon.surgeon$dispatch("932104487", new Object[]{str, str2, pVar, businessResult});
            return;
        }
        i.f(pVar, "$apiCallback");
        try {
            boolean zIsSuccessful = businessResult.isSuccessful();
            String str3 = InitSecurityBridge.BLANK_STRING;
            if (zIsSuccessful) {
                Object obj3 = null;
                try {
                    JSONObject jSONObject = JSON.parseObject((String) businessResult.getData()).getJSONObject(AHEWrapperView.DATA);
                    obj2 = Result.constructor-impl(jSONObject == null ? null : jSONObject.getJSONObject("global"));
                } catch (Throwable th) {
                    obj2 = Result.constructor-impl(kotlin.g.a(th));
                }
                if (!Result.isFailure-impl(obj2)) {
                    obj3 = obj2;
                }
                aEGlobalExperimentSDK.v((JSONObject) obj3, str, str2);
                try {
                    com.aliexpress.android.abtest.v2.e.a.i(JSON.parseObject((String) businessResult.getData()));
                    Result.constructor-impl(l.a);
                } catch (Throwable th2) {
                    Result.constructor-impl(kotlin.g.a(th2));
                }
                Boolean bool = Boolean.TRUE;
                String str4 = (String) businessResult.getData();
                if (str4 != null) {
                    str3 = str4;
                }
                pVar.invoke(bool, str3);
            } else {
                y(aEGlobalExperimentSDK, "Global_AB_Experiment_API_Fail", new LinkedHashMap());
                pVar.invoke(Boolean.FALSE, InitSecurityBridge.BLANK_STRING);
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th3) {
            obj = Result.constructor-impl(kotlin.g.a(th3));
        }
        Throwable th4 = Result.exceptionOrNull-impl(obj);
        if (th4 != null) {
            String message = th4.getMessage();
            if (message == null) {
                message = "ignore";
            }
            y(aEGlobalExperimentSDK, "Global_AB_Experiment_API_Error_Catch", i0.k(new Pair[]{new Pair("errMsg", message)}));
        }
    }

    public static void c(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-91727553")) {
            iSurgeon.surgeon$dispatch("-91727553", new Object[]{str, map});
            return;
        }
        AEGlobalExperimentSDK aEGlobalExperimentSDK = a;
        aEGlobalExperimentSDK.getClass();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1743195002")) {
            iSurgeon2.surgeon$dispatch("1743195002", new Object[]{aEGlobalExperimentSDK});
            return;
        }
        String customConfig = OrangeConfig.getInstance().getCustomConfig("ae_global_exps_config", (String) null);
        if (customConfig == null) {
            return;
        }
        j.d("ae_global_exps_config", customConfig);
        f.a(f, "orange_config_updated_timestamp", String.valueOf(System.currentTimeMillis()));
        y(aEGlobalExperimentSDK, "Global_AB_Experiment_Orange_Config_Update", i0.k(new Pair[]{new Pair("value", customConfig)}));
    }

    public static void d(Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1913507554")) {
            iSurgeon.surgeon$dispatch("1913507554", new Object[]{th});
            return;
        }
        String message = th.getMessage();
        if (message == null) {
            message = "ignore";
        }
        y(a, "Global_AB_Experiment_Init_Error_Catch", i0.k(new Pair[]{new Pair("errMsg", message)}));
    }

    public static void e(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1505087150")) {
            iSurgeon.surgeon$dispatch("1505087150", new Object[]{str, str2});
        } else {
            y(a, "Global_AB_Experiment_Load", i0.k(new Pair[]{new Pair("from", str), new Pair("loadJson", str2), new Pair("expValue", JSON.toJSONString(c))}));
        }
    }

    public static void f(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-620546056")) {
            iSurgeon.surgeon$dispatch("-620546056", new Object[]{str, str2, str3});
            return;
        }
        Pair pair = new Pair("from", str);
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        y(a, "Global_AB_Experiment_Country_Not_Match", i0.k(new Pair[]{pair, new Pair("countryCode", str2), new Pair("targetCountry", str3)}));
    }

    public static void g(EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1155960376")) {
            iSurgeon.surgeon$dispatch("1155960376", new Object[]{eventBean});
        } else {
            a.t("login");
        }
    }

    public static final void h(AEGlobalExperimentSDK aEGlobalExperimentSDK) {
        aEGlobalExperimentSDK.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-792874843")) {
            iSurgeon.surgeon$dispatch("-792874843", new Object[]{aEGlobalExperimentSDK});
            return;
        }
        b.clear();
        c.clear();
        h.clear();
        aEGlobalExperimentSDK.z(null, true);
        Intent intent = new Intent();
        intent.setAction("global_experiments_clear_broadcast_event");
        l2.a.b(com.aidc.immortal.a.a).d(intent);
    }

    public static final int i(AEGlobalExperimentSDK aEGlobalExperimentSDK) {
        aEGlobalExperimentSDK.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "495121827")) {
            return ((Integer) iSurgeon.surgeon$dispatch("495121827", new Object[]{aEGlobalExperimentSDK})).intValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_global_exps_config", "req_interval", "30");
        i.e(config, "getInstance()\n          …EY, \"req_interval\", \"30\")");
        Integer numH = s.h(config);
        if (numH == null) {
            return 30;
        }
        return numH.intValue();
    }

    public static final void j(AEGlobalExperimentSDK aEGlobalExperimentSDK, String str, String str2, String str3) throws UnsupportedEncodingException {
        aEGlobalExperimentSDK.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1619220367")) {
            iSurgeon.surgeon$dispatch("1619220367", new Object[]{aEGlobalExperimentSDK, str, str2, str3});
            return;
        }
        e = str2;
        JSONObject object = JSON.parseObject(str3);
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("global_abtest", URLEncoder.encode(object.getString("globalAbtest"), "UTF-8"))});
        String string = object.getString("expBitmap");
        if (string != null && string.length() != 0) {
            String strEncode = URLEncoder.encode(string, "UTF-8");
            i.e(strEncode, "encode(expBitmap, \"UTF-8\")");
            linkedHashMapK.put("exp_bitmap", strEncode);
        }
        aEGlobalExperimentSDK.z(object.getString("dataTrack"), true);
        aEGlobalExperimentSDK.w(object);
        b.putAll(linkedHashMapK);
        y(aEGlobalExperimentSDK, "Global_AB_Experiment_Load", i0.k(new Pair[]{new Pair("from", str), new Pair("loadJson", str3), new Pair("expValue", JSON.toJSONString(c))}));
        if (y51.c.b().a().isDebug()) {
            h.put("loadJSON", str3);
        }
    }

    public static void s(AEGlobalExperimentSDK aEGlobalExperimentSDK, final String str) {
        Object obj;
        Object obj2;
        final int i2 = 0;
        int i3 = 1;
        aEGlobalExperimentSDK.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1138607088")) {
            iSurgeon.surgeon$dispatch("1138607088", new Object[]{aEGlobalExperimentSDK, str, null});
            return;
        }
        MtopRepo mtopRepo = j;
        String strB = mtopRepo.b("ae_global_exps_api");
        if (strB == null || strB.length() == 0) {
            aEGlobalExperimentSDK.m(new com.aliexpress.android.aesearch.category.module.content.floor.lv3.b(str, i3));
            return;
        }
        final String strB2 = mtopRepo.b("ae_global_exps_api_country");
        final String strG = tg0.e.q().g();
        if (!i.a(strB2, strG)) {
            aEGlobalExperimentSDK.m(new Runnable() { // from class: com.aliexpress.android.global.experiment.b
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i2) {
                        case 0:
                            AEGlobalExperimentSDK.f((String) str, (String) strB2, (String) strG);
                            break;
                        default:
                            KRHomeFragmentV5.source.2.a.j1((List) str, (KRHomeFragmentV5.source.2.a) strB2, (KRHomeFragmentV5) strG);
                            break;
                    }
                }
            });
            return;
        }
        e = null;
        JSONObject object = JSON.parseObject(strB);
        try {
            obj = Result.constructor-impl(URLEncoder.encode(object.getString("globalAbtest"), "UTF-8"));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str2 = (String) obj;
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        try {
            String string = object.getString("expBitmap");
            obj2 = Result.constructor-impl(string == null ? null : URLEncoder.encode(string, "UTF-8"));
        } catch (Throwable th2) {
            obj2 = Result.constructor-impl(kotlin.g.a(th2));
        }
        String str3 = (String) (Result.isFailure-impl(obj2) ? null : obj2);
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("global_abtest", str2)});
        if (str3 != null && str3.length() != 0) {
            linkedHashMapK.put("exp_bitmap", str3);
        }
        aEGlobalExperimentSDK.z(object.getString("dataTrack"), !t.m);
        aEGlobalExperimentSDK.w(object);
        b.putAll(linkedHashMapK);
        aEGlobalExperimentSDK.m(new j0(str, strB, 1));
        if (y51.c.b().a().isDebug()) {
            h.put("loadJSON", strB);
        }
    }

    public static /* synthetic */ void y(AEGlobalExperimentSDK aEGlobalExperimentSDK, String str, LinkedHashMap linkedHashMap) {
        aEGlobalExperimentSDK.x(str, linkedHashMap, a.b.a);
    }

    @Nullable
    public final String A(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "291619096")) {
            return (String) iSurgeon.surgeon$dispatch("291619096", new Object[]{this, str});
        }
        i.f(str, "expKey");
        String str2 = c.get(str);
        if (d == 0) {
            f.a(f, "exp_first_readed_timestamp", String.valueOf(System.currentTimeMillis()));
        }
        d++;
        return str2;
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1189104985")) {
            iSurgeon.surgeon$dispatch("1189104985", new Object[]{this, "NewUserOnBoarding"});
            return;
        }
        MtopRepo mtopRepo = j;
        int i2 = (mtopRepo.b("ae_global_exps_api") == null || !i.a(mtopRepo.b("ae_global_exps_api_country"), tg0.e.q().g())) ? 0 : 1;
        s(this, "NewUserOnBoarding");
        y(this, "Global_AB_Experiment_Activate", i0.k(new Pair[]{new Pair("result", String.valueOf(i2))}));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("result", String.valueOf(i2));
        linkedHashMap.putAll(f);
        x("NewUser_GetABTest", linkedHashMap, a.C0052a.a);
    }

    public final void l(@NotNull final String str, @Nullable final String str2, @NotNull final kv1.l<? super Boolean, l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-311302498")) {
            iSurgeon.surgeon$dispatch("-311302498", new Object[]{this, str, str2, lVar});
            return;
        }
        if (!o() || str2 == null) {
            lVar.invoke(Boolean.FALSE);
        }
        if (i.a(str2, e)) {
            lVar.invoke(Boolean.FALSE);
        } else {
            u(str, str2, new p<Boolean, String, l>() { // from class: com.aliexpress.android.global.experiment.AEGlobalExperimentSDK$activateRealTime$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws UnsupportedEncodingException {
                    invoke(((Boolean) obj).booleanValue(), (String) obj2);
                    return l.a;
                }

                public final void invoke(boolean z, @NotNull String str3) throws UnsupportedEncodingException {
                    Object obj;
                    String jSONString;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "718718271")) {
                        iSurgeon2.surgeon$dispatch("718718271", new Object[]{this, Boolean.valueOf(z), str3});
                        return;
                    }
                    i.f(str3, "json");
                    if (z) {
                        try {
                            JSONObject jSONObject = JSON.parseObject(str3).getJSONObject(AHEWrapperView.DATA);
                            obj = Result.constructor-impl(jSONObject == null ? null : jSONObject.getJSONObject("global"));
                        } catch (Throwable th) {
                            obj = Result.constructor-impl(kotlin.g.a(th));
                        }
                        JSONObject jSONObject2 = (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
                        String str4 = InitSecurityBridge.BLANK_STRING;
                        if (jSONObject2 != null && (jSONString = jSONObject2.toJSONString()) != null) {
                            str4 = jSONString;
                        }
                        AEGlobalExperimentSDK.j(AEGlobalExperimentSDK.a, str, str2, str4);
                    }
                    lVar.invoke(Boolean.valueOf(z));
                }
            });
        }
    }

    public final void m(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1247960")) {
            iSurgeon.surgeon$dispatch("1247960", new Object[]{this, runnable});
        } else {
            i.postDelayed(runnable, 2000L);
        }
    }

    @Nullable
    public final String n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2032252444") ? (String) iSurgeon.surgeon$dispatch("-2032252444", new Object[]{this}) : k;
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-981996856") ? ((Boolean) iSurgeon.surgeon$dispatch("-981996856", new Object[]{this})).booleanValue() : "true".equals(OrangeConfig.getInstance().getConfig("ae_global_exps_config", "realTime", "true"));
    }

    @Nullable
    public final String p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1292691687") ? (String) iSurgeon.surgeon$dispatch("1292691687", new Object[]{this}) : (String) b.get("exp_bitmap");
    }

    @Nullable
    public final String q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1112086440") ? (String) iSurgeon.surgeon$dispatch("-1112086440", new Object[]{this}) : (String) b.get("global_abtest");
    }

    public final void r() {
        Object obj;
        AEGlobalExperimentSDK aEGlobalExperimentSDK = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-490490222")) {
            iSurgeon.surgeon$dispatch("-490490222", new Object[]{this});
            return;
        }
        ConcurrentHashMap<String, String> concurrentHashMap = f;
        concurrentHashMap.put("ab_test_is_new_launch", String.valueOf(dh0.p.h()));
        concurrentHashMap.put("ab_test_init_task_start_timestamp", String.valueOf(System.currentTimeMillis()));
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            com.aliexpress.android.abtest.v2.e eVar = com.aliexpress.android.abtest.v2.e.a;
            AEApp aEApp = com.aidc.immortal.a.a;
            if (aEApp == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
            }
            eVar.h(aEApp);
            q.b.c(jUptimeMillis, SystemClock.uptimeMillis(), "singleAB");
            s(aEGlobalExperimentSDK, "launch");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1549993034")) {
                iSurgeon2.surgeon$dispatch("-1549993034", new Object[]{aEGlobalExperimentSDK});
            } else {
                AEApp aEApp2 = com.aidc.immortal.a.a;
                if (aEApp2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.service.app.BaseApplication");
                }
                aEApp2.registerApplicationCallbacks(new e());
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1716154030")) {
                iSurgeon3.surgeon$dispatch("1716154030", new Object[]{aEGlobalExperimentSDK});
            } else {
                EventCenter.b().e(new com.aliexpress.android.aeaicart.usecase.h(1), new EventType[]{EventType.build("AccountEvent", 100), EventType.build("AccountEvent", 102)});
            }
            obj = Result.constructor-impl(l.a);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                aEGlobalExperimentSDK.m(new k0(th, 1));
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-116164675")) {
                iSurgeon4.surgeon$dispatch("-116164675", new Object[]{this});
            } else {
                OrangeConfig.getInstance().registerListener(new String[]{"ae_global_exps_config"}, new c(), true);
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1997087197")) {
                iSurgeon5.surgeon$dispatch("1997087197", new Object[]{this});
            } else {
                l2.a.b(com.aidc.immortal.a.a).c(new BroadcastReceiver() { // from class: com.aliexpress.android.global.experiment.AEGlobalExperimentSDK$registerCountryUpdateReceiver$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // android.content.BroadcastReceiver
                    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "-2032238259")) {
                            iSurgeon6.surgeon$dispatch("-2032238259", new Object[]{this, context, intent});
                            return;
                        }
                        try {
                            AEGlobalExperimentSDK aEGlobalExperimentSDK2 = AEGlobalExperimentSDK.a;
                            if (!aEGlobalExperimentSDK2.o() || !i.a(AEGlobalExperimentSDK.e, tg0.e.q().g())) {
                                AEGlobalExperimentSDK.h(aEGlobalExperimentSDK2);
                                aEGlobalExperimentSDK2.t("countryUpdate");
                            }
                            Result.constructor-impl(l.a);
                        } catch (Throwable th2) {
                            Result.constructor-impl(kotlin.g.a(th2));
                        }
                    }
                }, androidx.appcompat.app.p.a("country_changed_broadcast_event"));
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-38416592")) {
                iSurgeon6.surgeon$dispatch("-38416592", new Object[]{this});
            } else {
                l2.a.b(com.aidc.immortal.a.a).c(new BroadcastReceiver() { // from class: com.aliexpress.android.global.experiment.AEGlobalExperimentSDK$registerUTABReceiver$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // android.content.BroadcastReceiver
                    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
                        ISurgeon iSurgeon7 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon7, "2121162146")) {
                            iSurgeon7.surgeon$dispatch("2121162146", new Object[]{this, context, intent});
                            return;
                        }
                        try {
                            l2.a.b(com.aidc.immortal.a.a).e(this);
                            Result.constructor-impl((String) f.a(AEGlobalExperimentSDK.f, "ab_exp_request_updated_timestamp", String.valueOf(System.currentTimeMillis())));
                        } catch (Throwable th2) {
                            Result.constructor-impl(kotlin.g.a(th2));
                        }
                    }
                }, androidx.appcompat.app.p.a("evo.intent.action.SYNC_REQUEST_COMPLETE"));
            }
            concurrentHashMap.put("exp_loaded_timestamp", String.valueOf(System.currentTimeMillis()));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final void t(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1301728433")) {
            iSurgeon.surgeon$dispatch("1301728433", new Object[]{this, str});
        } else {
            y(this, "Global_AB_Experiment_API_Request", i0.k(new Pair[]{new Pair("from", str)}));
            u(str, tg0.e.q().g(), new p<Boolean, String, l>() { // from class: com.aliexpress.android.global.experiment.AEGlobalExperimentSDK$requestGabApi$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public final void invoke(boolean z, @NotNull String str2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1131177022")) {
                        iSurgeon2.surgeon$dispatch("1131177022", new Object[]{this, Boolean.valueOf(z), str2});
                    } else {
                        i.f(str2, "$noName_1");
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke(((Boolean) obj).booleanValue(), (String) obj2);
                    return l.a;
                }
            });
        }
    }

    public final void u(String str, String str2, p<? super Boolean, ? super String, l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-205882283")) {
            iSurgeon.surgeon$dispatch("-205882283", new Object[]{this, str, str2, pVar});
            return;
        }
        if (u.b(com.aidc.immortal.a.a)) {
            y(this, "Global_AB_Experiment_API_Request", i0.k(new Pair[]{new Pair("from", str)}));
            if (str2 == null) {
                str2 = tg0.e.q().g();
            }
            l = System.currentTimeMillis();
            String strE = com.aliexpress.android.abtest.v2.e.a.e();
            MtopRepo mtopRepo = j;
            i.e(str2, "countryCode");
            mtopRepo.c(str2, strE, new com.aliexpress.android.global.experiment.a(str, str2, pVar));
        }
    }

    public final void v(JSONObject jSONObject, String str, String str2) {
        String jSONString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1877654612")) {
            iSurgeon.surgeon$dispatch("1877654612", new Object[]{this, jSONObject, str, str2});
            return;
        }
        String str3 = InitSecurityBridge.BLANK_STRING;
        if (jSONObject != null && (jSONString = jSONObject.toJSONString()) != null) {
            str3 = jSONString;
        }
        MtopRepo mtopRepo = j;
        mtopRepo.d("ae_global_exps_api", str3);
        mtopRepo.d("ae_global_exps_api_country", str2);
        if (jSONObject != null) {
            jSONObject.getString("dataTrack");
        }
        f.a(f, "ab_exp_request_api_updated_timestamp", String.valueOf(System.currentTimeMillis()));
        y(this, "Global_AB_Experiment_API_Update", i0.k(new Pair[]{new Pair("from", str), new Pair("apiJSON", str3)}));
        Intent intent = new Intent();
        intent.setAction("global_experiments_store_broadcast_event");
        intent.putExtra("from", str);
        l2.a.b(com.aidc.immortal.a.a).d(intent);
        if (y51.c.b().a().isDebug()) {
            h.put("apiJSON", str3);
        }
    }

    public final void w(JSONObject jSONObject) {
        JSONObject jSONObject2;
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "183824312")) {
            iSurgeon.surgeon$dispatch("183824312", new Object[]{this, jSONObject});
            return;
        }
        ConcurrentHashMap<String, String> concurrentHashMap = c;
        concurrentHashMap.clear();
        JSONObject jSONObject3 = jSONObject.getJSONObject("legendVariations");
        if (jSONObject3 != null) {
            for (Map.Entry entry : jSONObject3.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                i.e(str, "key");
                if (value == null || (string2 = value.toString()) == null) {
                    string2 = InitSecurityBridge.BLANK_STRING;
                }
                concurrentHashMap.put(str, string2);
            }
        }
        JSONArray jSONArray = jSONObject.getJSONArray("abResult");
        if (jSONArray == null) {
            return;
        }
        for (Object obj : jSONArray) {
            JSONObject jSONObject4 = obj instanceof JSONObject ? (JSONObject) obj : null;
            if (jSONObject4 != null && (jSONObject2 = jSONObject4.getJSONObject("variation")) != null) {
                for (Map.Entry entry2 : jSONObject2.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    Object value2 = entry2.getValue();
                    i.e(str2, "key");
                    if (value2 == null || (string = value2.toString()) == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    concurrentHashMap.put(str2, string);
                }
            }
        }
    }

    public final void x(String str, LinkedHashMap linkedHashMap, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-625799497")) {
            iSurgeon.surgeon$dispatch("-625799497", new Object[]{this, str, linkedHashMap, aVar});
            return;
        }
        if (j != null) {
            try {
                linkedHashMap.putAll(f);
                linkedHashMap.put("isV2", "true");
                if (i.a(aVar, a.C0052a.a)) {
                    ke.i.E("Page_GlobalAB", str, InitSecurityBridge.BLANK_STRING, linkedHashMap);
                } else {
                    ke.i.t("Page_GlobalAB", str, linkedHashMap);
                }
                if (y51.c.b().a().isDebug()) {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
                    LinkedHashMap linkedHashMap2 = g;
                    String str2 = simpleDateFormat.format(new Date());
                    i.e(str2, "sdf.format(Date())");
                    linkedHashMap2.put(str2, str);
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public final void z(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1349301738")) {
            iSurgeon.surgeon$dispatch("-1349301738", new Object[]{this, str, Boolean.valueOf(z)});
            return;
        }
        if (j != null) {
            if (str == null || str.length() <= 0) {
                k = null;
                if (z) {
                    UTAnalytics.getInstance().getDefaultTracker().removeGlobalProperty("global-utparam");
                    return;
                }
                return;
            }
            String jSONString = JSON.toJSONString(h0.b(new Pair("utabtest", str)));
            k = jSONString;
            if (z) {
                UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("global-utparam", jSONString);
            }
        }
    }
}
