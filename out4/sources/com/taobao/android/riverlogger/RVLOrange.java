package com.taobao.android.riverlogger;

import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class RVLOrange {
    private static final String ConfigGroupName = "riverlogger";

    /* JADX INFO: Access modifiers changed from: private */
    public static void setConfig(Map<String, String> map) {
        int i;
        String str = map.get("logLevel");
        if (str == null || (i = Integer.parseInt(str)) < RVLLevel.Off.value || i > RVLLevel.Verbose.value) {
            return;
        }
        RVLLog.setLogLevel(RVLLevel.valueOf(i, RVLLevel.Info));
    }

    public static void setup() {
        try {
            OrangeConfig.getInstance().registerListener(new String[]{ConfigGroupName}, new OConfigListener() { // from class: com.taobao.android.riverlogger.RVLOrange.1
                public void onConfigUpdate(String str, Map<String, String> map) {
                    if (RVLOrange.ConfigGroupName.equals(str)) {
                        RVLOrange.setConfig(OrangeConfig.getInstance().getConfigs(RVLOrange.ConfigGroupName));
                    }
                }
            }, true);
        } catch (NoClassDefFoundError unused) {
        }
    }
}
