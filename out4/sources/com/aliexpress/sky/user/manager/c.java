package com.aliexpress.sky.user.manager;

import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.module.onboard.service.IOnboardService;
import com.aliexpress.service.nav.Nav;
import com.iap.ac.android.common.log.ACMonitor;
import com.taobao.agoo.control.data.RegisterDO;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static c f;
    public LoginConfigs.RegisterFinishBenefits a;
    public String b = "false";
    public String c = "";
    public volatile boolean d;
    public volatile boolean e;

    public class a implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1040122476")) {
                iSurgeon.surgeon$dispatch("-1040122476", new Object[]{this, str, map});
                return;
            }
            if ("ae_sky_business".equals(str)) {
                boolean zEquals = "true".equals(OrangeConfig.getInstance().getConfig("ae_sky_business", "enable_houyi_after_register", "true"));
                com.aliexpress.service.utils.l.a("RegisterBenefitsManager", "enable_houyi_after_register changed: " + c.this.d + " -> " + zEquals, new Object[0]);
                c.this.d = zEquals;
                boolean zEquals2 = "true".equals(OrangeConfig.getInstance().getConfig("ae_sky_business", "enable_cancel_register_benefits_first_launch", "true"));
                com.aliexpress.service.utils.l.a("RegisterBenefitsManager", "enable_cancel_register_benefits_first_launch changed: " + c.this.e + " -> " + zEquals2, new Object[0]);
                c.this.e = zEquals2;
            }
        }
    }

    public c() {
        this.d = true;
        this.e = true;
        this.d = "true".equals(OrangeConfig.getInstance().getConfig("ae_sky_business", "enable_houyi_after_register", "true"));
        this.e = "true".equals(OrangeConfig.getInstance().getConfig("ae_sky_business", "enable_cancel_register_benefits_first_launch", "true"));
        OrangeConfig.getInstance().registerListener(new String[]{"ae_sky_business"}, new a(), true);
    }

    public static void a(c cVar, String str, String str2) {
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1387179536")) {
            iSurgeon.surgeon$dispatch("-1387179536", new Object[]{cVar, str, str2});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put(ACMonitor.EVENT_PARAM_KEY_BIZ_CODE, cVar.e(cVar.c));
            map.put("isNeedLanding", cVar.e(cVar.b));
            map.put("pageUrl", cVar.e(str));
            map.put("displayType", cVar.e(str2));
            com.aliexpress.sky.user.util.c0.o("RegisterBenefitsManager", "register_houyi_guide_true", map);
        } catch (Throwable th) {
            dm.j.a("trackHouYiSuccess", th);
        }
    }

    public static void b(c cVar, String str, String str2) {
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1190214828")) {
            iSurgeon.surgeon$dispatch("1190214828", new Object[]{cVar, str, str2});
            return;
        }
        com.aliexpress.service.utils.l.a("RegisterBenefitsManager", com.facebook.m.c("navigateByDisplayType, displayType=", str2, ", url=", str), new Object[0]);
        if ("h5".equals(str2)) {
            new Handler(Looper.getMainLooper()).postDelayed(new f(str), 100L);
        } else if ("native_adc".equals(str2)) {
            Nav.d(PopLayer.m().r()).z(android.taobao.windvane.jsbridge.api.d.b(str, "&adc_popup=true&adc_popup_ratio=0.9"));
        } else {
            Nav.d(PopLayer.m().r()).z(str);
        }
    }

    public static c c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1129239123")) {
            return (c) iSurgeon.surgeon$dispatch("-1129239123", new Object[0]);
        }
        if (f == null) {
            f = new c();
        }
        return f;
    }

    public final void d(ContextWrapper contextWrapper) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "848033473")) {
            iSurgeon.surgeon$dispatch("848033473", new Object[]{this, contextWrapper});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1405313060")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1405313060", new Object[]{this})).booleanValue();
        } else {
            com.aliexpress.service.utils.l.a("RegisterBenefitsManager", "useNewHouYiLaunchRule: " + this.d, new Object[0]);
            zBooleanValue = this.d;
        }
        if (!zBooleanValue) {
            if (!"true".equals(this.b) || !RegisterDO.JSON_CMD_REGISTER.equals(this.c)) {
                h();
                return;
            }
            LoginConfigs.RegisterFinishBenefits registerFinishBenefits = this.a;
            if (registerFinishBenefits == null) {
                h();
                return;
            }
            if (!registerFinishBenefits.isDisplay() || !com.aliexpress.service.utils.x.f(this.a.getBenefitsPageUrl())) {
                h();
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1173211802")) {
                iSurgeon3.surgeon$dispatch("-1173211802", new Object[]{this});
            } else {
                HashMap map = new HashMap();
                map.put(ACMonitor.EVENT_PARAM_KEY_BIZ_CODE, this.c);
                map.put("isNeedLanding", this.b);
                if (this.a != null) {
                    map.put("result", "true");
                    map.put("display", this.a.isDisplay() ? "true" : "false");
                    map.put("displayType", this.a.getDisplayType());
                    map.put("benefitsPageUrl", this.a.getBenefitsPageUrl());
                } else {
                    map.put("result", "false");
                }
                com.aliexpress.sky.user.util.c0.o("RegisterBenefitsManager", "register_benefit_guide_true", map);
            }
            if ("h5".equals(this.a.getDisplayType())) {
                new Handler(Looper.getMainLooper()).postDelayed(new d(this), 100L);
                return;
            }
            if ("native_adc".equals(this.a.getDisplayType())) {
                Nav.d(PopLayer.m().r()).z(this.a.getBenefitsPageUrl() + "&adc_popup=true&adc_popup_ratio=0.9");
                com.aliexpress.sky.user.util.c0.e("AEMember", "AE_Login_HalfContainer_Open", new HashMap());
                return;
            }
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1495604661")) {
            iSurgeon4.surgeon$dispatch("-1495604661", new Object[]{this});
            return;
        }
        com.aliexpress.service.utils.l.a("RegisterBenefitsManager", "jumpToRegisterBenefitsPageV2 enter, bizCode=" + this.c + ", isNeedLanding=" + this.b, new Object[0]);
        if (!"true".equals(this.b) || !RegisterDO.JSON_CMD_REGISTER.equals(this.c)) {
            com.aliexpress.service.utils.l.a("RegisterBenefitsManager", "jumpToRegisterBenefitsPageV2 blocked, condition not met", new Object[0]);
            i("condition_not_met", null, null);
            return;
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-336141079")) {
            zBooleanValue2 = ((Boolean) iSurgeon5.surgeon$dispatch("-336141079", new Object[]{this})).booleanValue();
        } else {
            com.aliexpress.service.utils.l.a("RegisterBenefitsManager", "enableCancelRegisterBenefitsFirstLaunch: " + this.e, new Object[0]);
            zBooleanValue2 = this.e;
        }
        if (zBooleanValue2) {
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-413093189")) {
                zBooleanValue3 = ((Boolean) iSurgeon6.surgeon$dispatch("-413093189", new Object[]{this})).booleanValue();
            } else {
                try {
                    IOnboardService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IOnboardService.class);
                    if (serviceInstance != null) {
                        boolean zShouldNotShowRegisterBenefitsFirstLaunch = serviceInstance.shouldNotShowRegisterBenefitsFirstLaunch();
                        com.aliexpress.service.utils.l.a("RegisterBenefitsManager", "shouldNotShowRegisterBenefitsFirstLaunch: " + zShouldNotShowRegisterBenefitsFirstLaunch, new Object[0]);
                        zBooleanValue3 = zShouldNotShowRegisterBenefitsFirstLaunch;
                    } else {
                        com.aliexpress.service.utils.l.a("RegisterBenefitsManager", "shouldNotShowRegisterBenefitsFirstLaunch: IOnboardService is null", new Object[0]);
                        zBooleanValue3 = false;
                    }
                } catch (Throwable th) {
                    dm.j.a("shouldNotShowRegisterBenefitsFirstLaunch", th);
                }
            }
            if (zBooleanValue3) {
                com.aliexpress.service.utils.l.a("RegisterBenefitsManager", "jumpToRegisterBenefitsPageV2 blocked: hit cancelForceLogin experiment on first install, skip register benefits page", new Object[0]);
                i("first_launch_not_show", null, null);
                return;
            }
        }
        d61.e.b().b(new e(this));
    }

    public final String e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "699930702")) {
            return (String) iSurgeon.surgeon$dispatch("699930702", new Object[]{this, str});
        }
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-391053046")) {
            iSurgeon.surgeon$dispatch("-391053046", new Object[]{this, str});
        } else {
            this.c = str;
        }
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1902517837")) {
            iSurgeon.surgeon$dispatch("-1902517837", new Object[]{this, str});
        } else {
            this.b = str;
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1155692063")) {
            iSurgeon.surgeon$dispatch("-1155692063", new Object[]{this});
            return;
        }
        HashMap map = new HashMap();
        map.put(ACMonitor.EVENT_PARAM_KEY_BIZ_CODE, this.c);
        map.put("isNeedLanding", this.b);
        if (this.a != null) {
            map.put("result", "true");
            map.put("display", this.a.isDisplay() ? "true" : "false");
            map.put("displayType", this.a.getDisplayType());
            map.put("benefitsPageUrl", this.a.getBenefitsPageUrl());
        } else {
            map.put("result", "false");
        }
        com.aliexpress.sky.user.util.c0.o("RegisterBenefitsManager", "register_benefit_guide_false", map);
    }

    public final void i(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "337885676")) {
            iSurgeon.surgeon$dispatch("337885676", new Object[]{this, str, str2, str3});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put(ACMonitor.EVENT_PARAM_KEY_BIZ_CODE, e(this.c));
            map.put("isNeedLanding", e(this.b));
            map.put("reason", e(str));
            map.put("pageUrl", e(str2));
            map.put("displayType", e(str3));
            com.aliexpress.sky.user.util.c0.o("RegisterBenefitsManager", "register_houyi_guide_false", map);
        } catch (Throwable th) {
            dm.j.a("trackHouYiFailed", th);
        }
    }

    public final void j(LoginConfigs.RegisterFinishBenefits registerFinishBenefits) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "530375943")) {
            iSurgeon.surgeon$dispatch("530375943", new Object[]{this, registerFinishBenefits});
        } else {
            this.a = registerFinishBenefits;
        }
    }
}
