package iz1;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.internal.auth.t3;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import org.android.agoo.common.AgooConstants;
import org.android.spdy.SpdyAgent;
import org.android.spdy.spduLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {
    public static SharedPreferences a;
    public static SharedPreferences b;
    public static Context c;

    public static class a implements OrangeConfigListenerV1 {
        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:171:0x0110
            	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
            */
        @Override // com.taobao.orange.OrangeConfigListenerV1
        public final void onConfigUpdate(java.lang.String r41, boolean r42) {
            /*
                Method dump skipped, instruction units count: 1395
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: iz1.d.a.onConfigUpdate(java.lang.String, boolean):void");
        }
    }

    public static String a(String str) {
        try {
            return OrangeConfig.getInstance().getConfig("tnet4Android_sdk", str, null);
        } catch (Exception unused) {
            spduLog.Tloge("tnetsdk.RemoteConfigImp", null, "can not get config", new Object[0]);
            return null;
        }
    }

    public static SharedPreferences b(Context context) {
        if (b == null && context != null) {
            b = context.getSharedPreferences("network_core_init_config", 0);
        }
        return b;
    }

    public static String c(String str, String str2) {
        try {
            SharedPreferences sharedPreferences = a;
            if (sharedPreferences != null) {
                return sharedPreferences.getString(str, str2);
            }
        } catch (Exception unused) {
        }
        return str2;
    }

    public static boolean d(String str, boolean z) {
        try {
            SharedPreferences sharedPreferences = a;
            if (sharedPreferences != null) {
                return sharedPreferences.getBoolean(str, z);
            }
        } catch (Exception unused) {
        }
        return z;
    }

    public static void e(Context context) {
        try {
            SharedPreferences sharedPreferencesB = b(context);
            if (sharedPreferencesB == null) {
                spduLog.Tloge("tnetsdk.RemoteConfigImp", null, "init core config, sp is null", new Object[0]);
                return;
            }
            boolean z = sharedPreferencesB.getBoolean("multi_thread_opt_enable", true);
            e.F = z;
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "setMultiThreadOptEnable=" + z, new Object[0]);
            e.x = sharedPreferencesB.getBoolean("quic_so_plugin_load_enable", true);
            e.P = sharedPreferencesB.getBoolean("quic_0rtt_rate_opt_enable", false);
        } catch (Exception unused) {
        }
    }

    public static void f(Context context) {
        if (context == null) {
            spduLog.Logi("tnetsdk.RemoteConfigImp", "RemoteConfigImp register fail");
            return;
        }
        c = context;
        try {
            OrangeConfig.getInstance().registerListener(new String[]{"tnet4Android_sdk"}, new a());
        } catch (Exception unused) {
        }
        try {
            a = context.getSharedPreferences("tnet_android_config", 0);
            b = b(context);
            e.c = d("tlog_enable_switch", true);
            SpdyAgent.configSwitchValueByKey(1L, d("jni_tlog_enable_switch", true) ? 1 : 0, 0.0d, null);
            long j = 2;
            try {
                SharedPreferences sharedPreferences = a;
                if (sharedPreferences != null) {
                    j = sharedPreferences.getLong("jni_tlog_xquic_level", 2L);
                }
            } catch (Exception unused2) {
            }
            SpdyAgent.configSwitchValueByKey(16L, (int) j, 0.0d, null);
            long j2 = 5000;
            try {
                SharedPreferences sharedPreferences2 = a;
                if (sharedPreferences2 != null) {
                    j2 = sharedPreferences2.getLong("quic_connect_timeout_ms", 5000L);
                }
            } catch (Exception unused3) {
            }
            if (j2 > 20000) {
                j2 = 20000;
            }
            if (j2 > 0) {
                e.i = j2;
            }
            long j3 = 6000;
            try {
                SharedPreferences sharedPreferences3 = a;
                if (sharedPreferences3 != null) {
                    j3 = sharedPreferences3.getLong("tcp_connect_timeout_ms", 6000L);
                }
            } catch (Exception unused4) {
            }
            long j4 = j3 <= 20000 ? j3 : 20000L;
            if (j4 > 0) {
                e.j = j4;
            }
            e.k = d("tunnel_proxy_enable_switch", true);
            boolean zD = d("request_read_idle_timeout_switch", true);
            e.l = zD;
            SpdyAgent.configSwitchValueByKey(2L, zD ? 1 : 0, 0.0d, null);
            e.l(d("http3_opt_dev_enable", true));
            SpdyAgent.configSwitchValueByKey(24L, d("http_zstd_enable", true) ? 1 : 0, 0.0d, null);
            e.v = d("agent_free_enable", false);
            e.e(c("common_switch_config", ""));
            e.h(c("connect_fast_timeout_host_white_list", ""));
            e.n(c("multi_network_harmony_white_list", ""));
            e.F(c("weak_network_force_cellular_host_white_list", ""));
            e.m(c("mpquic_connect_compensate_host_white_list", ""));
            e.A(c("request_idle_timeout_parameter_config", ""));
            e.f(c("mpquic_parameter_config", ""));
            e.g(c("multi_network_background_brand_block_list", ""));
            e.i(c("cdn_connect_option", ""));
            e.z(d("quic_zerortt_opt_enable", true));
            e.x(d("high_level_tlog_switch", false));
            e.E(d("socket_error_tlog_switch", true));
            if (AgooConstants.TAOBAO_PACKAGE.equals(t3.c())) {
                e.B(c("request_limit_speed_host_white_list", "[\"mtlexternal.alibabausercontent.com\"]"));
                e.o(c("multi_session_host_white_list", "[\"heic.alicdn.com\",\"gw.alicdn.com\"]"));
                e.C(c("request_timeout_block_list", "{\"guide-acs.m.taobao.com\":[\"/gw/mtop.relationrecommend.mtoprecommend.recommendstream/1.0\"]}\n"));
                e.p(c("quic_0rtt_connect_fast_timeout_host_white", "[\"pages-fast.m.taobao.com\"]"));
            }
            Boolean boolD = t3.d(context, "tnet_connect_fast_timeout_ab_enable");
            if (boolD != null) {
                e.Q = boolD.booleanValue();
            }
            Boolean boolD2 = t3.d(context, "tnet_tunnel_closed");
            if (boolD2 != null) {
                e.R = boolD2.booleanValue();
            }
            Boolean boolD3 = t3.d(context, "tnet_request_read_idle_timeout_ab_enable");
            if (boolD3 != null) {
                e.S = boolD3.booleanValue();
            }
            Boolean boolD4 = t3.d(context, "tnet_body_read_idle_timeout_ab_exp");
            if (boolD4 != null) {
                e.T = boolD4.booleanValue();
            }
            Boolean boolD5 = t3.d(context, "tnet_mpquic_compensate_enable");
            if (boolD5 != null) {
                e.U = boolD5.booleanValue();
            }
            Boolean boolD6 = t3.d(context, "tnet_amdc_mp_disable");
            if (boolD6 != null) {
                e.V = boolD6.booleanValue();
            }
            Boolean boolD7 = t3.d(context, "quic_connect_option_picture_enable");
            if (boolD7 != null) {
                e.W = boolD7.booleanValue();
            }
            Boolean boolD8 = t3.d(context, "tnet_fec_enable");
            if (boolD8 != null) {
                e.Y = boolD8.booleanValue();
            }
            Boolean boolD9 = t3.d(context, "tnet_fec_mask_enable");
            if (boolD9 != null) {
                SpdyAgent.configSwitchValueByKey(44L, boolD9.booleanValue() ? 1 : 0, 0.0d, null);
            }
        } catch (Exception e) {
            spduLog.Tloge("tnetsdk.RemoteConfigImp", null, "register fail", e);
        }
    }

    public static void g(String str) {
        try {
            SharedPreferences sharedPreferences = a;
            if (sharedPreferences != null) {
                sharedPreferences.edit().remove(str).apply();
            }
        } catch (Exception unused) {
        }
    }

    public static void h(Long l, String str) {
        try {
            SharedPreferences sharedPreferences = a;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putLong(str, l.longValue()).apply();
            }
        } catch (Exception unused) {
        }
    }

    public static void i(String str, String str2) {
        try {
            SharedPreferences sharedPreferences = a;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString(str, str2).apply();
            }
        } catch (Exception unused) {
        }
    }

    public static void j(String str, boolean z) {
        try {
            SharedPreferences sharedPreferences = a;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putBoolean(str, z).apply();
            }
        } catch (Exception unused) {
        }
    }
}
