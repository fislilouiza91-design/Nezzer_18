package za;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.work.impl.utils.d;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.module.cart.anc.biz.h;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated(message = "use SearchPerfOrangeUtil")
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f75286a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f75287b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f75288c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static Boolean f75289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f75290e;

    public static void a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "814793338")) {
            iSurgeon.surgeon$dispatch("814793338", new Object[]{"qr_black_url_list", str, map});
        } else {
            if (map == null || map.get("qr_black_url_list") == null) {
                return;
            }
            ib0.a.c().A("search_config_v2_".concat("qr_black_url_list"), (String) map.get("qr_black_url_list"));
        }
    }

    public static void b(String str, String str2, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "588002091")) {
            iSurgeon.surgeon$dispatch("588002091", new Object[]{str, str2, map});
        } else {
            if (map == null || map.get(str) == null) {
                return;
            }
            ib0.a.c().u("search_config_v2_".concat(str), MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(map.get(str)));
        }
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1976864196") ? ((Boolean) iSurgeon.surgeon$dispatch("-1976864196", new Object[]{this})).booleanValue() : d("enable_feedback_all_filed", true);
    }

    public final boolean d(@NotNull String str, boolean z12) {
        int i12 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "301254753")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("301254753", new Object[]{this, str, Boolean.valueOf(z12)})).booleanValue();
        }
        LinkedHashMap linkedHashMap = f75287b;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            i.c(obj);
            return ((Boolean) obj).booleanValue();
        }
        Map<String, String> mapC = zg0.a.c("search_config_v2", new h(str, i12));
        boolean zA = (mapC == null || mapC.get(str) == null) ? ib0.a.c().a("search_config_v2_".concat(str), z12) : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(mapC.get(str));
        linkedHashMap.put(str, Boolean.valueOf(zA));
        return zA;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "977315089")) {
            return (String) iSurgeon.surgeon$dispatch("977315089", new Object[]{this, "qr_black_url_list", "^https?:\\/\\/x\\.com.*$"});
        }
        LinkedHashMap linkedHashMap = f75288c;
        if (linkedHashMap.containsKey("qr_black_url_list")) {
            return (String) linkedHashMap.get("qr_black_url_list");
        }
        Map<String, String> mapC = zg0.a.c("search_config_v2", new d());
        String strN = (mapC == null || mapC.get("qr_black_url_list") == null) ? ib0.a.c().n("search_config_v2_".concat("qr_black_url_list"), "^https?:\\/\\/x\\.com.*$") : mapC.get("qr_black_url_list");
        linkedHashMap.put("qr_black_url_list", strN);
        return strN;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1954103151") ? ((Boolean) iSurgeon.surgeon$dispatch("1954103151", new Object[]{this})).booleanValue() : d("enable_search_activate_flicker", true);
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-642707313") ? ((Boolean) iSurgeon.surgeon$dispatch("-642707313", new Object[]{this})).booleanValue() : d("enable_active_request_track", false);
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "596559697") ? ((Boolean) iSurgeon.surgeon$dispatch("596559697", new Object[]{this})).booleanValue() : d("enable_search_home_last_result_fix", true);
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1758272785") ? ((Boolean) iSurgeon.surgeon$dispatch("-1758272785", new Object[]{this})).booleanValue() : d("enable_search_i2q_optimize", true);
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-382720582") ? ((Boolean) iSurgeon.surgeon$dispatch("-382720582", new Object[]{this})).booleanValue() : d("enable_rcmd_page_preload", true);
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2006156403") ? ((Boolean) iSurgeon.surgeon$dispatch("-2006156403", new Object[]{this})).booleanValue() : d("enable_product_id_optimize", true);
    }

    public final boolean l(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "733923224")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("733923224", new Object[]{this, str})).booleanValue();
        }
        if ("appJustForYouNew".equals(str)) {
            return false;
        }
        return d("enable_rcmd_anc_exp_fix", true);
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1472944702") ? ((Boolean) iSurgeon.surgeon$dispatch("-1472944702", new Object[]{this})).booleanValue() : d("enable_search_rcmd_load_more_fix", true);
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "766684196") ? ((Boolean) iSurgeon.surgeon$dispatch("766684196", new Object[]{this})).booleanValue() : d("enable_rcmd_sort_remove_card", false);
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2084260459") ? ((Boolean) iSurgeon.surgeon$dispatch("2084260459", new Object[]{this})).booleanValue() : d("enable_search_up_wall_params", true);
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-410192934")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-410192934", new Object[]{this})).booleanValue();
        }
        if (f75289d == null) {
            AEGlobalExperimentSDK aEGlobalExperimentSDK = AEGlobalExperimentSDK.f20324a;
            if (i.a(aEGlobalExperimentSDK.A("enable_mtl_snap_shot"), "1")) {
                f75289d = Boolean.TRUE;
            } else {
                try {
                    JSONObject object = JSON.parseObject(aEGlobalExperimentSDK.A("ae_search_leaf_strategy"));
                    f75289d = Boolean.valueOf("1".equals(object != null ? object.getString("enable_mtl_snap_shot") : null));
                    Result.m197constructorimpl(l.f58020a);
                } catch (Throwable th2) {
                    Result.m197constructorimpl(g.a(th2));
                }
            }
        }
        return i.a(f75289d, Boolean.TRUE) && f75290e && ya.b.c();
    }

    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2001571322") ? ((Boolean) iSurgeon.surgeon$dispatch("-2001571322", new Object[]{this})).booleanValue() : d("enable_search_thread_optimize_fix", true);
    }

    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1070363484") ? ((Boolean) iSurgeon.surgeon$dispatch("1070363484", new Object[]{this})).booleanValue() : d("enable_history_fold", true);
    }

    public final boolean s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "582332014") ? ((Boolean) iSurgeon.surgeon$dispatch("582332014", new Object[]{this})).booleanValue() : d("enable_search_migrate", true);
    }

    public final boolean t(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-837237300")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-837237300", new Object[]{this, context})).booleanValue();
        }
        if (context == null) {
            return false;
        }
        try {
            if (!d("enable_talk_back", true)) {
                return false;
            }
            Object systemService = context.getSystemService("accessibility");
            AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            if (accessibilityManager == null) {
                return false;
            }
            boolean zIsEnabled = accessibilityManager.isEnabled();
            boolean zIsTouchExplorationEnabled = accessibilityManager.isTouchExplorationEnabled();
            if (zIsEnabled && zIsTouchExplorationEnabled) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final void u(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1211081775")) {
            iSurgeon.surgeon$dispatch("-1211081775", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            f75290e = z12;
        }
    }
}
