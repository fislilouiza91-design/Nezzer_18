package anet.channel.statist;

import anet.channel.status.NetworkStatusHelper;
import anet.channel.status.b;
import anet.channel.strategy.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "http_detect")
public class HttpDetectStat extends StatObject {

    @Dimension
    public int code;

    @Dimension
    public String host;

    @Dimension
    public String ip;

    @Dimension
    public volatile String netType;

    @Dimension
    public String protocol;

    @Dimension
    public int ret;

    public HttpDetectStat(String str, d dVar) {
        this.host = str;
        if (dVar != null) {
            this.ip = dVar.getIp();
            this.protocol = dVar.getProtocol().protocol;
        }
        boolean z10 = NetworkStatusHelper.f3968a;
        this.netType = b.f3975d;
    }
}
