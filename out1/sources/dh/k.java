package dh;

import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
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
    public static final k f12925a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f12926b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f12927c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f12928d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile boolean f12929e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile boolean f12930f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile boolean f12931g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static volatile String f12932h = "KR";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static String f12933i = "10";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static String f12934j = "60";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static boolean f12935k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile float f12936l = 1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile float f12937m = 6.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile float f12938n = 24.0f;

    public static void a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404939423")) {
            iSurgeon.surgeon$dispatch("1404939423", new Object[]{str, map});
        } else if ("push_config".equals(str)) {
            f12925a.u();
        }
    }

    @JvmStatic
    public static final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-720526020")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-720526020", new Object[0])).booleanValue();
        }
        sf.a.a("OrangeManager", kotlin.jvm.internal.i.l(Boolean.valueOf(f12935k), "isAutomaticallyOpenAB,automaticallyOpenAB:"));
        return f12935k;
    }

    @JvmStatic
    public static final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1939798328")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1939798328", new Object[0])).intValue();
        }
        try {
            return Integer.parseInt(f12934j);
        } catch (Throwable th2) {
            aj1.j.f("Page_Push", "getOneHourMaxReportCount_Error", h0.b(new Pair(AHESnapshotModel.KEY_ERROR_MSG, th2.getMessage())));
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
            return Integer.parseInt(f12933i);
        } catch (Throwable th2) {
            aj1.j.f("Page_Push", "getOneMinuteMaxReportCount_Error", h0.b(new Pair(AHESnapshotModel.KEY_ERROR_MSG, th2.getMessage())));
            return 10;
        }
    }

    public static final float g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1018134377") ? ((Float) iSurgeon.surgeon$dispatch("1018134377", new Object[0])).floatValue() : f12936l;
    }

    public static final float h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1895416102") ? ((Float) iSurgeon.surgeon$dispatch("-1895416102", new Object[0])).floatValue() : f12937m;
    }

    public static final float i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "68588685") ? ((Float) iSurgeon.surgeon$dispatch("68588685", new Object[0])).floatValue() : f12938n;
    }

    @JvmStatic
    public static final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1574044000")) {
            iSurgeon.surgeon$dispatch("1574044000", new Object[0]);
            return;
        }
        sf.a.a("OrangeManager", "OrangeManager initialize,process:" + ((Object) com.aliexpress.service.utils.u.c(com.aidc.immortal.a.f6247a)) + ",thread:" + ((Object) Thread.currentThread().getName()));
        f12925a.u();
        OrangeConfig.getInstance().registerListener(new String[]{"push_config"}, new j(), true);
    }

    @JvmStatic
    public static final boolean k(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-749504164")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-749504164", new Object[]{str})).booleanValue();
        }
        sf.a.a("OrangeManager", "isEnableAppManagerPushByCountry,country:" + ((Object) str) + ",disableAppManagerPushCountryList:" + f12932h);
        if (str == null || str.length() == 0) {
            return false;
        }
        return !w.u(f12932h, str, false);
    }

    @JvmStatic
    public static final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-329773741")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-329773741", new Object[0])).booleanValue();
        }
        sf.a.a("OrangeManager", kotlin.jvm.internal.i.l(Boolean.valueOf(f12928d), "enableAutomaticallyOpenApp,enableAutomaticallyOpenApp:"));
        return f12928d;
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
        return InstrumentAPI.support(iSurgeon, "-466384395") ? ((Boolean) iSurgeon.surgeon$dispatch("-466384395", new Object[0])).booleanValue() : f12931g;
    }

    @JvmStatic
    public static final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "9782332") ? ((Boolean) iSurgeon.surgeon$dispatch("9782332", new Object[0])).booleanValue() : f12926b;
    }

    @JvmStatic
    public static final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2078480480") ? ((Boolean) iSurgeon.surgeon$dispatch("-2078480480", new Object[0])).booleanValue() : f12927c;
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
        return InstrumentAPI.support(iSurgeon, "-554691569") ? ((Boolean) iSurgeon.surgeon$dispatch("-554691569", new Object[0])).booleanValue() : f12929e;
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
        return InstrumentAPI.support(iSurgeon, "-1691522962") ? ((Boolean) iSurgeon.surgeon$dispatch("-1691522962", new Object[]{this, str, Boolean.FALSE})).booleanValue() : "true".equals(OrangeConfig.getInstance().getConfig("push_config", str, String.valueOf(false)));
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
        sf.a.a("OrangeManager", kotlin.jvm.internal.i.l(Boolean.valueOf(f12930f), "isEnableSensitivity,isEnableSensitivity:"));
        return f12930f;
    }

    public final void u() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1984838666")) {
            iSurgeon.surgeon$dispatch("1984838666", new Object[]{this});
            return;
        }
        try {
            k kVar = f12925a;
            f12926b = kVar.c("push_upload_enter");
            f12927c = kVar.c("push_upload_exit");
            f12933i = kVar.d("max_report_count_by_minute", q0.q.SECURITY_FAILED);
            f12934j = kVar.d("max_report_count_by_hour", "60");
            f12928d = kVar.c("push_automatically_open_app_v2");
            f12929e = kVar.c("push_enable_report_ut_user_event");
            f12930f = kVar.c("push_enable_sensitivity");
            f12935k = kVar.c("push_automatically_open_app_ab");
            f12932h = kVar.d("disable_app_manager_push_country_list", "KR");
            float f10 = Float.parseFloat(kVar.d("unlock_trigger_update_notify_duration_hour", "6"));
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "282277666")) {
                iSurgeon2.surgeon$dispatch("282277666", new Object[]{Float.valueOf(f10)});
            } else {
                f12937m = f10;
            }
            float f11 = Float.parseFloat(kVar.d("unlock_trigger_double_exposure_notify_duration_hour", "1"));
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "2137527259")) {
                iSurgeon3.surgeon$dispatch("2137527259", new Object[]{Float.valueOf(f11)});
            } else {
                f12936l = f11;
            }
            float f12 = Float.parseFloat(kVar.d("unlock_trigger_update_notify_fatigue_hour", q0.q.ZIP_REMOVED_BY_CLEAR));
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-679812041")) {
                iSurgeon4.surgeon$dispatch("-679812041", new Object[]{Float.valueOf(f12)});
            } else {
                f12938n = f12;
            }
            f12931g = kVar.c("enable_push_url_white_list_v2");
            sf.a.a("OrangeManager", "updateConfigurations,process:" + ((Object) com.aliexpress.service.utils.u.c(com.aidc.immortal.a.f6247a)) + ",thread:" + ((Object) Thread.currentThread().getName()) + ", enableRevokeNotify:true,enableBadge:true,enableReportAppEnter:" + f12926b + ",enableReportAppExit:" + f12927c + ",enableReportBattery:true,maxReportCountByMinute:" + f12933i + ",maxReportCountByHour:" + f12934j + ",enableAutomaticallyOpenApp:" + f12928d + ",automaticallyOpenAB:" + f12935k + ",enableSensitivity:" + f12930f + ",disableAppManagerPushCountryList:" + f12932h + ",unlockTriggerRenewNotifyDurationHour:" + h() + ",unlockTriggerDoubleExposureNotifyDurationHour:" + g() + ",unlockTriggerRenewNotifyFatigueHour:" + i());
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            HashMap map = new HashMap();
            String message = th3.getMessage();
            if (message == null) {
                message = CodeInputView.EMPTY_TEXT;
            }
            map.put(AHESnapshotModel.KEY_ERROR_MSG, message);
            aj1.j.f("Page_Push", "updateConfigurations_Error", map);
            sf.a.b("OrangeManager", kotlin.jvm.internal.i.l(th3.getMessage(), "updateConfigurations_Error,errorMsg:"));
        }
    }
}
