package com.ut.mini.mtop;

import com.ut.mini.UTAnalytics;
import com.ut.mini.extend.UTExtendSwitch;
import com.ut.mini.module.plugin.UTPlugin;
import com.ut.mini.module.plugin.UTPluginMgr;
import java.util.HashMap;
import java.util.Map;
import ph.e;
import ph.m;
import zx1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTMtopConfigExtend {
    private static final String UT_MODULE = "UTMtopConfig";
    private static final String UT_PARAM_CNT = "utparam-cnt";
    private static final int[] attentionEventIds = {2001};
    private static boolean mInit = false;

    public static synchronized void init() {
        if (!UTExtendSwitch.bUTMtopConfig) {
            e.m("UTMtopConfigExtend", new Object[]{"disable UTMtopConfig"});
            return;
        }
        if (mInit) {
            return;
        }
        mInit = true;
        try {
            UTMtopMonitor uTMtopMonitor = new UTMtopMonitor();
            if (c.b != null) {
                c.b.put("mtop-x-ut-config", new c.a(uTMtopMonitor));
            }
            e.m("UTMtopConfigExtend", new Object[]{"addResponseHeaderMonitor"});
            UTPluginMgr.getInstance().registerPlugin(new UTPlugin() { // from class: com.ut.mini.mtop.UTMtopConfigExtend.1
                @Override // com.ut.mini.module.plugin.UTPlugin
                public int[] getAttentionEventIds() {
                    return UTMtopConfigExtend.attentionEventIds;
                }

                @Override // com.ut.mini.module.plugin.UTPlugin
                public String getPluginName() {
                    return UTMtopConfigExtend.UT_MODULE;
                }

                @Override // com.ut.mini.module.plugin.UTPlugin
                public Map<String, String> onEventDispatch(String str, int i, String str2, String str3, String str4, Map<String, String> map) {
                    try {
                        String utparamCnt = UTMtopConfigMgr.getUtparamCnt(str);
                        if (m.e(utparamCnt)) {
                            return null;
                        }
                        HashMap map2 = new HashMap();
                        map2.put(UTMtopConfigExtend.UT_PARAM_CNT, utparamCnt);
                        UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(utparamCnt);
                        return map2;
                    } catch (Exception unused) {
                        return null;
                    }
                }
            });
        } catch (Throwable th) {
            e.l("UTMtopConfigExtend", th, new Object[]{"初始化UTMtopMonitor监听失败"});
        }
    }
}
