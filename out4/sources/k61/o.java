package k61;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.module.settings.SettingsFragment;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.exception.SkyUserInitializedError;
import com.aliexpress.sky.user.interf.ISkyUserModule$Command;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.manager.c0;
import com.aliexpress.sky.user.ui.SkyShellActivity;
import com.aliexpress.sky.user.util.AEWVPasskey;
import com.iap.ac.android.common.log.ACMonitor;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import o61.h0;
import s61.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static long a;
    public static o b;
    public static Application c;
    public static boolean d;
    public static final Object e = new Object();
    public static final Handler f = new Handler(Looper.getMainLooper());

    public static o c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "60231488")) {
            return (o) iSurgeon.surgeon$dispatch("60231488", new Object[0]);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1624432515")) {
            iSurgeon2.surgeon$dispatch("1624432515", new Object[0]);
        } else if (!d) {
            throw new SkyUserInitializedError("You must invoke initialize() first");
        }
        if (b == null) {
            synchronized (o.class) {
                try {
                    if (b == null) {
                        b = new o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public static void i(Application application, q61.j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1280749565")) {
            iSurgeon.surgeon$dispatch("-1280749565", new Object[]{application, jVar});
            return;
        }
        if (d) {
            return;
        }
        synchronized (e) {
            try {
                if (!d) {
                    c = application;
                    e.b(application);
                    c0.g().o(jVar);
                    c0.g().m(jVar);
                    c0.g().u(jVar);
                    c0.g().v(jVar);
                    c0.g().r(new g(jVar));
                    c0.g().n(jVar);
                    c0.g().s(jVar);
                    pl.a.n(application, new h());
                    ql.e.b().d(SkyConfigManager.l());
                    h0.a.a();
                    WVPluginManager.registerPlugin(AEWVPasskey.TAG, AEWVPasskey.class, true);
                    d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, w wVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1437512803")) {
            iSurgeon.surgeon$dispatch("-1437512803", new Object[]{this, str, str2, str3, str4, str5, str6, str7, null, wVar});
        } else {
            pl.a.h().c(str, str2, str3, str4, str5, str6, str7, wVar);
        }
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "75174544") ? (String) iSurgeon.surgeon$dispatch("75174544", new Object[]{this}) : pl.a.h().f();
    }

    public final LoginInfo d() throws SkyNeedLoginException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-505819585") ? (LoginInfo) iSurgeon.surgeon$dispatch("-505819585", new Object[]{this}) : pl.a.h().i();
    }

    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1385738663") ? (String) iSurgeon.surgeon$dispatch("-1385738663", new Object[]{this}) : pl.a.h().j();
    }

    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1802838761") ? (String) iSurgeon.surgeon$dispatch("-1802838761", new Object[]{this}) : pl.a.h().k();
    }

    public final void g(LoginInfo loginInfo, zl.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1001049121")) {
            iSurgeon.surgeon$dispatch("1001049121", new Object[]{this, loginInfo, cVar});
        } else {
            pl.a.h().m(loginInfo, cVar);
        }
    }

    public final void h(Activity activity, HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1539858168")) {
            iSurgeon.surgeon$dispatch("1539858168", new Object[]{this, activity, map});
            return;
        }
        if (activity == null || k()) {
            return;
        }
        String strS = PopLayer.m().s();
        if (map != null && map.containsKey(ACMonitor.EVENT_PARAM_KEY_BIZ_CODE)) {
            strS = map.get(ACMonitor.EVENT_PARAM_KEY_BIZ_CODE);
        }
        o61.i.s().n(activity, activity, strS);
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-960885197")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-960885197", new Object[]{this})).booleanValue();
        }
        String strS = PopLayer.m().s();
        return "com.aliexpress.sky.user.ui.SkyShellActivity".equals(strS) || "com.aliexpress.sky.user.ui.SkyVerifyActivity".equals(strS) || "com.aliexpress.sky.user.ui.SkyVerifyCpfActivity".equals(strS) || "com.aliexpress.sky.user.ui.SkySetPasswordActivity".equals(strS) || "com.aliexpress.sky.user.ui.SkyKCBVerifyActivity".equals(strS) || "com.alibaba.sky.auth.snsuser.ui.SnsLoginActivity".equals(strS) || "com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity".equals(strS) || "com.aliexpress.sky.user.ui.SkyBindPhoneActivity".equals(strS) || (x.f(strS) && strS.contains("androidx.credentials"));
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1240464767") ? ((Boolean) iSurgeon.surgeon$dispatch("-1240464767", new Object[]{this})).booleanValue() : pl.a.h().o();
    }

    public final void l(String str, String str2, String str3, bg0.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879986785")) {
            iSurgeon.surgeon$dispatch("-879986785", new Object[]{this, str, str2, null, null, str3, null, bVar});
        } else {
            pl.a.h().p(str, str2, (String) null, (String) null, str3, bVar);
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1513310821")) {
            iSurgeon.surgeon$dispatch("1513310821", new Object[]{this});
            return;
        }
        pl.a.h().r();
        if (com.aliexpress.sky.user.util.c.a.b()) {
            o61.i.a();
        }
    }

    public final void n(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-940447535")) {
            iSurgeon.surgeon$dispatch("-940447535", new Object[]{this, activity});
        } else if (Build.VERSION.SDK_INT < 34) {
            activity.overridePendingTransition(2130772162, 2130772161);
        }
    }

    public final void o(ep0.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1861234134")) {
            iSurgeon.surgeon$dispatch("-1861234134", new Object[]{this, 3, hVar});
        } else {
            pl.a.h().u(hVar);
        }
    }

    public final boolean p(zl.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-882818299") ? ((Boolean) iSurgeon.surgeon$dispatch("-882818299", new Object[]{this, 2, gVar})).booleanValue() : pl.a.h().v(gVar);
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "345896232")) {
            iSurgeon.surgeon$dispatch("345896232", new Object[]{this, Boolean.TRUE});
        } else {
            pl.a.h().y();
        }
    }

    public final void r(FragmentActivity fragmentActivity, String str, String str2, String str3, String str4, SettingsFragment.b.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1138280979")) {
            iSurgeon.surgeon$dispatch("-1138280979", new Object[]{this, fragmentActivity, str, str2, str3, str4, null, null, aVar});
        } else {
            com.aliexpress.sky.user.manager.g.a().b(fragmentActivity, str, str2, str3, str4, aVar);
        }
    }

    public final void s(Activity activity, HashMap map, l61.a aVar) {
        LoginInfo loginInfoI;
        Set<Map.Entry> setEntrySet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1881236094")) {
            iSurgeon.surgeon$dispatch("1881236094", new Object[]{this, activity, map, null, aVar});
            return;
        }
        boolean zO = pl.a.h().o();
        try {
            if (j()) {
                HashMap map2 = new HashMap();
                map2.put("activityName", PopLayer.m().s());
                com.aliexpress.sky.user.util.c0.f("alreadyInLogin", map2);
                return;
            }
            loginInfoI = pl.a.h().i();
            Handler handler = f;
            if (zO && loginInfoI != null) {
                handler.post(new i(aVar, loginInfoI));
                return;
            }
            if (activity == null) {
                handler.post(new k(aVar));
                return;
            }
            com.aliexpress.sky.user.util.c0.f("AE_Android_Sky_Sdk_Invoke_ShowLoginView", null);
            Intent intent = new Intent(activity, (Class<?>) SkyShellActivity.class);
            intent.addFlags(67108864);
            long j = a + 1;
            a = j;
            f.b(j, new j(aVar));
            intent.putExtra("TransactionId", a);
            intent.putExtra("Command", ISkyUserModule$Command.LOGIN.toString());
            if (map != null && (setEntrySet = map.entrySet()) != null) {
                for (Map.Entry entry : setEntrySet) {
                    if (entry != null) {
                        String str = (String) entry.getKey();
                        String str2 = (String) entry.getValue();
                        if (!TextUtils.isEmpty(str)) {
                            if (str2 == null) {
                                str2 = "";
                            }
                            intent.putExtra(str, str2);
                        }
                    }
                }
            }
            activity.startActivity(intent);
            n(activity);
        } catch (SkyNeedLoginException e2) {
            dm.j.a("SkyUserSdk_ShowLoginView_Error", e2);
            loginInfoI = null;
        }
    }

    public final void t(Activity activity, l61.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1228147509")) {
            iSurgeon.surgeon$dispatch("1228147509", new Object[]{this, activity, aVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1570280231")) {
            iSurgeon2.surgeon$dispatch("-1570280231", new Object[]{this, activity, null, aVar});
        } else {
            s(activity, null, aVar);
        }
    }

    public final void u(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        LoginInfo loginInfoI = null;
        if (InstrumentAPI.support(iSurgeon, "939735877")) {
            iSurgeon.surgeon$dispatch("939735877", new Object[]{this, activity, null});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1873596639")) {
            iSurgeon2.surgeon$dispatch("-1873596639", new Object[]{this, activity, null, null});
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "979000476")) {
            iSurgeon3.surgeon$dispatch("979000476", new Object[]{this, activity, null, null, null});
            return;
        }
        boolean zO = pl.a.h().o();
        try {
            if (j()) {
                HashMap map = new HashMap();
                map.put("activityName", PopLayer.m().s());
                com.aliexpress.sky.user.util.c0.f("alreadyInLogin", map);
                return;
            }
            loginInfoI = pl.a.h().i();
            Handler handler = f;
            if (zO && loginInfoI != null) {
                handler.post(new l());
                return;
            }
            if (activity == null) {
                handler.post(new n());
                return;
            }
            Intent intent = new Intent(activity, (Class<?>) SkyShellActivity.class);
            intent.addFlags(67108864);
            long j = a + 1;
            a = j;
            f.b(j, new m());
            intent.putExtra("TransactionId", a);
            intent.putExtra("Command", ISkyUserModule$Command.REGISTER.toString());
            activity.startActivity(intent);
            n(activity);
        } catch (SkyNeedLoginException e2) {
            dm.j.a("SkyUserSdk_ShowRegisterView_Error", e2);
        }
    }
}
