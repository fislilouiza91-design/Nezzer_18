package com.taobao.monitor.adapter.network;

import com.taobao.monitor.adapter.common.TBAPMConstants;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.network.INetworkSender;
import com.ut.mini.UTAnalytics;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTSender implements INetworkSender {
    private static final String TAG = "UTSender";

    @Override // com.taobao.monitor.network.INetworkSender
    public void send(String str, String str2, boolean z) {
        if (TBAPMConstants.needUpdateDataByUT) {
            DataLoggerUtils.log(TAG, str, str2);
            HashMap map = new HashMap();
            map.put("channel", "UT");
            UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder("-", 61004, "AliHAMonitor", str2, str, map).build());
        }
    }
}
