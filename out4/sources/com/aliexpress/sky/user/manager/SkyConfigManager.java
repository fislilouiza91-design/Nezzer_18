package com.aliexpress.sky.user.manager;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.framework.inject.traffic.ITrafficDIService;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.sky.user.pojo.CountryItem;
import com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment;
import com.aliexpress.sky.user.ui.fragments.base.SkySnsFragment;
import com.facebook.AccessToken;
import com.iap.ac.android.common.log.ACMonitor;
import com.taobao.agoo.control.data.RegisterDO;
import com.taobao.orange.OrangeConfig;
import com.taobao.statistic.TBS;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class SkyConfigManager implements em.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static SkyConfigManager c;
    public static final Handler d = new Handler(Looper.getMainLooper());
    public LoginConfigs a;
    public final ArrayList b = new ArrayList();

    public class CountryChangeReceiver extends BroadcastReceiver {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public CountryChangeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-170142016")) {
                iSurgeon.surgeon$dispatch("-170142016", new Object[]{this, context, intent});
            } else {
                aj1.j.d("UselessCodeDelete", "CountryChangeReceiver", null);
                SkyConfigManager.c(SkyConfigManager.this);
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface LoginType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RegisterType {
    }

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ zl.a a;
        public final /* synthetic */ LoginConfigs b;

        public a(zl.a aVar, LoginConfigs loginConfigs) {
            this.a = aVar;
            this.b = loginConfigs;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1926915796")) {
                iSurgeon.surgeon$dispatch("-1926915796", new Object[]{this});
                return;
            }
            zl.a aVar = this.a;
            if (aVar != null) {
                aVar.a(this.b);
            }
        }
    }

    public class b implements d61.f.a<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final Object run(d61.f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1346568972")) {
                return iSurgeon.surgeon$dispatch("-1346568972", new Object[]{this, bVar});
            }
            try {
                AEApp aEApp = com.aidc.immortal.a.a;
                aEApp.getSharedPreferences(aEApp.getPackageName(), 0).edit().putInt("SKY_PASSWORD_MOVE_TO_END", "true".equals(OrangeConfig.getInstance().getConfig("ae_sky_business", "enableNoPwdRegister", "true")) ? 1 : 0).apply();
                return null;
            } catch (Exception e) {
                dm.j.a("SkyConfigManager_requestABConfig", e);
                return null;
            }
        }
    }

    public class c implements com.aliexpress.service.eventcenter.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public class a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "176681706")) {
                    iSurgeon.surgeon$dispatch("176681706", new Object[]{this});
                } else {
                    SkyConfigManager.this.r(false, null);
                }
            }
        }

        public c() {
        }

        public void onEventHandler(EventBean eventBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-338429759")) {
                iSurgeon.surgeon$dispatch("-338429759", new Object[]{this, eventBean});
            } else {
                SkyConfigManager.d.postDelayed(new a(), 1000L);
            }
        }
    }

    public class d implements zl.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ zl.a a;

        public d(zl.a aVar) {
            this.a = aVar;
        }

        public final void a(LoginConfigs loginConfigs) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1374469089")) {
                iSurgeon.surgeon$dispatch("-1374469089", new Object[]{this, loginConfigs});
                return;
            }
            SkyConfigManager skyConfigManager = SkyConfigManager.this;
            skyConfigManager.a = loginConfigs;
            SkyConfigManager.e(skyConfigManager);
            SkyConfigManager.f(skyConfigManager);
            SkyConfigManager.g(skyConfigManager);
            zl.a aVar = this.a;
            if (aVar != null) {
                aVar.a(loginConfigs);
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1006863218")) {
                iSurgeon.surgeon$dispatch("-1006863218", new Object[]{this});
                return;
            }
            zl.a aVar = this.a;
            if (aVar != null) {
                aVar.b();
            }
        }
    }

    public class e implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ zl.a a;
        public final /* synthetic */ LoginConfigs b;

        public e(zl.a aVar, LoginConfigs loginConfigs) {
            this.a = aVar;
            this.b = loginConfigs;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1684043745")) {
                iSurgeon.surgeon$dispatch("1684043745", new Object[]{this});
                return;
            }
            zl.a aVar = this.a;
            if (aVar != null) {
                aVar.a(this.b);
            }
        }
    }

    public class f implements zl.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ zl.a a;

        public f(zl.a aVar) {
            this.a = aVar;
        }

        public final void a(LoginConfigs loginConfigs) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "359635361")) {
                iSurgeon.surgeon$dispatch("359635361", new Object[]{this, loginConfigs});
                return;
            }
            SkyConfigManager skyConfigManager = SkyConfigManager.this;
            skyConfigManager.a = loginConfigs;
            SkyConfigManager.e(skyConfigManager);
            SkyConfigManager.f(skyConfigManager);
            SkyConfigManager.g(skyConfigManager);
            zl.a aVar = this.a;
            if (aVar != null) {
                aVar.a(loginConfigs);
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "916364816")) {
                iSurgeon.surgeon$dispatch("916364816", new Object[]{this});
                return;
            }
            zl.a aVar = this.a;
            if (aVar != null) {
                aVar.b();
            }
        }
    }

    public SkyConfigManager() {
        c cVar = new c();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1086410302")) {
            iSurgeon.surgeon$dispatch("-1086410302", new Object[]{this});
            return;
        }
        if (com.aliexpress.service.utils.u.a(com.aidc.immortal.a.a)) {
            d.postDelayed(new s(this), 2500L);
        }
        EventCenter.b().e(cVar, new EventType[]{EventType.build("AccountEvent", 102)});
        EventCenter.b().e(cVar, new EventType[]{EventType.build("AccountEvent", 103)});
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1874493083")) {
            iSurgeon2.surgeon$dispatch("1874493083", new Object[]{this});
            return;
        }
        IntentFilter intentFilterA = androidx.appcompat.app.p.a("country_changed_broadcast_event");
        new CountryChangeReceiver();
        l2.a.b(k61.e.a()).c(new CountryChangeReceiver(), intentFilterA);
    }

    public static boolean b(SkyConfigManager skyConfigManager, AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "180256903")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("180256903", new Object[]{skyConfigManager, aEApp})).booleanValue();
        }
        try {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) aEApp.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.processName.equals(aEApp.getPackageName()) && runningAppProcessInfo.importance == 100) {
                    return true;
                }
            }
        } catch (Throwable th) {
            HashMap map = new HashMap();
            androidx.appcompat.view.menu.c.c(th, new StringBuilder(), "", map, "errorMsg");
            aj1.j.g("Sky_isForeground", map);
        }
        return false;
    }

    public static void c(SkyConfigManager skyConfigManager) {
        skyConfigManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1707997813")) {
            iSurgeon.surgeon$dispatch("1707997813", new Object[]{skyConfigManager});
        } else {
            skyConfigManager.r(true, new t(skyConfigManager));
        }
    }

    public static void d(SkyConfigManager skyConfigManager, LoginConfigs loginConfigs) {
        skyConfigManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-263077472")) {
            iSurgeon.surgeon$dispatch("-263077472", new Object[]{skyConfigManager, loginConfigs});
            return;
        }
        synchronized (skyConfigManager) {
            for (int i = 0; i < skyConfigManager.b.size(); i++) {
                try {
                    n61.d dVar = (n61.d) skyConfigManager.b.get(i);
                    if (dVar != null) {
                        dVar.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void e(SkyConfigManager skyConfigManager) {
        LoginConfigs.ExtendConfig extendConfig;
        q61.e eVarD;
        int identifier;
        skyConfigManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "821193702")) {
            iSurgeon.surgeon$dispatch("821193702", new Object[]{skyConfigManager});
            return;
        }
        LoginConfigs loginConfigs = skyConfigManager.a;
        if (loginConfigs == null || (extendConfig = loginConfigs.extendConfig) == null || extendConfig.supportPhoneCountries == null || (eVarD = c0.g().d()) == null || eVarD.a() == null) {
            return;
        }
        Map<String, String> mapA = eVarD.a();
        ArrayList arrayList = new ArrayList(4);
        for (String str : skyConfigManager.a.extendConfig.supportPhoneCountries) {
            String str2 = mapA.get(str);
            if (str2 != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1786772120")) {
                    identifier = ((Integer) iSurgeon2.surgeon$dispatch("1786772120", new Object[]{skyConfigManager, str})).intValue();
                } else {
                    try {
                        AEApp aEApp = com.aidc.immortal.a.a;
                        identifier = aEApp != null ? aEApp.getResources().getIdentifier("national_" + str.toLowerCase(Locale.ENGLISH), "drawable", aEApp.getPackageName()) : 2131233411;
                        if (identifier == 0) {
                            identifier = 2131233411;
                        }
                    } catch (Exception e2) {
                        com.aliexpress.service.utils.l.b("SkyConfigManager", "Get Nation Flag: ", e2, new Object[0]);
                        dm.j.a("SkyConfigManager_getNationFlagRes", e2);
                    }
                }
                arrayList.add(new CountryItem(str, str2, identifier));
            }
        }
        if (arrayList.size() > 0) {
            b0.e().f(arrayList);
        }
    }

    public static void f(SkyConfigManager skyConfigManager) {
        LoginConfigs.NewbieBenefits newbieBenefits;
        skyConfigManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "572684479")) {
            iSurgeon.surgeon$dispatch("572684479", new Object[]{skyConfigManager});
            return;
        }
        LoginConfigs loginConfigs = skyConfigManager.a;
        if (loginConfigs == null || (newbieBenefits = loginConfigs.newbieBenefits) == null || newbieBenefits.registerFinishBenefits == null) {
            return;
        }
        com.aliexpress.sky.user.manager.c.c().j(skyConfigManager.a.newbieBenefits.registerFinishBenefits);
    }

    public static void g(SkyConfigManager skyConfigManager) {
        LoginConfigs.NewbieBenefits newbieBenefits;
        skyConfigManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-536041956")) {
            iSurgeon.surgeon$dispatch("-536041956", new Object[]{skyConfigManager});
            return;
        }
        LoginConfigs loginConfigs = skyConfigManager.a;
        if (loginConfigs == null || (newbieBenefits = loginConfigs.newbieBenefits) == null || newbieBenefits.getCustomFields() == null) {
            return;
        }
        try {
            i.a.b(skyConfigManager.a.newbieBenefits.getCustomFields().getAheName(), Long.valueOf(Long.parseLong(skyConfigManager.a.newbieBenefits.getCustomFields().getAheVersion())), skyConfigManager.a.newbieBenefits.getCustomFields().getAheUrl());
        } catch (Exception e2) {
            dm.j.a("preloadAheConfigs", e2);
        }
    }

    public static SkyConfigManager l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1467403941")) {
            return (SkyConfigManager) iSurgeon.surgeon$dispatch("1467403941", new Object[0]);
        }
        if (c == null) {
            synchronized (SkyConfigManager.class) {
                try {
                    if (c == null) {
                        c = new SkyConfigManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1833481657")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1833481657", new Object[]{this})).booleanValue();
        }
        LoginConfigs loginConfigs = this.a;
        if (loginConfigs != null) {
            return loginConfigs.canOpenEuWallet;
        }
        return false;
    }

    public final boolean h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "502800928") ? ((Boolean) iSurgeon.surgeon$dispatch("502800928", new Object[]{this, str})).booleanValue() : "KR".equals(str);
    }

    public final void i(SkyBusinessFragment.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1276440231")) {
            iSurgeon.surgeon$dispatch("-1276440231", new Object[]{this, aVar});
        } else {
            synchronized (this) {
                this.b.add(aVar);
            }
        }
    }

    public final boolean j() {
        LoginConfigs.ExtendConfig extendConfig;
        List list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-736646452")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-736646452", new Object[]{this})).booleanValue();
        }
        LoginConfigs loginConfigs = this.a;
        return (loginConfigs == null || (extendConfig = loginConfigs.extendConfig) == null || (list = extendConfig.supportLoginType) == null || !list.contains("phonePasswordLogin")) ? false : true;
    }

    public final void k(LoginInfo loginInfo, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-562275756")) {
            iSurgeon.surgeon$dispatch("-562275756", new Object[]{this, loginInfo, bool});
            return;
        }
        ug0.a.a(com.aidc.immortal.a.a);
        if (com.aliexpress.service.utils.x.f(loginInfo.loginId)) {
            String str = loginInfo.loginId;
            HashMap map = ke.i.a;
            try {
                TBS.updateUserAccount(str);
            } catch (Exception e2) {
                com.aliexpress.service.utils.l.d("", e2, new Object[0]);
            }
        }
        ITrafficDIService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(ITrafficDIService.class);
        if (serviceInstance != null) {
            serviceInstance.trackEvent("login");
            HashMap map2 = new HashMap();
            map2.put(ACMonitor.EVENT_PARAM_KEY_BIZ_CODE, "AEMemberDeviceTrace");
            map2.put("sceneCode", "login");
            map2.put("subSceneCode", "onLoginSuccess");
            map2.put("mtopApi", "mtop.aliexpress.member.device.trace");
            map2.put("ug_trackChannel", "ae_user_growth");
            ke.i.t("Page_UserGrowth_Monitor", "AEUGBizTriggerEvent", map2);
        }
        if (bool.booleanValue() && com.aliexpress.service.utils.x.f(loginInfo.accessToken)) {
            ag0.h.n(loginInfo.accessToken, (bg0.a.b.a) null);
        }
        b.b.b("AccountEvent", 100, EventCenter.b());
    }

    public final List m(FragmentActivity fragmentActivity, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1304781232")) {
            return (List) iSurgeon.surgeon$dispatch("-1304781232", new Object[]{this, fragmentActivity, list});
        }
        if (fragmentActivity != null && com.aidc.immortal.a.a != null && list != null && list.size() > 0) {
            String string = com.aidc.immortal.a.a.getSharedPreferences("SnsTypeStorage", 0).getString("lastLoginSnsType", "");
            if (list.contains(string)) {
                list.remove(string);
                list.add(0, string);
            }
        }
        return list;
    }

    @NonNull
    public final String n(boolean z) {
        q61.b bVarA;
        LoginConfigs.ExtendConfig extendConfig;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1080220358")) {
            return (String) iSurgeon.surgeon$dispatch("1080220358", new Object[]{this, Boolean.valueOf(z)});
        }
        String countryCode = null;
        if (z) {
            LoginConfigs loginConfigs = this.a;
            String str = (loginConfigs == null || (extendConfig = loginConfigs.extendConfig) == null || TextUtils.isEmpty(extendConfig.ipCountryCode)) ? null : this.a.extendConfig.ipCountryCode;
            q61.f fVarE = c0.g().e();
            if (TextUtils.isEmpty(str) || fVarE == null || fVarE.e(str)) {
                countryCode = str;
            }
        }
        if (TextUtils.isEmpty(countryCode) && (bVarA = c0.g().a()) != null) {
            countryCode = bVarA.getCountryCode();
        }
        return TextUtils.isEmpty(countryCode) ? "US" : countryCode;
    }

    public final List<String> o() {
        LoginConfigs.SnsConfig snsConfig;
        List list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "709105630")) {
            return (List) iSurgeon.surgeon$dispatch("709105630", new Object[]{this});
        }
        LoginConfigs loginConfigs = this.a;
        if (loginConfigs != null && (snsConfig = loginConfigs.snsConfig) != null && (list = snsConfig.displayItems) != null && list.size() > 0) {
            return loginConfigs.snsConfig.displayItems;
        }
        q61.b bVarA = c0.g().a();
        if (bVarA != null) {
            bVarA.getCountryCode();
        }
        return Arrays.asList(AccessToken.DEFAULT_GRAPH_DOMAIN, "google", "twitter");
    }

    public final void p(SkySnsFragment.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1257323154")) {
            iSurgeon.surgeon$dispatch("1257323154", new Object[]{this, aVar});
        } else {
            r(false, aVar);
        }
    }

    public final void q(boolean z, String str, zl.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-677437856")) {
            iSurgeon.surgeon$dispatch("-677437856", new Object[]{this, Boolean.valueOf(z), str, aVar});
            return;
        }
        LoginConfigs loginConfigs = this.a;
        if (loginConfigs != null && !z) {
            d.post(new e(aVar, loginConfigs));
            return;
        }
        HashMap map = new HashMap(2);
        map.put("walletCountryCode", str);
        map.put("_lang", c0.g().a().m().getLanguage() + "_" + str);
        yl.d.c().d(new d(aVar), map);
    }

    public final void r(boolean z, zl.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "911782550")) {
            iSurgeon.surgeon$dispatch("911782550", new Object[]{this, Boolean.valueOf(z), aVar});
            return;
        }
        LoginConfigs loginConfigs = this.a;
        if (loginConfigs != null && !z) {
            d.post(new a(aVar, loginConfigs));
            return;
        }
        HashMap map = new HashMap(2);
        q61.b bVarA = c0.g().a();
        if (bVarA != null) {
            map.put("walletCountryCode", bVarA.getCountryCode());
        }
        yl.d.c().d(new f(aVar), map);
    }

    @NonNull
    public final List<String> s(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-864283690")) {
            return (List) iSurgeon.surgeon$dispatch("-864283690", new Object[]{this, list});
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                String str = list.get(i);
                if (fm.b.a().b(str)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public final List<String> t(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-528282461")) {
            return (List) iSurgeon.surgeon$dispatch("-528282461", new Object[]{this, list});
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                String str = list.get(i);
                if (fm.b.a().b(str)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public final boolean u() {
        LoginConfigs.ExtendConfig extendConfig;
        List list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-310754119")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-310754119", new Object[]{this})).booleanValue();
        }
        LoginConfigs loginConfigs = this.a;
        return (loginConfigs == null || (extendConfig = loginConfigs.extendConfig) == null || (list = extendConfig.supportLoginType) == null || !list.contains("phoneSmsLogin")) ? false : true;
    }

    public final boolean v(String str, String str2, String str3) {
        LoginConfigs loginConfigs;
        LoginConfigs.ExtendConfig extendConfig;
        List list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1341747716")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1341747716", new Object[]{this, Boolean.TRUE, str, str2, str3})).booleanValue();
        }
        return !"mobile".equals(str) && RegisterDO.JSON_CMD_REGISTER.equals(str2) && (h(str3) || !(!"sns".equals(str) || (loginConfigs = this.a) == null || (extendConfig = loginConfigs.extendConfig) == null || (list = extendConfig.bindPhoneGuideScene) == null || !list.contains("snsRegister")));
    }

    public final boolean w(String str) {
        LoginConfigs loginConfigs;
        LoginConfigs.ExtendConfig extendConfig;
        List list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1702700103")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1702700103", new Object[]{this, str})).booleanValue();
        }
        return RegisterDO.JSON_CMD_REGISTER.equals(str) && "true".equals(OrangeConfig.getInstance().getConfig("ae_sky_business", "isNeedUrgePushOpen", "true")) && (loginConfigs = this.a) != null && (extendConfig = loginConfigs.extendConfig) != null && (list = extendConfig.openPushGuideScene) != null && list.contains("snsLogin");
    }

    public final void x(Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2091019434")) {
            iSurgeon.surgeon$dispatch("-2091019434", new Object[]{this, activity, str, "login", Boolean.FALSE});
        } else {
            if (activity == null) {
                return;
            }
            b.b.b("AccountEventNew", 100, EventCenter.b());
        }
    }

    public final void y(SkyBusinessFragment.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1028292386")) {
            iSurgeon.surgeon$dispatch("1028292386", new Object[]{this, aVar});
        } else {
            synchronized (this) {
                this.b.remove(aVar);
            }
        }
    }

    public final void z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "789948966")) {
            iSurgeon.surgeon$dispatch("789948966", new Object[]{this});
        } else {
            d61.e.b().b(new b());
        }
    }
}
