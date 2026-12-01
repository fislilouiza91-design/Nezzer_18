package com.taobao.monitor.impl.data.traffic;

import android.net.TrafficStats;
import android.os.Process;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TrafficTracker {
    private static boolean sSupported = false;
    private static int sUid = -1;

    static {
        int iMyUid = Process.myUid();
        sUid = iMyUid;
        boolean z = false;
        long[] jArr = {TrafficStats.getUidRxBytes(iMyUid), TrafficStats.getUidTxBytes(sUid)};
        if (jArr[0] >= 0 && jArr[1] >= 0) {
            z = true;
        }
        sSupported = z;
    }

    private TrafficTracker() {
    }

    public static long[] getFlowBean() {
        int i;
        long[] jArr = new long[2];
        if (sSupported && (i = sUid) > 0) {
            jArr[0] = TrafficStats.getUidRxBytes(i);
            jArr[1] = TrafficStats.getUidTxBytes(sUid);
        }
        return jArr;
    }
}
