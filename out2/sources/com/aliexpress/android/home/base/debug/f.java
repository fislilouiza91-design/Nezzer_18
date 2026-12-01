package com.aliexpress.android.home.base.debug;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import androidx.appcompat.widget.k;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.media.video.controller.AEDetailVideoControllerView;
import com.aliexpress.module.aekernel.adapter.network.EnvConfig;
import com.aliexpress.service.config.IAppConfig;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.sky.user.manager.z;
import com.aliexpress.w.library.page.mobile.changephone.ChangePhoneSMSDataSource;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import o40.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static int d;
    public static int e;

    @NotNull
    public static final String g;
    public static boolean h;

    @Nullable
    public static String i;
    public static boolean j;

    @NotNull
    public static final f a = new f();

    @NotNull
    public static final ArrayList b = r.i(new String[]{"diamond", "zip_code", "recommendtitle", "ae_home_view", "ae_home_image"});

    @NotNull
    public static String c = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public static final g f = new g();

    public interface a {
        void onSuccess();
    }

    static {
        ib0.a.c().a("debug_disable_global_ab_header", false);
        g = InitSecurityBridge.BLANK_STRING;
        i = InitSecurityBridge.BLANK_STRING;
    }

    public static void a(String str, a aVar, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1194857786")) {
            iSurgeon.surgeon$dispatch("1194857786", new Object[]{str, aVar, businessResult});
            return;
        }
        i.f(str, "$timeStamp");
        int i2 = businessResult.mResultCode;
        f fVar = a;
        if (i2 == 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1349046282")) {
                iSurgeon2.surgeon$dispatch("-1349046282", new Object[]{fVar, str});
            } else {
                c = str;
            }
            fVar.j().d(true);
            fVar.e(aVar);
            b.a.c("氛围白名单添加成功");
            o40.h hVar = o40.h.a;
            String strC0 = j.a.c0();
            if (hVar.c()) {
                System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": 氛围白名单添加成功"));
                if (hVar.d()) {
                    hVar.a().add("氛围白名单添加成功");
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 1) {
            int i3 = d;
            if (i3 < 3) {
                d = i3 + 1;
                b.a.c("重试添加氛围白名单");
                o40.h hVar2 = o40.h.a;
                String strC1 = j.a.c0();
                if (hVar2.c()) {
                    System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC1, ": 重试添加氛围白名单"));
                    if (hVar2.d()) {
                        hVar2.a().add("重试添加氛围白名单");
                    }
                }
                fVar.d(aVar);
                return;
            }
            fVar.j().d(false);
            fVar.e(aVar);
            b.a.c("氛围白名单添加失败，跳过继续执行");
            o40.h hVar3 = o40.h.a;
            String strC2 = j.a.c0();
            if (hVar3.c()) {
                System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC2, ": 氛围白名单添加失败，跳过"));
                if (hVar3.d()) {
                    hVar3.a().add("氛围白名单添加失败，跳过");
                }
            }
            ToastUtil.b(com.aidc.immortal.a.a, 1, "氛围白名单添加失败，跳过");
        }
    }

    public static void b(a aVar, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "329550568")) {
            iSurgeon.surgeon$dispatch("329550568", new Object[]{aVar, businessResult});
            return;
        }
        int i2 = businessResult.mResultCode;
        f fVar = a;
        if (i2 == 0) {
            j = true;
            fVar.j().j(true);
            fVar.f(aVar);
            b.a.c("首页白名单添加成功");
            o40.h hVar = o40.h.a;
            String strC0 = j.a.c0();
            if (hVar.c()) {
                System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": 首页白名单添加成功"));
                if (hVar.d()) {
                    hVar.a().add("首页白名单添加成功");
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 1) {
            int i3 = e;
            int i4 = i3 + 1;
            e = i4;
            if (i4 < 3) {
                e = i3 + 2;
                b.a.c("重试添加首页白名单");
                fVar.e(aVar);
            } else {
                fVar.j().j(false);
                b.a.c("首页白名单添加失败");
                ToastUtil.b(com.aidc.immortal.a.a, 1, "首页白名单添加失败");
            }
        }
    }

    public static void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1218851035")) {
            iSurgeon.surgeon$dispatch("-1218851035", new Object[0]);
            return;
        }
        Activity activity = (Activity) new WeakReference(kb0.a.c().f()).get();
        if (activity != null) {
            Intent intent = new Intent(activity, activity.getClass());
            intent.addFlags(268468224);
            activity.startActivity(intent);
            j = false;
        }
    }

    public final void d(final a aVar) {
        long jCurrentTimeMillis;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1166201642")) {
            iSurgeon.surgeon$dispatch("1166201642", new Object[]{this, aVar});
            return;
        }
        String strK = k();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "826428985")) {
            jCurrentTimeMillis = ((Long) iSurgeon2.surgeon$dispatch("826428985", new Object[]{this, strK})).longValue();
        } else if (TextUtils.isEmpty(strK) || "null".equals(strK)) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("America/Los_Angeles"));
                jCurrentTimeMillis = simpleDateFormat.parse(strK).getTime();
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                jCurrentTimeMillis = 0;
            }
        }
        final String strValueOf = String.valueOf(jCurrentTimeMillis);
        if (TextUtils.isEmpty(c) || !i.a(c, strValueOf) || !j) {
            HashMap map = new HashMap();
            String strC = ne.a.c(com.aidc.immortal.a.a);
            i.e(strC, "getWdmDeviceId(ApplicationContext.getContext())");
            map.put(InitSecurityBridge.ARGS_UTDID, strC);
            map.put("previewTime", strValueOf);
            new gb0.a("mtop.aliexpress.ump.atmoshpere.preview.deviceid.bind", "1.0", NetType.GET, map, false).asyncRequest(new b61.b() { // from class: com.aliexpress.android.home.base.debug.c
                public final void onBusinessResult(BusinessResult businessResult) {
                    f.a(strValueOf, aVar, businessResult);
                }
            });
            return;
        }
        g gVar = f;
        gVar.d(true);
        gVar.j(true);
        o40.h hVar = o40.h.a;
        String strC0 = j.a.c0();
        if (hVar.c()) {
            System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": 氛围和首页白名单已添加，直接返回"));
            if (hVar.d()) {
                hVar.a().add("氛围和首页白名单已添加，直接返回");
            }
        }
        f(aVar);
    }

    public final void e(final a aVar) {
        final int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2058138772")) {
            iSurgeon.surgeon$dispatch("-2058138772", new Object[]{this, aVar});
            return;
        }
        if (!j) {
            HashMap mapB = k.b("action", "add");
            String strC = ne.a.c(com.aidc.immortal.a.a);
            i.e(strC, "getWdmDeviceId(ApplicationContext.getContext())");
            mapB.put("deviceIds", strC);
            new gb0.a("mtop.device.whitelist.operate", "1.0", NetType.GET, mapB, false).asyncRequest(new b61.b() { // from class: com.aliexpress.android.home.base.debug.d
                public final void onBusinessResult(BusinessResult businessResult) {
                    switch (i2) {
                        case 0:
                            f.b((f.a) aVar, businessResult);
                            break;
                        case 1:
                            ChangePhoneSMSDataSource.h(businessResult, (l) aVar);
                            break;
                        default:
                            qp0.a.a((qp0.a) aVar, businessResult);
                            break;
                    }
                }
            });
            return;
        }
        f.j(true);
        b.a.c("首页白名单已添加，直接返回");
        o40.h hVar = o40.h.a;
        String strC0 = j.a.c0();
        if (hVar.c()) {
            System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": 首页白名单已添加，直接返回"));
            if (hVar.d()) {
                hVar.a().add("首页白名单已添加，直接返回");
            }
        }
        f(aVar);
    }

    public final void f(a aVar) {
        final int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "727781164")) {
            iSurgeon.surgeon$dispatch("727781164", new Object[]{this, aVar});
            return;
        }
        if (h.a()) {
            if (aVar == null) {
                return;
            }
            aVar.onSuccess();
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1824933365")) {
                iSurgeon2.surgeon$dispatch("1824933365", new Object[]{this});
            } else {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.aliexpress.android.home.base.debug.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                f.c();
                                break;
                            default:
                                z.d();
                                break;
                        }
                    }
                }, AEDetailVideoControllerView.ControllAutoHideDuration);
            }
        }
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "685416216")) {
            return (String) iSurgeon.surgeon$dispatch("685416216", new Object[]{this});
        }
        Uri.Builder builderBuildUpon = Uri.parse("aliexpress://home?debug_preview=true").buildUpon();
        builderBuildUpon.appendQueryParameter("country", tg0.e.q().g());
        builderBuildUpon.appendQueryParameter("language", tg0.i.e().getAppLanguage());
        builderBuildUpon.appendQueryParameter("env", ib0.a.c().n("gop_cur_env", "USEAST"));
        builderBuildUpon.appendQueryParameter("previewTime", k());
        builderBuildUpon.appendQueryParameter("pageId", ib0.a.c().n("gop_page_id", "homepage"));
        String string = builderBuildUpon.toString();
        i.e(string, "uri.toString()");
        return string;
    }

    @Nullable
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "965498738") ? (String) iSurgeon.surgeon$dispatch("965498738", new Object[]{this}) : ib0.a.c().n("gop_beta_env", InitSecurityBridge.BLANK_STRING);
    }

    @Nullable
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1360461134") ? (String) iSurgeon.surgeon$dispatch("1360461134", new Object[]{this}) : ib0.a.c().n("app_switch_config", EnvConfig.ONLINE.name());
    }

    @NotNull
    public final g j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-178650110") ? (g) iSurgeon.surgeon$dispatch("-178650110", new Object[]{this}) : f;
    }

    @Nullable
    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1793481800") ? (String) iSurgeon.surgeon$dispatch("-1793481800", new Object[]{this}) : ib0.a.c().n("Floor_Mock_Time", InitSecurityBridge.BLANK_STRING);
    }

    @Nullable
    public final String l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "60389468") ? (String) iSurgeon.surgeon$dispatch("60389468", new Object[]{this}) : ib0.a.c().n("gop_page_id", InitSecurityBridge.BLANK_STRING);
    }

    @Nullable
    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1156420486")) {
            return (String) iSurgeon.surgeon$dispatch("-1156420486", new Object[]{this});
        }
        return TextUtils.isEmpty(ib0.a.c().n("gop_version_code", InitSecurityBridge.BLANK_STRING)) ? String.valueOf(wa0.b.b()) : ib0.a.c().n("gop_version_code", InitSecurityBridge.BLANK_STRING);
    }

    public final void n(@Nullable FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-875644152")) {
            iSurgeon.surgeon$dispatch("-875644152", new Object[]{this, fragmentActivity});
        } else {
            Nav.d(fragmentActivity).z("https://m.aliexpress.com/debug-tool/homepage/index.html");
        }
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1763230350") ? ((Boolean) iSurgeon.surgeon$dispatch("-1763230350", new Object[]{this})).booleanValue() : ib0.a.c().a("gop_floor_debug_tip", false);
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1407546425")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1407546425", new Object[]{this})).getClass();
        }
    }

    public final boolean q(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "733541963")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("733541963", new Object[]{this, str})).booleanValue();
        }
        for (String str2 : b) {
            if (str != null && w.u(str, str2, false)) {
                return true;
            }
        }
        return false;
    }

    public final void r(@Nullable String str, @Nullable final a aVar) {
        IAppConfig iAppConfigA;
        char c2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-990547073")) {
            iSurgeon.surgeon$dispatch("-990547073", new Object[]{this, str, aVar});
            return;
        }
        y51.c cVarB = y51.c.b();
        if (cVarB == null || (iAppConfigA = cVarB.a()) == null || !iAppConfigA.isDebug() || str == null || str.length() <= 0) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1831518108")) {
            iSurgeon2.surgeon$dispatch("1831518108", new Object[]{a});
        } else {
            ib0.a.c().u("debug_disable_global_ab_header", true);
        }
        String queryParameter = Uri.parse(str).getQueryParameter("from");
        if (queryParameter == null) {
            queryParameter = "direct";
        }
        HashMap map = new HashMap();
        map.put("from", queryParameter);
        ke.i.u("GOP_GREEN_CODE_SCANNED", map);
        ib0.a.c().A("gop_last_country", tg0.e.q().g());
        ib0.a.c().A("gop_last_lang", tg0.i.e().getAppLanguage());
        boolean zA = i.a(g, str);
        g gVar = f;
        if (!zA) {
            gVar.l(str);
            gVar.c();
        }
        Uri uri = Uri.parse(str);
        final String queryParameter2 = uri.getQueryParameter("country");
        String queryParameter3 = uri.getQueryParameter("language");
        String queryParameter4 = uri.getQueryParameter("previewTime");
        String queryParameter5 = uri.getQueryParameter("pageId");
        String queryParameter6 = uri.getQueryParameter("env");
        String queryParameter7 = uri.getQueryParameter("beta");
        gVar.e(queryParameter2);
        gVar.k(queryParameter3);
        gVar.m(queryParameter4);
        ib0.a.c().A("gop_cur_env", queryParameter6 == null ? InitSecurityBridge.BLANK_STRING : queryParameter6);
        if ("online".equals(queryParameter6)) {
            EventCenter eventCenterB = EventCenter.b();
            EventType eventTypeBuild = EventType.build("SystemEvent", 101);
            EnvConfig envConfig = EnvConfig.ONLINE;
            eventCenterB.d(EventBean.build(eventTypeBuild, new bj0.a()));
            c2 = 0;
        } else if ("USEAST".equals(queryParameter6)) {
            EventCenter eventCenterB2 = EventCenter.b();
            EventType eventTypeBuild2 = EventType.build("SystemEvent", 101);
            c2 = 0;
            EnvConfig envConfig2 = EnvConfig.ONLINE;
            eventCenterB2.d(EventBean.build(eventTypeBuild2, new bj0.a()));
            HashMap map2 = new HashMap();
            map2.put("envConfig", new bj0.a());
            map2.put("host", "use-pre-acs.aliexpress.com");
            map2.put("Env", 1);
            EventCenter.b().d(EventBean.build(EventType.build("SystemEvent", 101), map2));
        } else {
            c2 = 0;
            if ("PREPARE_HZ".equals(queryParameter6)) {
                EventCenter eventCenterB3 = EventCenter.b();
                EventType eventTypeBuild3 = EventType.build("SystemEvent", 101);
                EnvConfig envConfig3 = EnvConfig.ONLINE;
                eventCenterB3.d(EventBean.build(eventTypeBuild3, new bj0.a()));
            } else if ("PREPARE_RU".equals(queryParameter6)) {
                EventCenter eventCenterB4 = EventCenter.b();
                EventType eventTypeBuild4 = EventType.build("SystemEvent", 101);
                EnvConfig envConfig4 = EnvConfig.ONLINE;
                eventCenterB4.d(EventBean.build(eventTypeBuild4, new bj0.a()));
            } else if ("PREPARE_EU".equals(queryParameter6)) {
                EventCenter eventCenterB5 = EventCenter.b();
                EventType eventTypeBuild5 = EventType.build("SystemEvent", 101);
                EnvConfig envConfig5 = EnvConfig.ONLINE;
                eventCenterB5.d(EventBean.build(eventTypeBuild5, new bj0.a()));
            } else if ("PREPARE_US".equals(queryParameter6)) {
                EventCenter eventCenterB6 = EventCenter.b();
                EventType eventTypeBuild6 = EventType.build("SystemEvent", 101);
                EnvConfig envConfig6 = EnvConfig.ONLINE;
                eventCenterB6.d(EventBean.build(eventTypeBuild6, new bj0.a()));
            }
        }
        if (!TextUtils.isEmpty(queryParameter2)) {
            tg0.e.q().H(queryParameter2);
        }
        if (!TextUtils.isEmpty(queryParameter3)) {
            tg0.i.e().p(com.aidc.immortal.a.a.getResources(), queryParameter3);
            b.b.b("APP_SETTING_CHANGE", SecExceptionCode.SEC_ERROR_DYN_ENC, EventCenter.b());
        }
        if (queryParameter7 == null || queryParameter7.length() == 0) {
            ib0.a.c().A("gop_beta_env", InitSecurityBridge.BLANK_STRING);
        } else {
            ib0.a.c().A("gop_beta_env", queryParameter7);
        }
        if (!TextUtils.isEmpty(queryParameter4)) {
            ib0.a.c().A("Floor_Mock_Time", queryParameter4);
        }
        if (!TextUtils.isEmpty(queryParameter5)) {
            ib0.a.c().A("gop_page_id", queryParameter5);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "872183660")) {
            Object[] objArr = new Object[3];
            objArr[c2] = this;
            objArr[1] = aVar;
            objArr[2] = queryParameter2;
            iSurgeon3.surgeon$dispatch("872183660", objArr);
            return;
        }
        if (!h || !i.a(i, queryParameter2)) {
            AEGlobalExperimentSDK.a.l("gopAutoTest", queryParameter2, new l<Boolean, kotlin.l>() { // from class: com.aliexpress.android.home.base.debug.GopDebugUtils$prepareMockEnv$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Boolean) obj).booleanValue());
                    return kotlin.l.a;
                }

                public final void invoke(boolean z) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1033305370")) {
                        iSurgeon4.surgeon$dispatch("-1033305370", new Object[]{this, Boolean.valueOf(z)});
                        return;
                    }
                    if (!z) {
                        AEGlobalExperimentSDK aEGlobalExperimentSDK = AEGlobalExperimentSDK.a;
                        final String str2 = queryParameter2;
                        final f.a aVar2 = aVar;
                        aEGlobalExperimentSDK.l("gopAutoTest", str2, new l<Boolean, kotlin.l>() { // from class: com.aliexpress.android.home.base.debug.GopDebugUtils$prepareMockEnv$1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke(((Boolean) obj).booleanValue());
                                return kotlin.l.a;
                            }

                            public final void invoke(boolean z2) {
                                ISurgeon iSurgeon5 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon5, "81237107")) {
                                    iSurgeon5.surgeon$dispatch("81237107", new Object[]{this, Boolean.valueOf(z2)});
                                    return;
                                }
                                if (z2) {
                                    f fVar = f.a;
                                    f.i = str2;
                                    f.a.j().f(true);
                                    f.h = true;
                                } else {
                                    f.a.j().f(false);
                                    o40.h hVar = o40.h.a;
                                    String strC0 = j.a.c0();
                                    if (hVar.c()) {
                                        System.out.println((Object) androidx.room.j.e(v.b(strC0, ": "), f.i, " load gab success fail !"));
                                        if (hVar.d()) {
                                            hVar.a().add(i.l(" load gab success fail !", f.i));
                                        }
                                    }
                                }
                                f.a.s(aVar2);
                            }
                        });
                        return;
                    }
                    f fVar = f.a;
                    f.i = queryParameter2;
                    f.h = true;
                    f fVar2 = f.a;
                    fVar2.j().f(true);
                    fVar2.s(aVar);
                }
            });
        } else {
            gVar.f(true);
            s(aVar);
        }
    }

    public final void s(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1092179251")) {
            iSurgeon.surgeon$dispatch("-1092179251", new Object[]{this, aVar});
            return;
        }
        d = 0;
        e = 0;
        d(aVar);
    }
}
