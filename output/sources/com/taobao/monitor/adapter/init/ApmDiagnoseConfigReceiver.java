package com.taobao.monitor.adapter.init;

import androidx.annotation.Keep;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class ApmDiagnoseConfigReceiver {
    public static void onDiagnoseConfigUpdate(String str, String str2, Map<String, String> map) {
        if (map != null) {
            ApmConfigChangeHelper.updateConfig(map, true);
        }
    }
}
