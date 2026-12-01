package com.taobao.message.sync.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import jc.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AccsFeatureUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "AccsFeatureUtils";

    public static long getAccsWatchDogThreshold() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "626996514")) {
            return ((Long) iSurgeon.surgeon$dispatch("626996514", new Object[0])).longValue();
        }
        try {
            long j = Long.parseLong(ConfigManager.getInstance().getConfigurableInfoProvider().getOrangeSpConfig("im_accs_config_watch_dog_threshold", String.valueOf(500L), "im_accs_config", "watch_dog_threshold"));
            if (j <= 0) {
                return 500L;
            }
            return j;
        } catch (Exception e) {
            StringBuilder sbA = a.a("getAccsWatchDogThreshold excep: ", e);
            sbA.append(e.toString());
            MessageLog.e(TAG, sbA.toString());
            return 500L;
        }
    }

    public static boolean isOpenAccsOnDataTask() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1240755052") ? ((Boolean) iSurgeon.surgeon$dispatch("-1240755052", new Object[0])).booleanValue() : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(ConfigManager.getInstance().getConfigurableInfoProvider().getOrangeSpConfig("im_accs_config_enable_push_direct", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, "im_accs_config", "enable_push_direct"));
    }
}
