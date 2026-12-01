package com.aliexpress.sky.user.manager;

import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.credentials.e1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.onboard.service.IOnboardService;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.analysis.v3.FalcoSpanStatus;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static b b;
    public static int c;

    @Nullable
    public static c d;
    public static final long g;
    public static volatile boolean h;

    @NotNull
    public static final z a = new z();

    @NotNull
    public static final Handler e = new Handler(Looper.getMainLooper());
    public static final boolean f = com.alibaba.aliexpresshd.push.o.b("ae_android_member_force_login_config", "enable", "true");

    public static final class a implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onConfigUpdate(@Nullable String str, @Nullable Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1720174428")) {
                iSurgeon.surgeon$dispatch("-1720174428", new Object[]{this, str, map});
                return;
            }
            if ("ae_android_member_force_login_config".equals(str)) {
                boolean zB = com.alibaba.aliexpresshd.push.o.b("ae_android_member_force_login_config", "enable_cancel_force_login_first_launch", "true");
                com.aliexpress.service.utils.l.a("SkyForceLoginManager", "enable_cancel_force_login_first_launch changed: " + z.h + " -> " + zB, new Object[0]);
                z zVar = z.a;
                z.h = zB;
            }
        }
    }

    public static final class b implements com.aliexpress.service.eventcenter.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public void onEventHandler(@Nullable EventBean eventBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-509572245")) {
                iSurgeon.surgeon$dispatch("-509572245", new Object[]{this, eventBean});
            } else {
                com.aliexpress.service.utils.l.a("SkyForceLoginManager", "OnBoardingReceiver onEventHandler, On boarding Finished, do forceLogin", new Object[0]);
                z.i();
            }
        }
    }

    public static final class c implements com.aliexpress.service.eventcenter.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public void onEventHandler(@Nullable EventBean eventBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1561863615")) {
                iSurgeon.surgeon$dispatch("1561863615", new Object[]{this, eventBean});
            } else {
                com.aliexpress.service.utils.l.a("SkyForceLoginManager", "SplashReceiver onEventHandler, Splash Finished, do forceLogin", new Object[0]);
                z.i();
            }
        }
    }

    public static final class d implements Application.ActivityLifecycleCallbacks {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Application a;

        public d(Application application) {
            this.a = application;
        }

        public static void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2007242831")) {
                iSurgeon.surgeon$dispatch("-2007242831", new Object[0]);
            } else {
                z.a.j();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-730254656")) {
                iSurgeon.surgeon$dispatch("-730254656", new Object[]{this, activity, bundle});
                return;
            }
            kotlin.jvm.internal.i.f(activity, "activity");
            this.a.unregisterActivityLifecycleCallbacks(this);
            z.e.postDelayed(new a0(), 500L);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(@NotNull Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-234198461")) {
                iSurgeon.surgeon$dispatch("-234198461", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(@NotNull Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-236838268")) {
                iSurgeon.surgeon$dispatch("-236838268", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(@NotNull Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "859446661")) {
                iSurgeon.surgeon$dispatch("859446661", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "37370391")) {
                iSurgeon.surgeon$dispatch("37370391", new Object[]{this, activity, bundle});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
                kotlin.jvm.internal.i.f(bundle, "outState");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(@NotNull Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "45190683")) {
                iSurgeon.surgeon$dispatch("45190683", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(@NotNull Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-163640753")) {
                iSurgeon.surgeon$dispatch("-163640753", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }
    }

    static {
        String config = OrangeConfig.getInstance().getConfig("ae_android_member_force_login_config", "delay", ConnectionServiceManager.TYPE_NONE);
        kotlin.jvm.internal.i.e(config, "getInstance().getConfig(…in_config\", \"delay\", \"0\")");
        g = Long.parseLong(config);
        h = com.alibaba.aliexpresshd.push.o.b("ae_android_member_force_login_config", "enable_cancel_force_login_first_launch", "true");
        OrangeConfig.getInstance().registerListener(new String[]{"ae_android_member_force_login_config"}, new a(), true);
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1290711747")) {
            iSurgeon.surgeon$dispatch("1290711747", new Object[0]);
            return;
        }
        Activity topActivity = BaseApplication.getTopActivity();
        if (topActivity == null) {
            com.aliexpress.sky.user.util.c0.e("AEMember", "ForceLoginCheck", i0.k(new Pair[]{new Pair("result", "4"), new Pair("errorMsg", "top activity is null")}));
            return;
        }
        String str = ke.i.c;
        String name = topActivity.getClass().getName();
        String strConcat = (str == null || kotlin.text.w.E(str)) ? "aecmd://webapp/system/login?forceLoginNormal=true&isNeedLanding=true&bizCode=register&result=4&source=forceLogin&forceLoginPrePageName=unKnown" : "aecmd://webapp/system/login?forceLoginNormal=true&isNeedLanding=true&bizCode=register&result=4&source=forceLogin&forceLoginPrePageName=".concat(str);
        Nav.d(topActivity).z(kotlin.text.w.E(name) ? android.taobao.windvane.jsbridge.api.d.b(strConcat, "&forceLoginPrePageUri=unKnown") : com.aliexpress.framework.base.a.a(strConcat, "&forceLoginPrePageUri=", name));
        com.aliexpress.sky.user.util.c0.e("AEMember", "ForceLoginCheck", i0.k(new Pair[]{new Pair("result", "3")}));
    }

    public static kotlin.l b(d61.f.e eVar) {
        Object obj;
        String str;
        Object obj2;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "647335675")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("647335675", new Object[]{eVar});
        }
        com.aliexpress.sky.user.manager.a aVar = new com.aliexpress.sky.user.manager.a();
        String str3 = "AEMember";
        com.aliexpress.sky.user.util.c0.e("AEMember", "ForceLoginCheckRequest", null);
        try {
            JSONObject jSONObject = (JSONObject) aVar.request();
            StringBuilder sb = new StringBuilder("checkForceLogin result isNull=");
            sb.append(jSONObject == null);
            try {
                com.aliexpress.service.utils.l.a("SkyForceLoginManager", sb.toString(), new Object[0]);
                try {
                    if (jSONObject != null) {
                        try {
                            String strB = PopLayer.m().b(PopLayer.m().r());
                            JSONObject jSONObject2 = jSONObject.getJSONObject("returnObject");
                            String string = jSONObject2 != null ? jSONObject2.getString("skipPage") : null;
                            str2 = "ForceLoginCheck";
                            try {
                                com.aliexpress.service.utils.l.a("SkyForceLoginManager", "checkForceLogin activityInfo=" + strB + ", skipPage=" + string, new Object[0]);
                                z zVar = a;
                                if (zVar.n(strB, string)) {
                                    com.aliexpress.service.utils.l.a("SkyForceLoginManager", "checkForceLogin isAlreadyInTargetPageOrLoginPage=true, skipping. activityInfo=" + strB + ", skipPage=" + string, new Object[0]);
                                    if (string == null) {
                                        string = "";
                                    }
                                    Pair pair = new Pair("skipPage", string);
                                    if (strB == null) {
                                        strB = "";
                                    }
                                    com.aliexpress.sky.user.util.c0.f("skipNewComerPage", i0.k(new Pair[]{pair, new Pair("activityInfo", strB)}));
                                    return kotlin.l.a;
                                }
                                Integer numValueOf = jSONObject2 != null ? Integer.valueOf(jSONObject2.getIntValue("forceLoginType")) : null;
                                int intValue = jSONObject2.getIntValue("newPasskeyDevice");
                                zVar.r(Integer.valueOf(intValue));
                                com.aliexpress.service.utils.l.a("SkyForceLoginManager", "checkForceLogin mLoginType=" + numValueOf + ", newPasskeyDevice=" + intValue, new Object[0]);
                                String strS = PopLayer.m().s();
                                boolean z = "com.aliexpress.app.FirstActivity".equals(strS) || "com.aliexpress.component.countrypicker.SelectCountryActivity".equals(strS);
                                boolean z2 = com.alibaba.aliexpresshd.home.splash.a0.O.c().get();
                                com.aliexpress.service.utils.l.a("SkyForceLoginManager", "checkForceLogin curActivityName=" + strS + ", isOnboarding=" + z + ", isSplashShowing=" + z2, new Object[0]);
                                if (z || z2) {
                                    AEApp aEApp = com.aidc.immortal.a.a;
                                    if (z) {
                                        zVar.p();
                                    } else {
                                        zVar.q();
                                    }
                                    SharedPreferences sharedPreferences = aEApp.getSharedPreferences(aEApp.getPackageName(), 0);
                                    kotlin.jvm.internal.i.e(sharedPreferences, "context.getSharedPrefere…s(context.packageName, 0)");
                                    if (numValueOf != null) {
                                        com.aliexpress.service.utils.l.a("SkyForceLoginManager", "checkForceLogin saving FORCE_LOGIN_TYPE=" + numValueOf + " to sharedPreferences", new Object[0]);
                                        sharedPreferences.edit().putInt("ForceLoginType", numValueOf.intValue()).commit();
                                    }
                                } else {
                                    com.aliexpress.service.utils.l.a("SkyForceLoginManager", "checkForceLogin not onboarding/splash, calling forceLoginAction(" + numValueOf + ')', new Object[0]);
                                    if (zVar.k(numValueOf)) {
                                        com.aliexpress.service.utils.l.a("SkyForceLoginManager", "checkForceLogin forceLoginAction returned true, return@submit", new Object[0]);
                                        return kotlin.l.a;
                                    }
                                }
                                str3 = "AEMember";
                                str = str2;
                                obj = "errorMsg";
                            } catch (Throwable th) {
                                th = th;
                                str3 = "AEMember";
                                str = str2;
                                obj = "errorMsg";
                                obj2 = Result.constructor-impl(kotlin.g.a(th));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            str2 = "ForceLoginCheck";
                        }
                    } else {
                        com.aliexpress.service.utils.l.a("SkyForceLoginManager", "checkForceLogin result is null", new Object[0]);
                        obj = "errorMsg";
                        try {
                            str3 = "AEMember";
                            str = "ForceLoginCheck";
                            try {
                                com.aliexpress.sky.user.util.c0.e(str3, str, i0.k(new Pair[]{new Pair("result", FalcoSpanStatus.FAILED), new Pair(obj, "result is null")}));
                            } catch (Throwable th3) {
                                th = th3;
                                obj2 = Result.constructor-impl(kotlin.g.a(th));
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            str3 = "AEMember";
                            str = "ForceLoginCheck";
                            obj2 = Result.constructor-impl(kotlin.g.a(th));
                        }
                    }
                    obj2 = Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                obj = "errorMsg";
                str = "ForceLoginCheck";
                str3 = "AEMember";
            }
        } catch (Throwable th7) {
            th = th7;
            obj = "errorMsg";
            str = "ForceLoginCheck";
        }
        Throwable th8 = Result.exceptionOrNull-impl(obj2);
        if (th8 != null) {
            com.aliexpress.service.utils.l.a("SkyForceLoginManager", i.a.a(th8, new StringBuilder("checkForceLogin onFailure: ")), new Object[0]);
            com.aliexpress.sky.user.util.c0.e(str3, str, i0.k(new Pair[]{new Pair("result", FalcoSpanStatus.FAILED), new Pair(obj, th8.getMessage())}));
        }
        return kotlin.l.a;
    }

    public static void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "476873011")) {
            iSurgeon.surgeon$dispatch("476873011", new Object[0]);
        } else {
            com.aliexpress.sky.user.util.c0.e("AEMember", "ForceLoginCheck", i0.k(new Pair[]{new Pair("result", ConnectionServiceManager.TYPE_NONE)}));
        }
    }

    public static void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-497582749")) {
            iSurgeon.surgeon$dispatch("-497582749", new Object[0]);
            return;
        }
        Activity topActivity = BaseApplication.getTopActivity();
        if (topActivity == null) {
            com.aliexpress.sky.user.util.c0.e("AEMember", "ForceLoginCheck", i0.k(new Pair[]{new Pair("result", "3"), new Pair("errorMsg", "top activity is null")}));
            return;
        }
        String str = ke.i.c;
        String name = topActivity.getClass().getName();
        String strConcat = (str == null || kotlin.text.w.E(str)) ? "aecmd://webapp/system/login?forceLoginTransparent=true&isNeedLanding=true&bizCode=register&result=3&source=forceLogin&forceLoginPrePageName=unKnown" : "aecmd://webapp/system/login?forceLoginTransparent=true&isNeedLanding=true&bizCode=register&result=3&source=forceLogin&forceLoginPrePageName=".concat(str);
        Nav.d(topActivity).z(kotlin.text.w.E(name) ? android.taobao.windvane.jsbridge.api.d.b(strConcat, "&forceLoginPrePageUri=unKnown") : com.aliexpress.framework.base.a.a(strConcat, "&forceLoginPrePageUri=", name));
        com.aliexpress.sky.user.util.c0.e("AEMember", "ForceLoginCheck", i0.k(new Pair[]{new Pair("result", "4")}));
    }

    public static void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "321932763")) {
            iSurgeon.surgeon$dispatch("321932763", new Object[0]);
            return;
        }
        Activity topActivity = BaseApplication.getTopActivity();
        if (topActivity == null) {
            com.aliexpress.sky.user.util.c0.e("AEMember", "ForceLoginCheck", i0.k(new Pair[]{new Pair("result", "1"), new Pair("errorMsg", "top activity is null")}));
            return;
        }
        String str = ke.i.c;
        String simpleName = topActivity.getClass().getSimpleName();
        String strConcat = (str == null || kotlin.text.w.E(str)) ? "aecmd://webapp/system/login?forceLogin=true&isNeedLanding=true&bizCode=register&result=1&source=forceLogin&forceLoginPrePageName=unKnown" : "aecmd://webapp/system/login?forceLogin=true&isNeedLanding=true&bizCode=register&result=1&source=forceLogin&forceLoginPrePageName=".concat(str);
        Nav.d(topActivity).z(kotlin.text.w.E(simpleName) ? android.taobao.windvane.jsbridge.api.d.b(strConcat, "&forceLoginPrePageUri=unKnown") : com.aliexpress.framework.base.a.a(strConcat, "&forceLoginPrePageUri=", simpleName));
        com.aliexpress.sky.user.util.c0.e("AEMember", "ForceLoginCheck", i0.k(new Pair[]{new Pair("result", "1")}));
    }

    public static void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1899209044")) {
            iSurgeon.surgeon$dispatch("-1899209044", new Object[0]);
        } else {
            a.j();
        }
    }

    public static void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2016042598")) {
            iSurgeon.surgeon$dispatch("-2016042598", new Object[0]);
            return;
        }
        Activity topActivity = BaseApplication.getTopActivity();
        if (topActivity == null) {
            com.aliexpress.sky.user.util.c0.e("AEMember", "ForceLoginCheck", i0.k(new Pair[]{new Pair("result", "2"), new Pair("errorMsg", "top activity is null")}));
            return;
        }
        String str = ke.i.c;
        String simpleName = topActivity.getClass().getSimpleName();
        String strConcat = (str == null || kotlin.text.w.E(str)) ? "aecmd://webapp/system/login?forceLoginCanExit=true&isNeedLanding=true&bizCode=register&result=2&source=forceLogin&forceLoginPrePageName=unKnown" : "aecmd://webapp/system/login?forceLoginCanExit=true&isNeedLanding=true&bizCode=register&result=2&source=forceLogin&forceLoginPrePageName=".concat(str);
        Nav.d(topActivity).z(kotlin.text.w.E(simpleName) ? android.taobao.windvane.jsbridge.api.d.b(strConcat, "&forceLoginPrePageUri=unKnown") : com.aliexpress.framework.base.a.a(strConcat, "&forceLoginPrePageUri=", simpleName));
        com.aliexpress.sky.user.util.c0.e("AEMember", "ForceLoginCheck", i0.k(new Pair[]{new Pair("result", "2")}));
    }

    public static void h(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1092041270")) {
            iSurgeon.surgeon$dispatch("-1092041270", new Object[]{application});
            return;
        }
        try {
            boolean zK = j61.a.b().k();
            if (f && !zK && com.aliexpress.service.utils.u.a(application)) {
                a.o(application);
            }
        } catch (Exception e2) {
            dm.j.a("SkyInitialize", e2);
        }
    }

    public static final void i() {
        z zVar = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1288082461")) {
            iSurgeon.surgeon$dispatch("-1288082461", new Object[]{zVar});
            return;
        }
        AEApp aEApp = com.aidc.immortal.a.a;
        int i = aEApp.getSharedPreferences(aEApp.getPackageName(), 0).getInt("ForceLoginType", 0);
        com.aliexpress.service.utils.l.a("SkyForceLoginManager", androidx.appcompat.view.menu.c.a(i, "resumeForceLogin, forceLoginType="), new Object[0]);
        zVar.k(Integer.valueOf(i));
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "857015446")) {
            iSurgeon.surgeon$dispatch("857015446", new Object[]{this});
        } else {
            d61.e.b().b(new e1(1));
        }
    }

    public final boolean k(Integer num) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1885138113")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1885138113", new Object[]{this, num})).booleanValue();
        }
        boolean zA = ib0.a.c().a("onboarding_shipto_register_exp", false);
        com.aliexpress.service.utils.l.a("SkyForceLoginManager", "forceLoginAction mLoginType=" + num + ", isNeedSkipForceLogin=" + zA, new Object[0]);
        if (zA) {
            com.aliexpress.service.utils.l.a("SkyForceLoginManager", "forceLoginAction return true: isNeedSkipForceLogin", new Object[0]);
            ib0.a.c().u("onboarding_shipto_register_exp", false);
            return true;
        }
        if (h) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1357159594")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1357159594", new Object[]{this})).booleanValue();
            } else {
                try {
                    IOnboardService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IOnboardService.class);
                    if (serviceInstance == null) {
                        com.aliexpress.service.utils.l.a("SkyForceLoginManager", "shouldNotShowForceLoginFirstLaunch: IOnboardService is null", new Object[0]);
                        zBooleanValue = false;
                    } else {
                        boolean zShouldNotShowForceLoginFirstLaunch = serviceInstance.shouldNotShowForceLoginFirstLaunch();
                        com.aliexpress.service.utils.l.a("SkyForceLoginManager", "shouldNotShowForceLoginFirstLaunch: " + zShouldNotShowForceLoginFirstLaunch, new Object[0]);
                        zBooleanValue = zShouldNotShowForceLoginFirstLaunch;
                    }
                } catch (Throwable th) {
                    dm.j.a("shouldNotShowForceLoginFirstLaunch", th);
                }
            }
            if (zBooleanValue) {
                com.aliexpress.service.utils.l.a("SkyForceLoginManager", "forceLoginAction return true: hit cancelForceLogin experiment on first install, skip force login, mLoginType=" + num, new Object[0]);
                return true;
            }
        }
        if (num != null && num.intValue() == 0) {
            com.aliexpress.service.utils.l.a("SkyForceLoginManager", "forceLoginAction return true: mLoginType=0, no force login", new Object[0]);
            e.post(new v());
            return true;
        }
        if (num != null && num.intValue() == 1) {
            com.aliexpress.service.utils.l.a("SkyForceLoginManager", "forceLoginAction return true: mLoginType=1, forceLoginCanNotCancel", new Object[0]);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1913493203")) {
                iSurgeon3.surgeon$dispatch("1913493203", new Object[]{this});
            } else {
                e.post(new y());
            }
            return true;
        }
        if (num != null && num.intValue() == 2) {
            com.aliexpress.service.utils.l.a("SkyForceLoginManager", "forceLoginAction return true: mLoginType=2, forceLoginCanCancel", new Object[0]);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-2135361296")) {
                iSurgeon4.surgeon$dispatch("-2135361296", new Object[]{this});
            } else {
                e.post(new x());
            }
            return true;
        }
        if (num != null && num.intValue() == 3) {
            com.aliexpress.service.utils.l.a("SkyForceLoginManager", "forceLoginAction return true: mLoginType=3, forceLoginTransparent", new Object[0]);
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-656647224")) {
                iSurgeon5.surgeon$dispatch("-656647224", new Object[]{this});
            } else {
                e.post(new com.aliexpress.android.home.base.debug.e(1));
            }
            return true;
        }
        if (num == null || num.intValue() != 4) {
            com.aliexpress.service.utils.l.a("SkyForceLoginManager", "forceLoginAction return false: mLoginType=" + num + " did not match any case", new Object[0]);
            return false;
        }
        com.aliexpress.service.utils.l.a("SkyForceLoginManager", "forceLoginAction return true: mLoginType=4, forceLoginNormal", new Object[0]);
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1965944617")) {
            iSurgeon6.surgeon$dispatch("1965944617", new Object[]{this});
        } else {
            e.post(new w());
        }
        return true;
    }

    public final int l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "907452390") ? ((Integer) iSurgeon.surgeon$dispatch("907452390", new Object[]{this})).intValue() : c;
    }

    public final void m(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1474311265")) {
            iSurgeon.surgeon$dispatch("1474311265", new Object[]{this, application});
        } else {
            e.postDelayed(new com.aliexpress.android.abtest.v2.d(application, 5), g);
        }
    }

    public final boolean n(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "722536868")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("722536868", new Object[]{this, str, str2})).booleanValue();
        }
        try {
            if (k61.o.c().j()) {
                return true;
            }
            if (str != null && !kotlin.text.w.E(str) && str2 != null && !kotlin.text.w.E(str2)) {
                Pattern patternCompile = Pattern.compile(str2);
                kotlin.jvm.internal.i.e(patternCompile, "compile(regex)");
                Matcher matcher = patternCompile.matcher(str);
                kotlin.jvm.internal.i.e(matcher, "pattern.matcher(input)");
                matcher.matches();
                return matcher.matches();
            }
            return false;
        } catch (Exception e2) {
            HashMap map = new HashMap();
            androidx.core.app.q.d(e2, new StringBuilder(), "", map, "errorMsg");
            aj1.j.g("SkyForceLoginManager_IsAlreadyInTargetPageOrLoginPage_Error", map);
            return false;
        }
    }

    public final void o(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1983932423")) {
            iSurgeon.surgeon$dispatch("-1983932423", new Object[]{this, application});
            return;
        }
        if (BaseApplication.hasOpenActivity()) {
            e.postDelayed(new u(), 500L);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1667640167")) {
            ((Integer) iSurgeon2.surgeon$dispatch("-1667640167", new Object[]{this})).getClass();
        } else {
            AEApp aEApp = com.aidc.immortal.a.a;
            SharedPreferences sharedPreferences = aEApp.getSharedPreferences(aEApp.getPackageName(), 0);
            kotlin.jvm.internal.i.e(sharedPreferences, "getContext().getSharedPr…s(context.packageName, 0)");
            c = sharedPreferences.getInt("newPasskeyDevice", 0);
        }
        application.registerActivityLifecycleCallbacks(new d(application));
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "704846880")) {
            iSurgeon.surgeon$dispatch("704846880", new Object[]{this});
            return;
        }
        com.aliexpress.service.utils.l.a("SkyForceLoginManager", "registerOnboardingEvent, is Onboarding, register broadcast", new Object[0]);
        b = new b();
        EventCenter.b().e(b, new EventType[]{EventType.build("ONBOARD_POPUP_ALL_FINISHED", 1000)});
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-947340948")) {
            iSurgeon.surgeon$dispatch("-947340948", new Object[]{this});
            return;
        }
        com.aliexpress.service.utils.l.a("SkyForceLoginManager", "registerSplashEvent, is Splash showing, register broadcast", new Object[0]);
        d = new c();
        EventCenter.b().e(d, new EventType[]{EventType.build("global_splash_animation_end_event", 1000)});
    }

    public final void r(Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "779411256")) {
            iSurgeon.surgeon$dispatch("779411256", new Object[]{this, num});
            return;
        }
        c = num.intValue();
        AEApp aEApp = com.aidc.immortal.a.a;
        SharedPreferences sharedPreferences = aEApp.getSharedPreferences(aEApp.getPackageName(), 0);
        kotlin.jvm.internal.i.e(sharedPreferences, "getContext().getSharedPr…s(context.packageName, 0)");
        sharedPreferences.edit().putInt("newPasskeyDevice", num.intValue()).commit();
    }
}
