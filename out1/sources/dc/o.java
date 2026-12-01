package dc;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.u;
import com.aliexpress.service.utils.x;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f12911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f12912b;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1810722887")) {
                iSurgeon.surgeon$dispatch("1810722887", new Object[]{this});
            } else {
                o.g();
            }
        }
    }

    public class b implements zg0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1697784334")) {
                iSurgeon.surgeon$dispatch("1697784334", new Object[]{this, str, map});
            } else {
                o.e(map);
            }
        }
    }

    public class c implements zg0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-227748977")) {
                iSurgeon.surgeon$dispatch("-227748977", new Object[]{this, str, map});
            } else {
                o.d(map);
            }
        }
    }

    public class d implements zg0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2141685008")) {
                iSurgeon.surgeon$dispatch("2141685008", new Object[]{this, str, map});
            } else {
                o.c(map);
            }
        }
    }

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-854009186")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-854009186", new Object[0])).booleanValue();
        }
        if (f12912b == null) {
            f12912b = Boolean.valueOf(ib0.a.c().a("enable_add_before_filter_on_core_task_finish", false));
        }
        return f12912b.booleanValue();
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-555420471")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-555420471", new Object[0])).booleanValue();
        }
        if (f12911a == null) {
            if (Log.isLoggable("NetworkOpt", 2)) {
                return true;
            }
            f12911a = Boolean.valueOf(ib0.a.c().a("enable_solidify_cosmos_config_v2", false));
        }
        return f12911a.booleanValue();
    }

    public static void c(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1379989672")) {
            iSurgeon.surgeon$dispatch("1379989672", new Object[]{map});
            return;
        }
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (x.f(key)) {
                    try {
                        kc.c.e(key.split("/")[0], entry.getValue());
                    } catch (Exception unused) {
                        com.aliexpress.service.utils.l.e("NetworkRemoteConfigMgr", "api asac update fail".concat(key), new Object[0]);
                    }
                }
            }
        }
    }

    public static void d(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1543123532")) {
            iSurgeon.surgeon$dispatch("-1543123532", new Object[]{map});
        } else if (map != null) {
            com.alibaba.aliexpress.gundam.ocean.mtop.a.c().g((HashMap) map);
        }
    }

    public static void e(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "652239927")) {
            iSurgeon.surgeon$dispatch("652239927", new Object[]{map});
            return;
        }
        if (map == null) {
            return;
        }
        String str = map.get("enableHttp3");
        String str2 = map.get("amdcRequestWithSid");
        String str3 = map.get("accsUseNewChannelHost");
        String str4 = map.get("enableNewTrackErrorLogic");
        String str5 = map.get("enableMtopStreamModeRetry");
        String str6 = map.get("accsIsEnableForePing");
        String str7 = map.get("accsIsQuickReconnectEnable");
        String str8 = map.get("enableZSTDCompress");
        String str9 = map.get("enableMtopCustomDomainBasedApi");
        String str10 = map.get("mtopCustomDomainBasedApiConfig");
        String str11 = map.get("excludeMwuaApiList");
        String str12 = map.get("enable_solidify_cosmos_config_v2");
        String str13 = map.get("enable_saas_account_locator_opt");
        String str14 = map.get("enable_add_before_filter_on_core_task_finish");
        h("isHttp3Enable", str);
        h("enableZSTDCompress", str8);
        h("amdcRequestWithSid", str2);
        h("accsIsEnableForePing", str6);
        h("accsIsQuickReconnectEnable", str7);
        h("accsUseNewChannelHost", str3);
        h("enableNewTrackErrorLogic", str4);
        h("enableMtopStreamModeRetry", str5);
        h("enableMtopCustomDomainBasedApi", str9);
        h("enable_solidify_cosmos_config_v2", str12);
        h("enable_saas_account_locator_opt", str13);
        h("enable_add_before_filter_on_core_task_finish", str14);
        i("mtopCustomDomainBasedApiConfig", str10);
        i("excludeMwuaApiList", str11);
    }

    public static void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zEquals = false;
        if (InstrumentAPI.support(iSurgeon, "-1143886091")) {
            iSurgeon.surgeon$dispatch("-1143886091", new Object[0]);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1033503667")) {
            zEquals = ((Boolean) iSurgeon2.surgeon$dispatch("1033503667", new Object[0])).booleanValue();
        } else {
            try {
                zEquals = "true".equals(com.aidc.immortal.a.f6247a.getSharedPreferences("ae_enable_startup_optimize_sp", 0).getString("enable_delay_network_remote_config_v2", "false"));
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        if (zEquals) {
            new Handler(Looper.getMainLooper()).postDelayed(new a(), 5000L);
        } else {
            g();
        }
    }

    public static void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1408054189")) {
            iSurgeon.surgeon$dispatch("-1408054189", new Object[0]);
            return;
        }
        e(zg0.a.c("network_config", new b()));
        if (!b()) {
            d(zg0.a.c("network_api_router", new c()));
        }
        c(zg0.a.c("network_api_asac", new d()));
        if (u.a(com.aidc.immortal.a.f6247a)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1400446123")) {
                iSurgeon2.surgeon$dispatch("-1400446123", new Object[0]);
            } else {
                zg0.a.c("network_ping", new p());
            }
        }
    }

    public static void h(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "344728440")) {
            iSurgeon.surgeon$dispatch("344728440", new Object[]{str, str2});
            return;
        }
        if (!u.a(com.aidc.immortal.a.f6247a) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            ib0.a.c().u(str, Boolean.parseBoolean(str2));
            com.aliexpress.service.utils.l.a("NetworkRemoteConfigMgr", "saveBoolConfigToSp, key: " + str + ", value: " + str2, new Object[0]);
        } catch (Exception e10) {
            com.aliexpress.service.utils.l.b("NetworkRemoteConfigMgr", "saveBoolConfigToSp failed", e10, new Object[0]);
        }
    }

    public static void i(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-73006453")) {
            iSurgeon.surgeon$dispatch("-73006453", new Object[]{str, str2});
            return;
        }
        if (!u.a(com.aidc.immortal.a.f6247a) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            ib0.a.c().A(str, str2);
            com.aliexpress.service.utils.l.a("NetworkRemoteConfigMgr", "saveStrConfigToSp, key: " + str + ", value: " + str2, new Object[0]);
        } catch (Exception e10) {
            com.aliexpress.service.utils.l.b("NetworkRemoteConfigMgr", "saveStrConfigToSp failed", e10, new Object[0]);
        }
    }
}
