package x40;

import android.taobao.windvane.extra.uc.v;
import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.media.video.controller.AEDetailVideoControllerView;
import com.aliexpress.service.config.IAppConfig;
import com.aliexpress.service.utils.l;
import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import o40.h;
import o40.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final d a;
    public static boolean b = false;

    @NotNull
    public static String c = "";
    public static boolean d = false;
    public static boolean e = true;
    public static boolean f;

    @Nullable
    public static Boolean g;
    public static boolean h;
    public static boolean i;

    @Nullable
    public static Boolean j;

    static {
        d dVar = new d();
        a = dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1982972425")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-1982972425", new Object[]{dVar})).getClass();
        } else {
            zb0.c.a.e();
        }
    }

    public static void a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1955484776")) {
            iSurgeon.surgeon$dispatch("-1955484776", new Object[]{str, map});
            return;
        }
        if (map != null) {
            if (map.get("isEnableCollectDxStatus") != null) {
                i = "true".equals(map.get("isEnableCollectDxStatus"));
                ib0.a.c().u("enable_collect_dx_status", i);
            }
            l.a("HomeOrange", i.l(map.get("isEnableCollectDxStatus"), "isEnableCollectDxStatus onConfig update origin value = "), new Object[0]);
            l.a("HomeOrange", i.l(Boolean.valueOf(i), "isEnableCollectDxStatus onConfig update = "), new Object[0]);
        }
    }

    public static void b(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "33517813")) {
            iSurgeon.surgeon$dispatch("33517813", new Object[]{str, map});
            return;
        }
        if (map != null) {
            if (map.get("enableGuessLikeLazyInit") != null) {
                e = "true".equals(map.get("enableGuessLikeLazyInit"));
                ib0.a.c().u("isEnableGuessLikeLazyInit", e);
            }
            l.a("HomeOrange", i.l(Boolean.valueOf(e), "isEnableGuessLikeLazyInit onConfig update = "), new Object[0]);
            l.a("HomeOrange", i.l(map.get("enableGuessLikeLazyInit"), "isEnableGuessLikeLazyInit onConfig update origin value = "), new Object[0]);
        }
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-391629305") ? ((Boolean) iSurgeon.surgeon$dispatch("-391629305", new Object[]{this})).booleanValue() : c.a.i("aheHotPreload", true);
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "760190805") ? ((Boolean) iSurgeon.surgeon$dispatch("760190805", new Object[]{this})).booleanValue() : c.a.i("enableExposureOpt", true);
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1838878761")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1838878761", new Object[]{this})).booleanValue();
        }
        Boolean bool = g;
        if (bool != null) {
            return i.a(bool, Boolean.TRUE);
        }
        if (Log.isLoggable("galaxyProtocol", 2)) {
            return true;
        }
        Boolean boolValueOf = Boolean.valueOf(c.a.i("enableGalaxyProtocol", true));
        g = boolValueOf;
        return i.a(boolValueOf, Boolean.TRUE);
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1926060480")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1926060480", new Object[]{this})).booleanValue();
        }
        return c.a.i("enableGifDowngrade", true) && e.a.P();
    }

    public final boolean g() {
        boolean zContains;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-487012222")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-487012222", new Object[]{this})).booleanValue();
        }
        if (c.a.i("enableHarnessNewHome", true)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-402905138")) {
                zContains = ((Boolean) iSurgeon2.surgeon$dispatch("-402905138", new Object[]{this})).booleanValue();
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1780200507")) {
                    iSurgeon3.surgeon$dispatch("1780200507", new Object[]{this});
                } else if (!d) {
                    String strG = f.d.g("pref_key_home_harness_country_list", InitSecurityBridge.BLANK_STRING);
                    i.e(strG, "HomePrefManager.getStrin…HARNESS_COUNTRY_LIST, \"\")");
                    c = strG;
                    d = true;
                }
                String strG2 = tg0.e.q().g();
                zContains = (c.length() == 0 || strG2 == null || strG2.length() == 0) ? false : w.M(c, new String[]{","}, 0, 6).contains(strG2);
            }
            if (!zContains) {
                if (b) {
                    h hVar = h.a;
                    String strC0 = j.a.c0();
                    if (hVar.c()) {
                        StringBuilder sbB = v.b(strC0, ": ");
                        d dVar = a;
                        sbB.append(i.l(Boolean.valueOf(dVar.r()), "enableHarnessNewHome: experimentValid =  "));
                        System.out.println((Object) sbB.toString());
                        if (hVar.d()) {
                            hVar.a().add(i.l(Boolean.valueOf(dVar.r()), "enableHarnessNewHome: experimentValid =  "));
                            return true;
                        }
                    }
                } else {
                    IAppConfig iAppConfigA = y51.c.b().a();
                    if (!(iAppConfigA != null && iAppConfigA.isDebug()) || (!Log.isLoggable("enableNewHome", 2) && !ib0.a.c().a("is_home_harness_enable", false))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-268256878")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-268256878", new Object[]{this})).booleanValue();
        }
        return c.a.i("enableMTLFPSOpt", true) && e.a.P();
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "906242629") ? ((Boolean) iSurgeon.surgeon$dispatch("906242629", new Object[]{this})).booleanValue() : c.a.i("enablePriceDowngrade", true);
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1890393654")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1890393654", new Object[]{this})).booleanValue();
        }
        return c.a.i("enableTabBarDowngrade", true) && e.a.P();
    }

    public final long k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1304830621")) {
            return ((Long) iSurgeon.surgeon$dispatch("1304830621", new Object[]{this})).longValue();
        }
        if (c.a.i("ADCPreInitDelayTime500", false)) {
            return 500L;
        }
        if (c.a.i("ADCPreInitDelayTime1000V2", false)) {
            return 1000L;
        }
        if (c.a.i("ADCPreInitDelayTime3000", false)) {
            return OrderTotalData.PriceReminder.DEFAULT_DURATION_MS;
        }
        if (c.a.i("ADCPreInitDelayTime4000", false)) {
            return AEDetailVideoControllerView.ControllAutoHideDuration;
        }
        return c.a.i("ADCPreInitDelayTime5000", false) ? 5000L : 0L;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "217216992")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("217216992", new Object[]{this})).booleanValue();
        }
        Map mapB = zg0.a.b("ae_android_biz_home");
        return mapB != null && "true".equals(mapB.get("need_append_trace_to_url"));
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1739009563")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1739009563", new Object[]{this})).booleanValue();
        }
        if (!h) {
            h = true;
            i = ib0.a.c().a("enable_collect_dx_status", false);
            zg0.a.c("ae_android_biz_home_dx", new sf.e());
        }
        return i;
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-465593223")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-465593223", new Object[]{this})).booleanValue();
        }
        if (!f) {
            f = true;
            e = ib0.a.c().a("isEnableGuessLikeLazyInit", true);
            zg0.a.c("ae_android_biz_home", new com.aliexpress.android.placeorder.ui.popup.e());
        }
        l.a("HomeOrange", i.l(Boolean.valueOf(e), "isEnableGuessLikeLazyInit = "), new Object[0]);
        return e;
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "123640396")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("123640396", new Object[]{this})).booleanValue();
        }
        c cVar = c.a;
        return cVar.i(cVar.g(), true);
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-913420580")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-913420580", new Object[]{this})).booleanValue();
        }
        Boolean bool = j;
        if (bool != null) {
            return bool.booleanValue();
        }
        c cVar = c.a;
        boolean zI = cVar.i(cVar.d(), true);
        j = Boolean.valueOf(zI);
        return zI;
    }

    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "35961425") ? ((Boolean) iSurgeon.surgeon$dispatch("35961425", new Object[]{this})).booleanValue() : c.a.i("isEnableWarmUpEntranceViewSupportRTL", true);
    }

    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "390750503") ? ((Boolean) iSurgeon.surgeon$dispatch("390750503", new Object[]{this})).booleanValue() : b;
    }

    public final boolean s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "828054227") ? ((Boolean) iSurgeon.surgeon$dispatch("828054227", new Object[]{this})).booleanValue() : c.a.i("optStripServiceDiff", true);
    }

    public final boolean t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1459342885") ? ((Boolean) iSurgeon.surgeon$dispatch("-1459342885", new Object[]{this})).booleanValue() : c.a.i("searchExposureAsync", true);
    }

    public final void u(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1919680189")) {
            iSurgeon.surgeon$dispatch("-1919680189", new Object[]{this, Boolean.valueOf(z)});
        } else {
            b = z;
        }
    }
}
