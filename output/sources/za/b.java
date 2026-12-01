package za;

import androidx.credentials.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nSearchPerfOrangeUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchPerfOrangeUtil.kt\ncom/alibaba/aliexpress/android/search/core/utils/orange/SearchPerfOrangeUtil\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,302:1\n215#2,2:303\n*S KotlinDebug\n*F\n+ 1 SearchPerfOrangeUtil.kt\ncom/alibaba/aliexpress/android/search/core/utils/orange/SearchPerfOrangeUtil\n*L\n117#1:303,2\n*E\n"})
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f75291a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f75292b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f75293c;

    public static void a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1644543966")) {
            iSurgeon.surgeon$dispatch("1644543966", new Object[]{str, map});
            return;
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(entry.getValue());
                LinkedHashMap linkedHashMap = f75292b;
                Object key = entry.getKey();
                i.e(key, "it.key");
                linkedHashMap.put(key, Boolean.valueOf(zEquals));
                ab0.b.c(com.aidc.immortal.a.f8351a, "ae_search_config_v2_").edit().putBoolean("ae_search_config_v2_" + ((String) entry.getKey()), zEquals).apply();
            }
        }
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1227303691") ? ((Boolean) iSurgeon.surgeon$dispatch("1227303691", new Object[]{this})).booleanValue() : d("enable_rcmd_floor_optimize", true);
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1003276197") ? ((Boolean) iSurgeon.surgeon$dispatch("-1003276197", new Object[]{this})).booleanValue() : d("enable_search_request_callback_optimize", true);
    }

    public final boolean d(@NotNull String str, boolean z12) {
        Map<String, String> mapC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1946376349")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1946376349", new Object[]{this, str, Boolean.valueOf(z12)})).booleanValue();
        }
        LinkedHashMap linkedHashMap = f75292b;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            i.c(obj);
            return ((Boolean) obj).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "330026602")) {
            mapC = (Map) iSurgeon2.surgeon$dispatch("330026602", new Object[]{this});
        } else if (f75293c) {
            mapC = null;
        } else {
            mapC = zg0.a.c("ae_search_config", new e());
            f75293c = true;
        }
        if (mapC != null) {
            boolean zEquals = mapC.get(str) != null ? MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(mapC.get(str)) : ab0.b.c(com.aidc.immortal.a.f8351a, "ae_search_config_v2_").getBoolean("ae_search_config_v2_".concat(str), z12);
            linkedHashMap.put(str, Boolean.valueOf(zEquals));
            return zEquals;
        }
        boolean z13 = ab0.b.c(com.aidc.immortal.a.f8351a, "ae_search_config_v2_").getBoolean("ae_search_config_v2_".concat(str), z12);
        linkedHashMap.put(str, Boolean.valueOf(z13));
        return z13;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "89298480") ? ((Boolean) iSurgeon.surgeon$dispatch("89298480", new Object[]{this})).booleanValue() : d("enable_search_apm_empty_optimize", true);
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "225300587")) {
            ((Boolean) iSurgeon.surgeon$dispatch("225300587", new Object[]{this})).getClass();
        } else {
            d("enable_category_render_optimize", true);
        }
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2122553641") ? ((Boolean) iSurgeon.surgeon$dispatch("-2122553641", new Object[]{this})).booleanValue() : d("enable_home_shading_point", true);
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1148040552") ? ((Boolean) iSurgeon.surgeon$dispatch("1148040552", new Object[]{this})).booleanValue() : d("enable_search_keyword_refer_optimize", true);
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1431837737") ? ((Boolean) iSurgeon.surgeon$dispatch("1431837737", new Object[]{this})).booleanValue() : d("enable_new_card_optimize", true);
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1840009615") ? ((Boolean) iSurgeon.surgeon$dispatch("1840009615", new Object[]{this})).booleanValue() : d("enable_open_ahe_optimize_render", true);
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "498157774") ? ((Boolean) iSurgeon.surgeon$dispatch("498157774", new Object[]{this})).booleanValue() : d("enable_qr_code_", true);
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1986790756") ? ((Boolean) iSurgeon.surgeon$dispatch("-1986790756", new Object[]{this})).booleanValue() : d("enable_rcmd_tab_error_show", true);
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "652652106") ? ((Boolean) iSurgeon.surgeon$dispatch("652652106", new Object[]{this})).booleanValue() : d("enable_rcmd_wind_vane", true);
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "942584557") ? ((Boolean) iSurgeon.surgeon$dispatch("942584557", new Object[]{this})).booleanValue() : d("enable_search_async_image_point", true);
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2126289410") ? ((Boolean) iSurgeon.surgeon$dispatch("-2126289410", new Object[]{this})).booleanValue() : d("enable_srp_async_render_optimize", false);
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1641744695") ? ((Boolean) iSurgeon.surgeon$dispatch("-1641744695", new Object[]{this})).booleanValue() : d("enable_search_stream_no_umi_optimize", true);
    }

    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "65782675") ? ((Boolean) iSurgeon.surgeon$dispatch("65782675", new Object[]{this})).booleanValue() : d("enable_url_decode_preserve_plus", true);
    }

    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-936951460") ? ((Boolean) iSurgeon.surgeon$dispatch("-936951460", new Object[]{this})).booleanValue() : d("enable_search_rcmd_sort_optimize", true);
    }
}
