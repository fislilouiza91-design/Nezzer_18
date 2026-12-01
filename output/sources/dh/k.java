package dh;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.accs.utl.UTMini;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.jvm.JvmStatic;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final k f51287a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f51288b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f51289c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f51290d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile boolean f51291e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile boolean f51292f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile boolean f51293g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static volatile String f51294h = "KR";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static String f51295i = "10";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static String f51296j = "60";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static boolean f51297k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile float f51298l = 1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile float f51299m = 6.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile float f51300n = 24.0f;

    public static void a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404939423")) {
            iSurgeon.surgeon$dispatch("1404939423", new Object[]{str, map});
        } else if ("push_config".equals(str)) {
            f51287a.u();
        }
    }

    @JvmStatic
    public static final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-720526020")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-720526020", new Object[0])).booleanValue();
        }
        sf.a.a("OrangeManager", kotlin.jvm.internal.i.l(Boolean.valueOf(f51297k), "isAutomaticallyOpenAB,automaticallyOpenAB:"));
        return f51297k;
    }

    @JvmStatic
    public static final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1939798328")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1939798328", new Object[0])).intValue();
        }
        try {
            return Integer.parseInt(f51296j);
        } catch (Throwable th2) {
            aj1.j.f(UTMini.PAGE_AGOO, "getOneHourMaxReportCount_Error", h0.b(new Pair("errorMsg", th2.getMessage())));
            return 60;
        }
    }

    @JvmStatic
    public static final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1582473288")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1582473288", new Object[0])).intValue();
        }
        try {
            return Integer.parseInt(f51295i);
        } catch (Throwable th2) {
            aj1.j.f(UTMini.PAGE_AGOO, "getOneMinuteMaxReportCount_Error", h0.b(new Pair("errorMsg", th2.getMessage())));
            return 10;
        }
    }

    public static final float g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1018134377") ? ((Float) iSurgeon.surgeon$dispatch("1018134377", new Object[0])).floatValue() : f51298l;
    }

    public static final float h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1895416102") ? ((Float) iSurgeon.surgeon$dispatch("-1895416102", new Object[0])).floatValue() : f51299m;
    }

    public static final float i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "68588685") ? ((Float) iSurgeon.surgeon$dispatch("68588685", new Object[0])).floatValue() : f51300n;
    }

    @JvmStatic
    public static final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1574044000")) {
            iSurgeon.surgeon$dispatch("1574044000", new Object[0]);
            return;
        }
        sf.a.a("OrangeManager", "OrangeManager initialize,process:" + ((Object) com.aliexpress.service.utils.u.c(com.aidc.immortal.a.f8351a)) + ",thread:" + ((Object) Thread.currentThread().getName()));
        f51287a.u();
        OrangeConfig.getInstance().registerListener(new String[]{"push_config"}, new j(), true);
    }

    @JvmStatic
    public static final boolean k(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-749504164")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-749504164", new Object[]{str})).booleanValue();
        }
        sf.a.a("OrangeManager", "isEnableAppManagerPushByCountry,country:" + ((Object) str) + ",disableAppManagerPushCountryList:" + f51294h);
        if (str == null || str.length() == 0) {
            return false;
        }
        return !w.u(f51294h, str, false);
    }

    @JvmStatic
    public static final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-329773741")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-329773741", new Object[0])).booleanValue();
        }
        sf.a.a("OrangeManager", kotlin.jvm.internal.i.l(Boolean.valueOf(f51290d), "enableAutomaticallyOpenApp,enableAutomaticallyOpenApp:"));
        return f51290d;
    }

    @JvmStatic
    public static final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1137935880")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1137935880", new Object[0])).booleanValue();
        }
        return true;
    }

    @JvmStatic
    public static final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-466384395") ? ((Boolean) iSurgeon.surgeon$dispatch("-466384395", new Object[0])).booleanValue() : f51293g;
    }

    @JvmStatic
    public static final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "9782332") ? ((Boolean) iSurgeon.surgeon$dispatch("9782332", new Object[0])).booleanValue() : f51288b;
    }

    @JvmStatic
    public static final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2078480480") ? ((Boolean) iSurgeon.surgeon$dispatch("-2078480480", new Object[0])).booleanValue() : f51289c;
    }

    @JvmStatic
    public static final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-29199950")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-29199950", new Object[0])).booleanValue();
        }
        return true;
    }

    public static final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-554691569") ? ((Boolean) iSurgeon.surgeon$dispatch("-554691569", new Object[0])).booleanValue() : f51291e;
    }

    @JvmStatic
    public static final boolean s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-187558312")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-187558312", new Object[0])).booleanValue();
        }
        return true;
    }

    public final boolean c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1691522962") ? ((Boolean) iSurgeon.surgeon$dispatch("-1691522962", new Object[]{this, str, Boolean.FALSE})).booleanValue() : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("push_config", str, String.valueOf(false)));
    }

    public final String d(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2005304027") ? (String) iSurgeon.surgeon$dispatch("2005304027", new Object[]{this, str, str2}) : androidx.recyclerview.widget.b.a("push_config", str, str2, "getInstance().getConfig(…   defaultValue\n        )");
    }

    public final boolean t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1441774604")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1441774604", new Object[]{this})).booleanValue();
        }
        sf.a.a("OrangeManager", kotlin.jvm.internal.i.l(Boolean.valueOf(f51292f), "isEnableSensitivity,isEnableSensitivity:"));
        return f51292f;
    }

    public final void u() {
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1984838666")) {
            iSurgeon.surgeon$dispatch("1984838666", new Object[]{this});
            return;
        }
        try {
            k kVar = f51287a;
            f51288b = kVar.c("push_upload_enter");
            f51289c = kVar.c("push_upload_exit");
            f51295i = kVar.d("max_report_count_by_minute", "10");
            f51296j = kVar.d("max_report_count_by_hour", "60");
            f51290d = kVar.c("push_automatically_open_app_v2");
            f51291e = kVar.c("push_enable_report_ut_user_event");
            f51292f = kVar.c("push_enable_sensitivity");
            f51297k = kVar.c("push_automatically_open_app_ab");
            f51294h = kVar.d("disable_app_manager_push_country_list", "KR");
            float f12 = Float.parseFloat(kVar.d("unlock_trigger_update_notify_duration_hour", "6"));
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "282277666")) {
                iSurgeon2.surgeon$dispatch("282277666", new Object[]{Float.valueOf(f12)});
            } else {
                f51299m = f12;
            }
            float f13 = Float.parseFloat(kVar.d("unlock_trigger_double_exposure_notify_duration_hour", "1"));
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "2137527259")) {
                iSurgeon3.surgeon$dispatch("2137527259", new Object[]{Float.valueOf(f13)});
            } else {
                f51298l = f13;
            }
            float f14 = Float.parseFloat(kVar.d("unlock_trigger_update_notify_fatigue_hour", "24"));
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-679812041")) {
                iSurgeon4.surgeon$dispatch("-679812041", new Object[]{Float.valueOf(f14)});
            } else {
                f51300n = f14;
            }
            f51293g = kVar.c("enable_push_url_white_list_v2");
            sf.a.a("OrangeManager", "updateConfigurations,process:" + ((Object) com.aliexpress.service.utils.u.c(com.aidc.immortal.a.f8351a)) + ",thread:" + ((Object) Thread.currentThread().getName()) + ", enableRevokeNotify:true,enableBadge:true,enableReportAppEnter:" + f51288b + ",enableReportAppExit:" + f51289c + ",enableReportBattery:true,maxReportCountByMinute:" + f51295i + ",maxReportCountByHour:" + f51296j + ",enableAutomaticallyOpenApp:" + f51290d + ",automaticallyOpenAB:" + f51297k + ",enableSensitivity:" + f51292f + ",disableAppManagerPushCountryList:" + f51294h + ",unlockTriggerRenewNotifyDurationHour:" + h() + ",unlockTriggerDoubleExposureNotifyDurationHour:" + g() + ",unlockTriggerRenewNotifyFatigueHour:" + i());
            objM197constructorimpl = Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
        if (thM200exceptionOrNullimpl != null) {
            HashMap map = new HashMap();
            String message = thM200exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "";
            }
            map.put("errorMsg", message);
            aj1.j.f(UTMini.PAGE_AGOO, "updateConfigurations_Error", map);
            sf.a.b("OrangeManager", kotlin.jvm.internal.i.l(thM200exceptionOrNullimpl.getMessage(), "updateConfigurations_Error,errorMsg:"));
        }
    }
}
