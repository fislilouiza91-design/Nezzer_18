package j61;

import android.app.Activity;
import android.app.Application;
import androidx.fragment.app.FragmentActivity;
import bg0.b;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.settings.SettingsFragment;
import com.aliexpress.sky.exception.SkyInitializedError;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.manager.z;
import ep0.h;
import java.util.HashMap;
import k61.o;
import q61.j;
import zl.c;
import zl.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f14216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f14217b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f14218c;

    public static a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1038139585")) {
            return (a) iSurgeon.surgeon$dispatch("1038139585", new Object[0]);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "21683379")) {
            iSurgeon2.surgeon$dispatch("21683379", new Object[0]);
        } else if (!f14216a) {
            throw new SkyInitializedError("You must invoke initialize() first");
        }
        if (f14218c == null) {
            synchronized (a.class) {
                try {
                    if (f14218c == null) {
                        f14218c = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f14218c;
    }

    public static void h(Application application, j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2105890003")) {
            iSurgeon.surgeon$dispatch("2105890003", new Object[]{application, jVar});
            return;
        }
        if (f14216a) {
            return;
        }
        synchronized (f14217b) {
            try {
                if (!f14216a) {
                    o.i(application, jVar);
                    f14216a = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void i(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930785506")) {
            iSurgeon.surgeon$dispatch("-930785506", new Object[]{application});
        } else {
            SkyConfigManager.l();
        }
    }

    public static void j(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1674512946")) {
            iSurgeon.surgeon$dispatch("-1674512946", new Object[]{application});
        } else {
            z.a.m(application);
        }
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-87879840") ? (String) iSurgeon.surgeon$dispatch("-87879840", new Object[]{this}) : o.c().b();
    }

    public final LoginInfo c() throws SkyNeedLoginException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-200716529") ? (LoginInfo) iSurgeon.surgeon$dispatch("-200716529", new Object[]{this}) : o.c().d();
    }

    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2145457271") ? (String) iSurgeon.surgeon$dispatch("-2145457271", new Object[]{this}) : o.c().e();
    }

    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "415688167") ? (String) iSurgeon.surgeon$dispatch("415688167", new Object[]{this}) : o.c().f();
    }

    public final void f(LoginInfo loginInfo, c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-282915599")) {
            iSurgeon.surgeon$dispatch("-282915599", new Object[]{this, loginInfo, cVar});
        } else {
            o.c().g(loginInfo, cVar);
        }
    }

    public final void g(Activity activity, HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "308878280")) {
            iSurgeon.surgeon$dispatch("308878280", new Object[]{this, activity, map});
        } else {
            if (activity == null) {
                return;
            }
            o.c().h(activity, map);
        }
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1307933521") ? ((Boolean) iSurgeon.surgeon$dispatch("1307933521", new Object[]{this})).booleanValue() : o.c().k();
    }

    public final void l(String str, String str2, String str3, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1456245871")) {
            iSurgeon.surgeon$dispatch("1456245871", new Object[]{this, str, str2, null, null, str3, null, bVar});
        } else {
            o.c().l(str, str2, str3, bVar);
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1982004331")) {
            iSurgeon.surgeon$dispatch("-1982004331", new Object[]{this});
        } else {
            o.c().m();
        }
    }

    public final void n(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1378847482")) {
            iSurgeon.surgeon$dispatch("1378847482", new Object[]{this, 3, hVar});
        } else {
            o.c().o(hVar);
        }
    }

    public final boolean o(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1577005109") ? ((Boolean) iSurgeon.surgeon$dispatch("1577005109", new Object[]{this, 2, gVar})).booleanValue() : o.c().p(gVar);
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-258758056")) {
            iSurgeon.surgeon$dispatch("-258758056", new Object[]{this, Boolean.TRUE});
        } else {
            o.c().q();
        }
    }

    public final void q(FragmentActivity fragmentActivity, String str, String str2, String str3, String str4, SettingsFragment.b.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1014761699")) {
            iSurgeon.surgeon$dispatch("-1014761699", new Object[]{this, fragmentActivity, str, str2, str3, str4, null, null, aVar});
        } else {
            o.c().r(fragmentActivity, str, str2, str3, str4, aVar);
        }
    }

    public final void r(Activity activity, HashMap map, l61.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1479706446")) {
            iSurgeon.surgeon$dispatch("1479706446", new Object[]{this, activity, map, null, aVar});
        } else {
            o.c().s(activity, map, aVar);
        }
    }

    public final void s(Activity activity, l61.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "79946853")) {
            iSurgeon.surgeon$dispatch("79946853", new Object[]{this, activity, aVar});
        } else {
            o.c().t(activity, aVar);
        }
    }
}
