package anet.channel.statist;

import anet.channel.status.NetworkStatusHelper;
import anet.channel.status.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "nettype")
public class NetTypeStat extends StatObject {

    @Dimension
    public String carrierName;

    @Dimension
    public int ipStackType;

    @Dimension
    public int lastIpStackType;

    @Dimension
    public String mnc;

    @Dimension
    public String nat64Prefix;

    @Dimension
    public String netType;

    public NetTypeStat() {
        boolean z10 = NetworkStatusHelper.f3968a;
        this.carrierName = b.f3979h;
        this.mnc = b.f3980i;
        this.netType = b.f3974c.getType();
    }
}
