package com.taobao.accs.ut.statistics;

import com.facebook.m;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import com.taobao.orange.OConstant;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MonitorStatistic implements UTInterface {
    private static final long COMMIT_INTERVAL = 1200000;
    private static final String PAGE = "MONITOR";
    private static final String TAG = "MonitorStatistic";
    public int connType;
    public boolean networkAvailable;
    public String proxy;
    public long startServiceTime;
    public int status;
    public boolean threadIsalive;
    public String url;
    private long lastCommitTime = 0;
    public boolean tcpConnected = false;
    public int messageNum = 0;
    public int unHandleMessageNum = 0;

    @Override // com.taobao.accs.ut.statistics.UTInterface
    public void commitUT() {
        String strValueOf;
        String strValueOf2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ALog.Level level = ALog.Level.D;
        if (ALog.isPrintLog(level)) {
            StringBuilder sb2 = new StringBuilder("commitUT interval:");
            sb2.append(jCurrentTimeMillis - this.lastCommitTime);
            sb2.append(" interval1:");
            ALog.d(TAG, m.a(jCurrentTimeMillis, this.startServiceTime, sb2), new Object[0]);
        }
        if (jCurrentTimeMillis - this.lastCommitTime <= COMMIT_INTERVAL || jCurrentTimeMillis - this.startServiceTime <= 60000) {
            return;
        }
        HashMap map = new HashMap();
        String str = null;
        try {
            String strValueOf3 = String.valueOf(this.messageNum);
            try {
                strValueOf = String.valueOf(this.unHandleMessageNum);
                try {
                    strValueOf2 = String.valueOf(Constants.SDK_VERSION_CODE);
                    try {
                        map.put("connStatus", String.valueOf(this.status));
                        map.put("connType", String.valueOf(this.connType));
                        map.put("tcpConnected", String.valueOf(this.tcpConnected));
                        map.put("proxy", String.valueOf(this.proxy));
                        map.put("startServiceTime", String.valueOf(this.startServiceTime));
                        map.put(OConstant.DIMEN_COMMIT_TIME, String.valueOf(jCurrentTimeMillis));
                        map.put("networkAvailable", String.valueOf(this.networkAvailable));
                        map.put("threadIsalive", String.valueOf(this.threadIsalive));
                        map.put("url", this.url);
                        if (ALog.isPrintLog(level)) {
                            ALog.d(TAG, UTMini.getCommitInfo(66001, strValueOf3, strValueOf, strValueOf2, map), new Object[0]);
                        }
                        UTMini.getInstance().commitEvent(66001, PAGE, strValueOf3, strValueOf, strValueOf2, map);
                        this.lastCommitTime = jCurrentTimeMillis;
                    } catch (Throwable th2) {
                        th = th2;
                        str = strValueOf3;
                        ALog.d(TAG, UTMini.getCommitInfo(66001, str, strValueOf, strValueOf2, map) + " " + th.toString(), new Object[0]);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    strValueOf2 = null;
                }
            } catch (Throwable th4) {
                th = th4;
                strValueOf = null;
                strValueOf2 = null;
            }
        } catch (Throwable th5) {
            th = th5;
            strValueOf = null;
            strValueOf2 = null;
        }
    }
}
