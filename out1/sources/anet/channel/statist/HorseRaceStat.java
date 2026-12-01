package anet.channel.statist;

import anet.channel.status.NetworkStatusHelper;
import anet.channel.status.b;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.q;
import u3.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "horseRace")
public class HorseRaceStat extends StatObject {

    @Dimension
    public volatile String bssid;

    @Dimension
    public volatile int connErrorCode;

    @Measure
    public volatile long connTime;

    @Dimension
    public volatile String host;

    @Dimension
    public volatile String ip;

    @Dimension
    public volatile int ipStackType;

    @Dimension
    public volatile String localIP;

    @Dimension
    public volatile String mnc;

    @Dimension
    public volatile String nettype;

    @Dimension
    public volatile String path;

    @Dimension
    public volatile int pingSuccessCount;

    @Dimension
    public volatile int pingTimeoutCount;

    @Dimension
    public volatile int port;

    @Dimension
    public volatile String protocol;

    @Dimension
    public volatile int reqErrorCode;

    @Measure
    public volatile long reqTime;

    @Dimension
    public volatile int connRet = 0;

    @Dimension
    public volatile int reqRet = 0;

    public HorseRaceStat(String str, q.j jVar) {
        boolean z10 = NetworkStatusHelper.f3968a;
        this.nettype = b.f3975d;
        this.mnc = b.f3980i;
        this.bssid = b.f3978g;
        this.host = str;
        this.ip = jVar.f4151a;
        this.port = jVar.f4152b.f4081a;
        this.protocol = ConnProtocol.valueOf(jVar.f4152b).name;
        this.path = jVar.f4153c;
        this.ipStackType = j.f();
    }
}
