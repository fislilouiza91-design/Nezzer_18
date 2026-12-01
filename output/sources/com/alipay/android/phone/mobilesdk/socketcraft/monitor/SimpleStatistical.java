package com.alipay.android.phone.mobilesdk.socketcraft.monitor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SimpleStatistical {
    public long startConnAllTime = 0;
    public long endConnAllTime = 0;
    public long connectedTime = 0;
    public long disconnectedTime = 0;
    public long recvMsgCount = 0;
    public long sendMsgCount = 0;
    public String recvMsgLenArray = "";
    public String sendMsgLenArray = "";
    public String targetHost = "";
    public long dnsTime = -1;
    public long tcpTime = -1;
    public long sslTime = -1;
    public long wsHsTime = -1;

    public long getConnAllTime() {
        long j12 = this.startConnAllTime;
        if (j12 <= 0) {
            return -1L;
        }
        long j13 = this.endConnAllTime;
        if (j13 > j12) {
            return j13 - j12;
        }
        return -1L;
    }

    public long getLinkLiveTime() {
        long j12 = this.connectedTime;
        if (j12 <= 0) {
            return -1L;
        }
        long j13 = this.disconnectedTime;
        if (j13 > j12) {
            return j13 - j12;
        }
        return -1L;
    }
}
