package com.aliexpress.adc.dev.devtools.pannel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.f;
import com.aliexpress.adc.cache.upr.UprManager;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.module.placeorder.biz.data.GalaxyPlaceOrderRepositoryImpl;
import io.reactivex.internal.operators.observable.q;
import io.reactivex.internal.operators.observable.r;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uu1.l;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DevMockManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final DevMockManager a = new DevMockManager();
    public static boolean b;

    @Nullable
    public static ADCDevFragment.SettingConfigModel c;

    public static ADCDevFragment.SettingConfigModel a(DevMockManager$loadDevData$1 devMockManager$loadDevData$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1115025023")) {
            return (ADCDevFragment.SettingConfigModel) iSurgeon.surgeon$dispatch("1115025023", new Object[]{devMockManager$loadDevData$1, obj});
        }
        i.f(devMockManager$loadDevData$1, "$tmp0");
        return (ADCDevFragment.SettingConfigModel) devMockManager$loadDevData$1.invoke(obj);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void b(@Nullable JSONObject jSONObject, @NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "395706036")) {
            iSurgeon.surgeon$dispatch("395706036", new Object[]{this, str, Boolean.valueOf(z), jSONObject});
        }
        i.f(str, "key");
        boolean z2 = b;
        kq.a aVar = kq.a.a;
        if (z2 || str.equals("enable_reboot")) {
            if (str.equals("enable_reboot")) {
                b = z;
            }
            aVar.h(str, z);
        }
        switch (str.hashCode()) {
            case -2055304744:
                if (str.equals("disable_require_preload")) {
                    AdcConfigManager.a.o("enable_require_preload", !z);
                    break;
                }
                break;
            case -1617021301:
                if (str.equals("disable_adc_container")) {
                    AdcConfigManager.a.o("disable_adc", true);
                    break;
                }
                break;
            case -1437837970:
                if (str.equals("disable_prefetch")) {
                    AdcConfigManager.a.o("enable_data_prefetches_v2", !z);
                    break;
                }
                break;
            case -1435248985:
                if (str.equals("force_stream_ssr")) {
                    AdcConfigManager adcConfigManager = AdcConfigManager.a;
                    boolean z3 = !z;
                    adcConfigManager.o("streamssr_to_upr_switch", z3);
                    adcConfigManager.o("enable_auto_rewrite_ssr_to_upr", z3);
                    break;
                }
                break;
            case -1421953322:
                if (str.equals("force_stream_ssr_to_csr")) {
                    AdcConfigManager.a.o("streamssr_to_upr_switch", z);
                    break;
                }
                break;
            case -1394261151:
                if (str.equals("disable_offline_resource")) {
                    AdcConfigManager.a.o("enable_UPR_cache", !z);
                    break;
                }
                break;
            case -1259976458:
                if (str.equals("disable_css_preload")) {
                    AdcConfigManager.a.o("enable_css_preload", !z);
                    break;
                }
                break;
            case -1143334870:
                if (str.equals("disable_upr_preload")) {
                    AdcConfigManager.a.o("enable_UPR_preload", !z);
                    break;
                }
                break;
            case -1011280821:
                if (str.equals("disableDebug")) {
                    hr.b.a.a(!z);
                    break;
                }
                break;
            case -986239326:
                if (str.equals("disable_html")) {
                    AdcConfigManager.a.o("enable_ssr_prefetch_v2", !z);
                    break;
                }
                break;
            case -838375647:
                if (str.equals("imageGlidePrefetch")) {
                    vr.a.a.a(z);
                    break;
                }
                break;
            case -817365704:
                if (str.equals("useMtopForStreamSsr")) {
                    AdcConfigManager.a.o("use_mtop_for_stream_ssr", z);
                    break;
                }
                break;
            case -501967720:
                if (str.equals("force_snapshot")) {
                    aVar.k(z);
                    break;
                }
                break;
            case -433476915:
                if (str.equals("disable_all_cache") && z) {
                    AdcConfigManager.a.o("enable_UPR_cache", false);
                }
                break;
            case -222216607:
                if (str.equals("disable_async_bridge_callback")) {
                    AdcConfigManager.a.o("enable_js_callback", !z);
                    break;
                }
                break;
            case 319002213:
                if (str.equals("enable_force_debug_system_webview")) {
                    AdcConfigManager adcConfigManager2 = AdcConfigManager.a;
                    adcConfigManager2.o("enable_init_uc_webview_sync", z);
                    adcConfigManager2.o("enable_force_debug_system_webview", z);
                    break;
                }
                break;
            case 712549522:
                if (str.equals("disable_document")) {
                    aVar.i(z);
                    break;
                }
                break;
            case 1037187206:
                if (str.equals("force_pre_render")) {
                    com.aliexpress.adc.config.d dVar = com.aliexpress.adc.config.d.d;
                    dVar.p("enable_prerender", z);
                    dVar.p("enable_prerender_for_biz", z);
                    dVar.p("enable_home_tab_prerender", z);
                    break;
                }
                break;
            case 1446445826:
                if (str.equals("disable_webview_precreate")) {
                    AdcConfigManager.a.o("enable_webview_precreate", !z);
                    break;
                }
                break;
            case 1483501027:
                if (str.equals("disable_upr_cache")) {
                    AdcConfigManager.a.o("enable_UPR_cache", !z);
                    break;
                }
                break;
            case 1528367806:
                if (str.equals("force_ssr")) {
                    aVar.j(Boolean.valueOf(z));
                    break;
                }
                break;
            case 1725628998:
                if (str.equals("enable_all_adc")) {
                    AdcConfigManager adcConfigManager3 = AdcConfigManager.a;
                    adcConfigManager3.o("enable_deprecated_container_v3", !z);
                    adcConfigManager3.n();
                    adcConfigManager3.o("adc_convert_nav_enable", z);
                    adcConfigManager3.o("enable_old_half_screen_adapter_adc", z);
                    adcConfigManager3.o("kcb_verify_use_adc", z);
                    break;
                }
                break;
            case 1910625021:
                if (str.equals("enable_cache_cookie")) {
                    AdcConfigManager.a.o("enable_cache_cookie", z);
                    break;
                }
                break;
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2043225283")) {
            iSurgeon.surgeon$dispatch("-2043225283", new Object[]{this});
        } else {
            UprManager.a.i().b();
            f.a.b();
        }
    }

    @Nullable
    public final ADCDevFragment.SettingConfigModel d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "789081012") ? (ADCDevFragment.SettingConfigModel) iSurgeon.surgeon$dispatch("789081012", new Object[]{this}) : c;
    }

    @NotNull
    public final l<ADCDevFragment.SettingConfigModel> e() {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1532264364")) {
            return (l) iSurgeon.surgeon$dispatch("-1532264364", new Object[]{this});
        }
        q qVarF = l.f("adc_dev.json");
        final DevMockManager$loadDevData$1 devMockManager$loadDevData$1 = DevMockManager$loadDevData$1.INSTANCE;
        return new r(qVarF, new h() { // from class: com.aliexpress.adc.dev.devtools.pannel.d
            public final Object apply(Object obj) {
                switch (i) {
                    case 0:
                        return DevMockManager.a((DevMockManager$loadDevData$1) devMockManager$loadDevData$1, obj);
                    default:
                        return GalaxyPlaceOrderRepositoryImpl.r(devMockManager$loadDevData$1, obj);
                }
            }
        });
    }

    public final void f(@Nullable ADCDevFragment.SettingConfigModel settingConfigModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1794172044")) {
            iSurgeon.surgeon$dispatch("1794172044", new Object[]{this, settingConfigModel});
        } else {
            c = settingConfigModel;
        }
    }
}
