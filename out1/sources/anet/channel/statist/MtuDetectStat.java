package anet.channel.statist;

import anet.channel.status.NetworkStatusHelper;
import anet.channel.status.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "mtuDetect")
public class MtuDetectStat extends StatObject {

    @Dimension
    public String bssid;

    @Dimension
    public int errCode;

    @Dimension
    public String ip;

    @Dimension
    public String mnc;

    @Dimension
    public int mtu;

    @Dimension
    public String nettype;

    @Dimension
    public int pingSuccessCount;

    @Dimension
    public int pingTimeoutCount;

    @Dimension
    public String rtt;

    public MtuDetectStat() {
        boolean z10 = NetworkStatusHelper.f3968a;
        this.nettype = b.f3975d;
        this.mnc = b.f3980i;
        this.bssid = b.f3978g;
    }
}
