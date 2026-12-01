package c3;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.g;
import anet.channel.session.j;
import anet.channel.strategy.m;
import anet.channel.strategy.r;
import anet.channel.util.ALog;
import anetwork.channel.http.NetworkSdkSetting;
import com.taobao.orange.OrangeConfig;
import u3.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    public static String a(String... strArr) {
        try {
            return OrangeConfig.getInstance().getConfig(strArr[0], strArr[1], strArr[2]);
        } catch (Exception e10) {
            ALog.d("awcn.OrangeConfigImpl", "get config failed!", null, e10, new Object[0]);
            return null;
        }
    }

    public static String b(String str, String str2, String str3, Class cls) {
        try {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            String strA = a(str, str2, null);
            if (TextUtils.isEmpty(strA)) {
                ALog.f("awcn.OrangeConfigImpl", "updateOrangeConfig," + str2 + " is null, remove key", null, new Object[0]);
                editorEdit.remove(str3);
            } else {
                ALog.e("awcn.OrangeConfigImpl", "updateOrangeConfig," + str2 + ":" + strA, null, new Object[0]);
                if (cls.getName().equals(Boolean.class.getName())) {
                    editorEdit.putBoolean(str3, Boolean.valueOf(strA).booleanValue());
                } else {
                    editorEdit.putString(str3, strA);
                }
            }
            editorEdit.apply();
            return strA;
        } catch (Exception unused) {
            return null;
        }
    }

    public static void c(String str) {
        String str2;
        String str3;
        String str4;
        int i10;
        String str5;
        try {
            str2 = "network_phase_time_switch_key";
            try {
                m.a().d(Boolean.valueOf(a(str, "network_empty_scheme_https_switch", "true")).booleanValue());
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            str2 = "network_phase_time_switch_key";
        }
        try {
            String strA = a(str, "network_spdy_enable_switch", null);
            if (TextUtils.isEmpty(strA)) {
                str3 = "async_ab_data_enable";
                str4 = "network_addon_headers_enable";
            } else {
                Boolean boolValueOf = Boolean.valueOf(strA);
                boolean zBooleanValue = boolValueOf.booleanValue();
                boolean z10 = w3.b.f16707a;
                str3 = "async_ab_data_enable";
                str4 = "network_addon_headers_enable";
                try {
                    ALog.f("anet.NetworkConfigCenter", "[setSpdyEnabled]", null, "enable", boolValueOf);
                    w3.b.f16708b = zBooleanValue;
                } catch (Exception unused3) {
                }
            }
        } catch (Exception unused4) {
        }
        try {
            w3.b.n(Boolean.valueOf(a(str, "network_http_cache_switch", "true")).booleanValue());
        } catch (Exception unused5) {
        }
        try {
            String strA2 = a(str, "network_http_cache_flag", null);
            if (strA2 != null) {
                w3.b.h(Long.valueOf(strA2).longValue());
            }
        } catch (Exception unused6) {
        }
        try {
            anet.channel.b.s2(Boolean.valueOf(a(str, "network_https_sni_enable_switch", "true")).booleanValue());
        } catch (Exception unused7) {
        }
        try {
            String strA3 = a(str, "network_accs_session_bg_switch", null);
            if (!TextUtils.isEmpty(strA3)) {
                anet.channel.b.w1(Boolean.valueOf(strA3).booleanValue());
            }
        } catch (Exception unused8) {
        }
        try {
            w3.b.B(Integer.valueOf(a(str, "network_request_statistic_sample_rate", "10000")).intValue());
        } catch (Exception unused9) {
        }
        try {
            String strA4 = a(str, "network_request_forbidden_bg", null);
            if (!TextUtils.isEmpty(strA4)) {
                w3.b.g(Boolean.valueOf(strA4).booleanValue());
            }
        } catch (Exception unused10) {
        }
        try {
            w3.b.F(a(str, "network_url_white_list_bg", null));
        } catch (Exception unused11) {
        }
        try {
            String strA5 = a(str, "network_biz_white_list_bg", null);
            if (!TextUtils.isEmpty(strA5)) {
                w3.b.E(strA5);
            }
        } catch (Exception unused12) {
        }
        try {
            String strA6 = a(str, "network_amdc_preset_hosts", null);
            if (!TextUtils.isEmpty(strA6)) {
                w3.b.e(strA6);
            }
        } catch (Exception unused13) {
        }
        try {
            anet.channel.b.m2(Boolean.valueOf(a(str, "network_horse_race_switch", "true")).booleanValue());
        } catch (Exception unused14) {
        }
        try {
            anet.channel.b.r3(Boolean.valueOf(a(str, "tnet_enable_header_cache", "true")).booleanValue());
        } catch (Exception unused15) {
        }
        try {
            String strA7 = a(str, "network_http3_enable_switch", "true");
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (TextUtils.isEmpty(strA7)) {
                editorEdit.remove("HTTP3_ENABLE");
                editorEdit.apply();
            } else {
                boolean zBooleanValue2 = Boolean.valueOf(strA7).booleanValue();
                editorEdit.putBoolean("HTTP3_ENABLE", zBooleanValue2);
                editorEdit.apply();
                anet.channel.b.o2(zBooleanValue2);
            }
        } catch (Exception unused16) {
        }
        try {
            w3.b.C(Boolean.valueOf(a(str, "network_response_buffer_switch", "true")).booleanValue());
        } catch (Exception unused17) {
        }
        try {
            String strA8 = a(str, "network_get_session_async_switch", null);
            if (!TextUtils.isEmpty(strA8)) {
                boolean zBooleanValue3 = Boolean.valueOf(strA8).booleanValue();
                SharedPreferences.Editor editorEdit2 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
                editorEdit2.putBoolean("SESSION_ASYNC_OPTIMIZE", zBooleanValue3);
                editorEdit2.apply();
            }
        } catch (Exception unused18) {
        }
        try {
            String strA9 = a(str, "network_bg_forbid_request_threshold", null);
            if (!TextUtils.isEmpty(strA9)) {
                int iIntValue = Integer.valueOf(strA9).intValue();
                if (iIntValue < 0) {
                    iIntValue = 0;
                }
                w3.b.f(iIntValue);
            }
        } catch (Exception unused19) {
        }
        try {
            String strA10 = a(str, "network_normal_thread_pool_executor_size", null);
            if (!TextUtils.isEmpty(strA10)) {
                t3.b.b(Integer.valueOf(strA10).intValue());
            }
        } catch (Exception unused20) {
        }
        try {
            String strA11 = a(str, "network_idle_session_close_switch", null);
            if (!TextUtils.isEmpty(strA11)) {
                anet.channel.b.t2(Boolean.valueOf(strA11).booleanValue());
            }
        } catch (Exception unused21) {
        }
        try {
            String strA12 = a(str, "network_monitor_requests", null);
            if (!TextUtils.isEmpty(strA12)) {
                w3.b.r(strA12);
            }
        } catch (Exception unused22) {
        }
        try {
            String strA13 = a(str, "network_biz_monitor_requests", null);
            if (!TextUtils.isEmpty(strA13)) {
                w3.b.q(strA13);
            }
        } catch (Exception unused23) {
        }
        try {
            if (u3.a.k()) {
                SharedPreferences.Editor editorEdit3 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
                String strA14 = a(str, "network_preset_session", null);
                if (TextUtils.isEmpty(strA14)) {
                    String str6 = anet.channel.b.f3803w0;
                    if (!TextUtils.isEmpty(str6)) {
                        ALog.f("awcn.OrangeConfigImpl", "本地兜底长连策略.", null, "network_preset_session", str6);
                        anet.channel.b.u1(str6);
                    }
                } else {
                    ALog.f("awcn.OrangeConfigImpl", "orange兜底长连策略.", null, "network_preset_session", strA14);
                    anet.channel.b.u1(strA14);
                    editorEdit3.putString("network_preset_session", strA14).apply();
                }
            }
        } catch (Exception unused24) {
        }
        try {
            String strA15 = a(str, "network_ipv6_blacklist_switch", null);
            if (!TextUtils.isEmpty(strA15)) {
                anet.channel.b.v2(Boolean.valueOf(strA15).booleanValue());
            }
        } catch (Exception unused25) {
        }
        try {
            String strA16 = a(str, "network_ipv6_blacklist_ttl", null);
            if (!TextUtils.isEmpty(strA16)) {
                anet.channel.b.w2(Long.valueOf(strA16).longValue());
            }
        } catch (Exception unused26) {
        }
        try {
            String strA17 = a(str, "network_url_degrade_list", null);
            if (!TextUtils.isEmpty(strA17)) {
                w3.b.j(strA17);
            }
        } catch (Exception unused27) {
        }
        try {
            String strA18 = a(str, "network_delay_retry_request_no_network", null);
            if (!TextUtils.isEmpty(strA18)) {
                w3.b.A(Boolean.valueOf(strA18).booleanValue());
            }
        } catch (Exception unused28) {
        }
        try {
            String strA19 = a(str, "network_bind_service_optimize", null);
            if (!TextUtils.isEmpty(strA19)) {
                boolean zBooleanValue4 = Boolean.valueOf(strA19).booleanValue();
                SharedPreferences.Editor editorEdit4 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
                editorEdit4.putBoolean("SERVICE_OPTIMIZE", zBooleanValue4);
                editorEdit4.apply();
            }
        } catch (Exception unused29) {
        }
        try {
            String strA20 = a(str, "network_forbid_next_launch_optimize", null);
            if (!TextUtils.isEmpty(strA20)) {
                boolean zBooleanValue5 = Boolean.valueOf(strA20).booleanValue();
                SharedPreferences.Editor editorEdit5 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
                editorEdit5.putBoolean("NEXT_LAUNCH_FORBID", zBooleanValue5);
                editorEdit5.apply();
            }
        } catch (Exception unused30) {
        }
        try {
            String strA21 = a(str, "network_detect_enable_switch", null);
            if (!TextUtils.isEmpty(strA21)) {
                anet.channel.b.N2(Boolean.valueOf(strA21).booleanValue());
            }
        } catch (Exception unused31) {
        }
        try {
            String strA22 = a(str, "network_ipv6_global_enable_swtich", null);
            if (!TextUtils.isEmpty(strA22)) {
                anet.channel.b.y2(Boolean.valueOf(strA22).booleanValue());
            }
        } catch (Exception unused32) {
        }
        try {
            String strA23 = a(str, "network_xquic_cong_control", null);
            if (!TextUtils.isEmpty(strA23)) {
                anet.channel.b.v3(Integer.valueOf(strA23).intValue());
            }
        } catch (Exception unused33) {
        }
        try {
            String strB = b(str, "network_http3_detect_valid_time", "network_http3_detect_valid_time", String.class);
            if (!TextUtils.isEmpty(strB)) {
                k3.a.i(Long.valueOf(strB).longValue());
            }
        } catch (Exception unused34) {
        }
        try {
            String strB2 = b(str, "network_strategy_valid_time", "network_strategy_valid_time", String.class);
            if (!TextUtils.isEmpty(strB2)) {
                r.k(Long.parseLong(strB2));
            }
        } catch (Exception unused35) {
        }
        try {
            String strA24 = a(str, "network_cookie_header_redundant_fix", null);
            if (!TextUtils.isEmpty(strA24)) {
                anet.channel.b.R1(Boolean.valueOf(strA24).booleanValue());
            }
        } catch (Exception unused36) {
        }
        try {
            String strA25 = a(str, "network_channel_local_instance_enable_switch", null);
            if (!TextUtils.isEmpty(strA25)) {
                w3.b.i(Boolean.valueOf(strA25).booleanValue());
            }
        } catch (Exception unused37) {
        }
        try {
            String strA26 = a(str, "network_widget_local_instance_enable_switch", null);
            if (!TextUtils.isEmpty(strA26)) {
                w3.b.D(Boolean.valueOf(strA26).booleanValue());
            }
        } catch (Exception unused38) {
        }
        try {
            String strA27 = a(str, "network_allow_spdy_when_bind_service_failed", null);
            if (!TextUtils.isEmpty(strA27)) {
                w3.b.d(Boolean.valueOf(strA27).booleanValue());
            }
        } catch (Exception unused39) {
        }
        try {
            String strA28 = a(str, "network_send_connect_info_by_service", null);
            if (!TextUtils.isEmpty(strA28)) {
                anet.channel.b.d3(Boolean.valueOf(strA28).booleanValue());
            }
        } catch (Exception unused40) {
        }
        try {
            String strA29 = a(str, "network_http_dns_notify_white_list", null);
            if (!TextUtils.isEmpty(strA29)) {
                anet.channel.b.r2(strA29);
            }
        } catch (Exception unused41) {
        }
        try {
            String strA30 = a(str, "network_long_request_monitor_enable_switch", null);
            if (!TextUtils.isEmpty(strA30)) {
                w3.b.o(Boolean.valueOf(strA30).booleanValue());
            }
        } catch (Exception unused42) {
        }
        try {
            String strA31 = a(str, "network_ipv6_rate_optimize_enable_switch", null);
            SharedPreferences.Editor editorEdit6 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            if (TextUtils.isEmpty(strA31)) {
                editorEdit6.remove("IPV6_RATE_OPTIMIZE_EANBLE");
            } else {
                boolean zBooleanValue6 = Boolean.valueOf(strA31).booleanValue();
                anet.channel.b.A2(zBooleanValue6);
                editorEdit6.putBoolean("IPV6_RATE_OPTIMIZE_EANBLE", zBooleanValue6);
            }
            editorEdit6.apply();
        } catch (Exception unused43) {
        }
        try {
            String strA32 = a(str, "network_allow_add_ab_header_in_mtop", null);
            if (!TextUtils.isEmpty(strA32)) {
                w3.b.b(Boolean.valueOf(strA32).booleanValue());
            }
        } catch (Exception unused44) {
        }
        try {
            String strA33 = a(str, "network_decompress_switch", null);
            if (!TextUtils.isEmpty(strA33)) {
                anet.channel.b.S1(Boolean.valueOf(strA33).booleanValue());
            }
        } catch (Exception unused45) {
        }
        try {
            String strA34 = a(str, "network_ipv6_only_enable_switch", null);
            if (!TextUtils.isEmpty(strA34)) {
                anet.channel.b.z2(Boolean.valueOf(strA34).booleanValue());
            }
        } catch (Exception unused46) {
        }
        try {
            String strA35 = a(str, "network_allow_convert_ipv4_to_ipv6_enable_switch", null);
            if (!TextUtils.isEmpty(strA35)) {
                anet.channel.b.C2(Boolean.valueOf(strA35).booleanValue());
            }
        } catch (Exception unused47) {
        }
        try {
            String strA36 = a(str, "network_strategy_new_unique_id_enable_switch", null);
            if (!TextUtils.isEmpty(strA36)) {
                anet.channel.b.n3(Boolean.valueOf(strA36).booleanValue());
            }
        } catch (Exception unused48) {
        }
        try {
            SharedPreferences.Editor editorEdit7 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            String strA37 = a(str, "network_multi_path_trigger_time", null);
            if (TextUtils.isEmpty(strA37)) {
                editorEdit7.remove("MULTI_PATH_TRIGGER_TIME").apply();
            } else {
                long jLongValue = Long.valueOf(strA37).longValue();
                w3.b.u(jLongValue);
                editorEdit7.putLong("MULTI_PATH_TRIGGER_TIME", jLongValue).apply();
            }
        } catch (Exception unused49) {
        }
        try {
            SharedPreferences.Editor editorEdit8 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            String strA38 = a(str, "network_multi_path_biz_white_list", null);
            if (TextUtils.isEmpty(strA38)) {
                editorEdit8.remove("MULTI_PATH_WHITE_BIZ").apply();
            } else {
                w3.b.w(strA38);
                editorEdit8.putString("MULTI_PATH_WHITE_BIZ", strA38).apply();
            }
        } catch (Exception unused50) {
        }
        try {
            SharedPreferences.Editor editorEdit9 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            String strA39 = a(str, "network_multi_path_url_white_list", null);
            if (TextUtils.isEmpty(strA39)) {
                editorEdit9.remove("MULTI_PATH_WHITE_URL").apply();
            } else {
                w3.b.x(strA39);
                editorEdit9.putString("MULTI_PATH_WHITE_URL", strA39).apply();
            }
        } catch (Exception unused51) {
        }
        try {
            SharedPreferences.Editor editorEdit10 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            String strA40 = a(str, "network_multi_path_ab_white_list", null);
            if (TextUtils.isEmpty(strA40)) {
                editorEdit10.remove("MULTI_PATH_WHITE_AB").apply();
            } else {
                w3.b.s(strA40);
                editorEdit10.putString("MULTI_PATH_WHITE_AB", strA40).apply();
            }
        } catch (Exception unused52) {
        }
        try {
            SharedPreferences.Editor editorEdit11 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            String strA41 = a(str, "network_multi_path_monitor_enable_switch", null);
            if (TextUtils.isEmpty(strA41)) {
                editorEdit11.remove("multi_path_monitor").apply();
            } else {
                boolean zBooleanValue7 = Boolean.valueOf(strA41).booleanValue();
                anet.channel.b.K2(zBooleanValue7);
                editorEdit11.putBoolean("multi_path_monitor", zBooleanValue7).apply();
            }
        } catch (Exception unused53) {
        }
        try {
            SharedPreferences.Editor editorEdit12 = p.a(g.d()).edit();
            String strA42 = a(str, "network_multi_path_harmony_white_list", null);
            if (TextUtils.isEmpty(strA42)) {
                editorEdit12.remove("multi_path_harmony_white_list").apply();
            } else {
                anet.channel.b.l2(strA42);
                editorEdit12.putString("multi_path_harmony_white_list", strA42).apply();
            }
        } catch (Exception unused54) {
        }
        try {
            String strA43 = a(str, "network_multi_path_user_toast_text", null);
            if (!TextUtils.isEmpty(strA43)) {
                w3.b.v(strA43);
            }
        } catch (Exception unused55) {
        }
        try {
            String strA44 = a(str, "network_multi_path_toast_tire_time", null);
            if (!TextUtils.isEmpty(strA44)) {
                int i11 = Integer.parseInt(strA44);
                if (i11 < 0) {
                    boolean z11 = w3.b.f16707a;
                } else {
                    w3.b.F = i11;
                }
            }
        } catch (Exception unused56) {
        }
        try {
            String strA45 = a(str, "network_http3_black_list_switch", null);
            SharedPreferences.Editor editorEdit13 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (TextUtils.isEmpty(strA45)) {
                editorEdit13.remove("network_http3_black_list");
                editorEdit13.apply();
            } else {
                anet.channel.b.n2(strA45);
                editorEdit13.putString("network_http3_black_list", strA45);
                editorEdit13.apply();
            }
        } catch (Exception unused57) {
        }
        try {
            String strA46 = a(str, "network_http3_white_list_switch", null);
            if (!TextUtils.isEmpty(strA46)) {
                anet.channel.b.p2(strA46);
            }
        } catch (Exception unused58) {
        }
        try {
            String strA47 = a(str, "network_diagnosis_enable", null);
            if (!TextUtils.isEmpty(strA47)) {
                w3.b.z(Boolean.valueOf(strA47).booleanValue());
            }
        } catch (Exception unused59) {
        }
        try {
            String strA48 = a(str, "network_exception_detect_url", null);
            if (!TextUtils.isEmpty(strA48)) {
                anet.channel.b.e2(strA48);
            }
        } catch (Exception unused60) {
        }
        try {
            String strA49 = a(str, "network_http_detect_white_list", null);
            if (!TextUtils.isEmpty(strA49)) {
                anet.channel.b.q2(strA49);
            }
        } catch (Exception unused61) {
        }
        try {
            String strA50 = a(str, "network_detect_center_enable_switch", null);
            SharedPreferences.Editor editorEdit14 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            if (TextUtils.isEmpty(strA50)) {
                editorEdit14.remove("DETECT_CENTER_ENABLE");
            } else {
                boolean zBooleanValue8 = Boolean.valueOf(strA50).booleanValue();
                editorEdit14.putBoolean("DETECT_CENTER_ENABLE", zBooleanValue8);
                anet.channel.b.U1(zBooleanValue8);
            }
            editorEdit14.apply();
        } catch (Exception unused62) {
        }
        try {
            String strA51 = a(str, "network_complex_connect_enable_switch", null);
            if (!TextUtils.isEmpty(strA51)) {
                anet.channel.b.N1(Boolean.valueOf(strA51).booleanValue());
            }
        } catch (Exception unused63) {
        }
        try {
            String strA52 = a(str, "network_complex_connect_white_list", null);
            if (!TextUtils.isEmpty(strA52)) {
                anet.channel.b.O1(strA52);
            }
        } catch (Exception unused64) {
        }
        try {
            String strA53 = a(str, "network_delay_complex_connect", null);
            if (!TextUtils.isEmpty(strA53)) {
                anet.channel.b.M1(Long.valueOf(strA53).longValue());
            }
        } catch (Exception unused65) {
        }
        try {
            String strA54 = a(str, "network_fast_degrade_white_list", null);
            if (!TextUtils.isEmpty(strA54)) {
                w3.b.c(strA54);
            }
        } catch (Exception unused66) {
        }
        try {
            String strA55 = a(str, "network_ipv6_detect_enable_switch", null);
            SharedPreferences.Editor editorEdit15 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            if (TextUtils.isEmpty(strA55)) {
                editorEdit15.remove("network_ipv6_detect");
            } else {
                boolean zBooleanValue9 = Boolean.valueOf(strA55).booleanValue();
                anet.channel.b.x2(zBooleanValue9);
                editorEdit15.putBoolean("network_ipv6_detect", zBooleanValue9);
            }
            editorEdit15.apply();
        } catch (Exception unused67) {
        }
        try {
            String strA56 = a(str, "network_ip_sort_enable_switch", null);
            if (!TextUtils.isEmpty(strA56)) {
                anet.channel.b.u2(Boolean.valueOf(strA56).booleanValue());
            }
        } catch (Exception unused68) {
        }
        try {
            String strA57 = a(str, "network_mtu_detect_enable_switch", null);
            if (!TextUtils.isEmpty(strA57)) {
                anet.channel.b.J2(Boolean.valueOf(strA57).booleanValue());
            }
        } catch (Exception unused69) {
        }
        try {
            String strA58 = a(str, "network_ipv6_rectification_enable_switch", null);
            SharedPreferences.Editor editorEdit16 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            if (TextUtils.isEmpty(strA58)) {
                editorEdit16.remove("network_ipv6_rectification");
            } else {
                boolean zBooleanValue10 = Boolean.valueOf(strA58).booleanValue();
                anet.channel.b.B2(zBooleanValue10);
                editorEdit16.putBoolean("network_ipv6_rectification", zBooleanValue10);
            }
            editorEdit16.apply();
        } catch (Exception unused70) {
        }
        try {
            String strA59 = a(str, "network_tunnel_enable_switch", null);
            SharedPreferences.Editor editorEdit17 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            if (TextUtils.isEmpty(strA59)) {
                editorEdit17.remove("network_tunnel_enable");
            } else {
                boolean zBooleanValue11 = Boolean.valueOf(strA59).booleanValue();
                anet.channel.b.s3(zBooleanValue11);
                editorEdit17.putBoolean("network_tunnel_enable", zBooleanValue11);
            }
            editorEdit17.apply();
        } catch (Exception unused71) {
        }
        try {
            SharedPreferences.Editor editorEdit18 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            String strA60 = a(str, "network_okhttp_host_white_list", null);
            if (TextUtils.isEmpty(strA60)) {
                editorEdit18.remove("network_okhttp_white_list").apply();
            } else {
                anet.channel.b.R2(strA60);
                editorEdit18.putString("network_okhttp_white_list", strA60).apply();
            }
        } catch (Exception unused72) {
        }
        try {
            SharedPreferences.Editor editorEdit19 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            String strA61 = a(str, "network_okhttp_pre_build_list", null);
            if (TextUtils.isEmpty(strA61)) {
                editorEdit19.remove("network_okhttp_pre_build_list").apply();
            } else {
                anet.channel.b.S2(strA61);
                editorEdit19.putString("network_okhttp_pre_build_list", strA61).apply();
            }
        } catch (Exception unused73) {
        }
        try {
            String strA62 = a(str, "network_rtt_detector_enable_switch", null);
            if (!TextUtils.isEmpty(strA62)) {
                anet.channel.b.Z2(Boolean.valueOf(strA62).booleanValue());
            }
        } catch (Exception unused74) {
        }
        try {
            String strA63 = a(str, "network_falco_id_enable_switch", null);
            if (!TextUtils.isEmpty(strA63)) {
                w3.b.k(Boolean.valueOf(strA63).booleanValue());
            }
        } catch (Exception unused75) {
        }
        try {
            String strA64 = a(str, "network_analysis_monitor_switch", null);
            if (!TextUtils.isEmpty(strA64)) {
                w3.b.y(Boolean.valueOf(strA64).booleanValue());
            }
        } catch (Exception unused76) {
        }
        try {
            SharedPreferences.Editor editorEdit20 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            String strA65 = a(str, "network_falco_id_white_list", null);
            if (TextUtils.isEmpty(strA65)) {
                editorEdit20.remove("network_falco_id_white_list").apply();
            } else {
                w3.b.l(strA65);
                editorEdit20.putString("network_falco_id_white_list", strA65).apply();
            }
        } catch (Exception unused77) {
        }
        try {
            String strA66 = a(str, "network_session_wait_time", null);
            if (!TextUtils.isEmpty(strA66)) {
                w3.b.G = Integer.valueOf(strA66).intValue();
                SharedPreferences.Editor editorEdit21 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
                editorEdit21.putInt("network_session_wait_time", w3.b.G);
                editorEdit21.apply();
            }
        } catch (Exception unused78) {
        }
        try {
            String strA67 = a(str, "network_socket_boost_host_list", null);
            if (!TextUtils.isEmpty(strA67)) {
                anet.channel.b.h3(strA67);
            }
        } catch (Exception unused79) {
        }
        try {
            SharedPreferences.Editor editorEdit22 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            String strA68 = a(str, "network_http_cache_config", null);
            if (TextUtils.isEmpty(strA68)) {
                editorEdit22.remove("network_http_cache_config").apply();
            } else {
                w3.b.m(strA68);
                editorEdit22.putString("network_http_cache_config", strA68).apply();
            }
        } catch (Exception unused80) {
        }
        try {
            String strA69 = a(str, "network_mpquic_enable_switch", null);
            if (!TextUtils.isEmpty(strA69)) {
                anet.channel.b.H2(Boolean.valueOf(strA69).booleanValue());
            }
        } catch (Exception unused81) {
        }
        try {
            SharedPreferences.Editor editorEdit23 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            String strA70 = a(str, "network_okhttp_enable", null);
            if (TextUtils.isEmpty(strA70)) {
                editorEdit23.remove("network_okhttp_enable");
            } else {
                boolean zBooleanValue12 = Boolean.valueOf(strA70).booleanValue();
                anet.channel.b.Q2(zBooleanValue12);
                editorEdit23.putBoolean("network_okhttp_enable", zBooleanValue12);
            }
            editorEdit23.apply();
        } catch (Exception unused82) {
        }
        String strB3 = b(str, "req_fast_timeout_opt", "req_fast_timeout_opt", Boolean.class);
        if (strB3 != null) {
            anet.channel.b.c3(Boolean.parseBoolean(strB3));
        }
        String strB4 = b(str, "req_fast_timeout_opt_configs", "req_fast_timeout_opt_configs", String.class);
        if (strB4 != null) {
            anet.channel.b.b3(strB4);
        }
        String strB5 = b(str, "amdc_net_detect_switch", "amdc_net_detect_switch", Boolean.class);
        if (strB5 != null) {
            anet.channel.b.L2(Boolean.parseBoolean(strB5));
        }
        String strB6 = b(str, "h3_detect_opt_v2", "h3_detect_opt_v2", Boolean.class);
        if (strB6 != null) {
            i10 = 0;
            str5 = null;
            ALog.f("awcn.OrangeConfigImpl", "h3探测优化开关 isH3DetectOptv2: ".concat(strB6), null, new Object[0]);
            anet.channel.b.i2(Boolean.parseBoolean(strB6));
        } else {
            i10 = 0;
            str5 = null;
        }
        String strB7 = b(str, "h3_heartbeat_opt", "h3_heartbeat_opt", Boolean.class);
        if (strB7 != null) {
            ALog.f("awcn.OrangeConfigImpl", "h3心跳优化开关 isH3HeartbeatOpt: ".concat(strB7), str5, new Object[i10]);
            anet.channel.b.j2(Boolean.parseBoolean(strB7));
        }
        String strB8 = b(str, "h3_ip_sort_opt", "h3_ip_sort_opt", Boolean.class);
        if (strB8 != null) {
            ALog.f("awcn.OrangeConfigImpl", "h3Ip排序优化开关 isH3IpSortOpt: ".concat(strB8), str5, new Object[i10]);
            anet.channel.b.k2(Boolean.parseBoolean(strB8));
        }
        String strB9 = b(str, "spdy_session_reuse_opt", "spdy_session_reuse_opt", Boolean.class);
        if (strB9 != null) {
            ALog.f("awcn.OrangeConfigImpl", "spdySession复用开关 isSpdySessionReuseOpt: ".concat(strB9), str5, new Object[i10]);
            anet.channel.b.j3(Boolean.parseBoolean(strB9));
        }
        String strB10 = b(str, "amdc_net_detect_sort_switch", "amdc_net_detect_sort_switch", Boolean.class);
        if (strB10 != null) {
            anet.channel.b.M2(Boolean.parseBoolean(strB10));
        }
        String strB11 = b(str, "amdc_v7_switch2", "amdc_v7_switch2", Boolean.class);
        if (strB11 != null) {
            anet.channel.b.G1(Boolean.parseBoolean(strB11));
        }
        String strB12 = b(str, "okhttp_sdk_enable", "okhttp_sdk_enable", Boolean.class);
        if (strB12 != null) {
            anet.channel.b.P2(Boolean.parseBoolean(strB12));
        }
        String strB13 = b(str, "union_host_path_enable", "union_host_path_enable", Boolean.class);
        if (strB13 != null) {
            anet.channel.b.t3(Boolean.parseBoolean(strB13));
        }
        String str7 = str4;
        String strB14 = b(str, str7, str7, Boolean.class);
        if (strB14 != null) {
            anet.channel.b.x1(Boolean.parseBoolean(strB14));
        }
        String str8 = str3;
        String strB15 = b(str, str8, str8, Boolean.class);
        if (strB15 != null) {
            anet.channel.b.I1(Boolean.parseBoolean(strB15));
        }
        String str9 = str2;
        String strB16 = b(str, str9, str9, Boolean.class);
        if (strB16 != null) {
            anet.channel.b.O2(Boolean.parseBoolean(strB16));
        }
        String strB17 = b(str, "network_phase_time_header_key", "network_phase_time_header_key", String.class);
        if (strB17 != null) {
            anet.channel.b.U2(strB17);
        }
        try {
            String strA71 = a(str, "network_eagain_enable_switch", null);
            if (!TextUtils.isEmpty(strA71)) {
                anet.channel.b.W1(Boolean.valueOf(strA71).booleanValue());
            }
        } catch (Exception unused83) {
        }
        try {
            SharedPreferences.Editor editorEdit24 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            String strA72 = a(str, "network_h2_cdn_enable", null);
            if (TextUtils.isEmpty(strA72)) {
                editorEdit24.remove("network_h2_cdn_enable");
            } else {
                boolean zBooleanValue13 = Boolean.valueOf(strA72).booleanValue();
                ALog.e("awcn.OrangeConfigImpl", "updateOrangeConfig,network_h2_cdn_enable:" + strA72, null, new Object[0]);
                anet.channel.b.g2(zBooleanValue13);
                editorEdit24.putBoolean("network_h2_cdn_enable", zBooleanValue13);
            }
            editorEdit24.apply();
        } catch (Exception unused84) {
        }
        try {
            SharedPreferences.Editor editorEdit25 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            String strA73 = a(str, "network_h2_cdn_use_tnet_h2s", null);
            if (TextUtils.isEmpty(strA73)) {
                editorEdit25.remove("network_h2_cdn_use_tnet_h2s");
            } else {
                boolean zBooleanValue14 = Boolean.valueOf(strA73).booleanValue();
                ALog.e("awcn.OrangeConfigImpl", "updateOrangeConfig, network_h2_cdn_use_tnet_h2s:" + strA73, null, new Object[0]);
                anet.channel.b.h2(zBooleanValue14);
                editorEdit25.putBoolean("network_h2_cdn_use_tnet_h2s", zBooleanValue14);
            }
            editorEdit25.apply();
        } catch (Exception unused85) {
        }
        String strB18 = b(str, "network_detect_sorted_key", "network_detect_sorted_key", Boolean.class);
        if (strB18 != null) {
            anet.channel.b.T2(Boolean.parseBoolean(strB18));
        }
        String strB19 = b(str, "network_conn_fail_opt2", "network_conn_fail_opt2", Boolean.class);
        if (strB19 != null) {
            anet.channel.b.Q1(Boolean.parseBoolean(strB19));
        }
        String strB20 = b(str, "network_conn_fail_opt_code_list", "network_conn_fail_opt_code_list", String.class);
        if (strB20 != null) {
            anet.channel.b.P1(strB20);
        }
        String strB21 = b(str, "amdc_request_cnt_opt", "amdc_request_cnt_opt", Boolean.class);
        if (strB21 != null) {
            anet.channel.b.C1(Boolean.parseBoolean(strB21));
        }
        String strB22 = b(str, "network_preset_ip_enable", "network_preset_ip_enable", Boolean.class);
        if (strB22 != null) {
            anet.channel.b.V2(Boolean.parseBoolean(strB22));
        }
        String strB23 = b(str, "network_cname_default_enable", "network_cname_opt_enable", Boolean.class);
        if (strB23 != null) {
            anet.channel.b.L1(Boolean.parseBoolean(strB23));
        }
        String strB24 = b(str, "network_vpn_opt_enable", "network_vpn_opt_enable", Boolean.class);
        if (strB24 != null) {
            anet.channel.b.u3(Boolean.parseBoolean(strB24));
        }
        String strB25 = b(str, "network_longlink_retry_opt", "network_longlink_retry_opt", Boolean.class);
        if (strB25 != null) {
            anet.channel.b.G2(Boolean.parseBoolean(strB25));
        }
        String strB26 = b(str, "network_session_info_opt", "network_session_info_opt", Boolean.class);
        if (strB26 != null) {
            anet.channel.b.f3(Boolean.parseBoolean(strB26));
        }
        String strB27 = b(str, "network_longlink_retry_blacklist", "network_longlink_retry_blacklist", String.class);
        if (strB27 != null) {
            anet.channel.b.F2(strB27);
        }
        String strB28 = b(str, "detect_enable_tnet_detect", "detect_enable_tnet_detect", Boolean.class);
        if (strB28 != null) {
            anet.channel.b.d2(Boolean.parseBoolean(strB28));
        }
        String strB29 = b(str, "enable_race_session", "enable_race_session", Boolean.class);
        if (strB29 != null) {
            anet.channel.b.b2(Boolean.parseBoolean(strB29));
        }
        String strB30 = b(str, "enable_race_2nd_session_major", "enable_race_2nd_session_major", Boolean.class);
        if (strB30 != null) {
            anet.channel.b.a2(Boolean.parseBoolean(strB30));
        }
        String strB31 = b(str, "race_session_config", "race_session_config", String.class);
        if (strB31 != null) {
            j.m(strB31);
        }
        String strB32 = b(str, "network_cname_cdn_change", "network_cname_cdn_change", Boolean.class);
        if (strB32 != null) {
            anet.channel.b.X1(Boolean.parseBoolean(strB32));
        }
        String strB33 = b(str, "network_deprecated_session_close", "network_deprecated_session_close", Boolean.class);
        if (strB33 != null) {
            anet.channel.b.Y1(Boolean.parseBoolean(strB33));
        }
        String strB34 = b(str, "network_enable_request_priority", "network_enable_request_priority", Boolean.class);
        if (strB34 != null) {
            anet.channel.b.c2(Boolean.parseBoolean(strB34));
        }
        String strB35 = b(str, "network_allow_net_full_low_latency_enable", "network_allow_net_full_low_latency_enable", Boolean.class);
        if (strB35 != null) {
            anet.channel.b.z1(Boolean.parseBoolean(strB35));
        }
        String strB36 = b(str, "network_low_latency_url_white_list_key", "network_low_latency_url_white_list_key", String.class);
        if (strB36 != null) {
            anet.channel.b.y1(strB36);
        }
        String strB37 = b(str, "network_amdc_use_okhttp2", "network_amdc_use_okhttp2", Boolean.class);
        if (strB37 != null) {
            anet.channel.b.F1(Boolean.parseBoolean(strB37));
        }
        String strB38 = b(str, "network_app_init_amdc2", "network_app_init_amdc2", Boolean.class);
        if (strB38 != null) {
            anet.channel.b.H1(Boolean.parseBoolean(strB38));
        }
        String strB39 = b(str, "network_standby_session_enable", "network_standby_session_enable", Boolean.class);
        if (strB39 != null) {
            anet.channel.b.l3(Boolean.parseBoolean(strB39));
        }
        String strB40 = b(str, "network_standby_session_req_enable", "network_standby_session_req_enable", Boolean.class);
        if (strB40 != null) {
            anet.channel.b.m3(Boolean.parseBoolean(strB40));
        }
        String strB41 = b(str, "network_standby_session_config", "network_standby_session_config", String.class);
        if (strB41 != null) {
            anet.channel.b.k3(strB41);
        }
        String strB42 = b(str, "network_disable_vpn_h3", "network_disable_vpn_h3", Boolean.class);
        if (strB42 != null) {
            anet.channel.b.d(Boolean.parseBoolean(strB42));
        }
        String strB43 = b(str, "network_detect_executor_opt", "network_detect_executor_opt", Boolean.class);
        if (strB43 != null) {
            anet.channel.b.V1(Boolean.parseBoolean(strB43));
        }
        String strB44 = b(str, "network_session_error_close", "network_session_error_close", Boolean.class);
        if (strB44 != null) {
            anet.channel.b.e3(Boolean.parseBoolean(strB44));
        }
        String strB45 = b(str, "network_local_strategy_trans_opt", "network_local_strategy_trans_opt", Boolean.class);
        if (strB45 != null) {
            anet.channel.b.E2(Boolean.parseBoolean(strB45));
        }
        String strB46 = b(str, "network_strategy_orange_version_fetch", "network_strategy_orange_version_fetch", Boolean.class);
        if (strB46 != null) {
            anet.channel.b.o3(Boolean.parseBoolean(strB46));
        }
        String strB47 = b(str, "network_service_channel_process_opt", "network_service_channel_process_opt", Boolean.class);
        if (strB47 != null) {
            anet.channel.b.K1(Boolean.parseBoolean(strB47));
        }
        String strB48 = b(str, "network_amdc_first_req_merge_opt", "network_amdc_first_req_merge_opt", Boolean.class);
        if (strB48 != null) {
            anet.channel.b.A1(Boolean.parseBoolean(strB48));
        }
        String strB49 = b(str, "network_probe_connectivity_enable", "network_probe_connectivity_enable", Boolean.class);
        if (strB49 != null) {
            anet.channel.b.Y2(Boolean.parseBoolean(strB49));
        }
        try {
            SharedPreferences.Editor editorEdit26 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            String strA74 = a(str, "network_probe_conn_host_white_list", null);
            if (TextUtils.isEmpty(strA74)) {
                editorEdit26.remove("network_probe_conn_host_white_list").apply();
            } else {
                anet.channel.b.X2(strA74);
                editorEdit26.putString("network_probe_conn_host_white_list", strA74).apply();
            }
        } catch (Exception unused86) {
        }
        try {
            SharedPreferences.Editor editorEdit27 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            String strA75 = a(str, "network_probe_conn_errcode_white_list", null);
            if (TextUtils.isEmpty(strA75)) {
                editorEdit27.remove("network_probe_conn_errcode_white_list").apply();
            } else {
                anet.channel.b.W2(strA75);
                editorEdit27.putString("network_probe_conn_errcode_white_list", strA75).apply();
            }
        } catch (Exception unused87) {
        }
        String strB50 = b(str, "network_race_session_ucb", "network_race_session_ucb", Boolean.class);
        if (strB50 != null) {
            anet.channel.b.a3(Boolean.parseBoolean(strB50));
        }
        String strB51 = b(str, "network_fail_h3_strategy_remove", "network_fail_h3_strategy_remove", String.class);
        if (strB51 != null) {
            anet.channel.b.f2(strB51);
        }
    }
}
