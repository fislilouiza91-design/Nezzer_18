package anet.channel.statist;

import anet.channel.status.NetworkStatusHelper;
import anet.channel.status.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "policyVersion")
public class PolicyVersionStat extends StatObject {

    @Dimension
    public String host;

    @Dimension
    public String mnc;

    @Dimension
    public String netType;

    @Dimension
    public int reportType;

    @Dimension
    public long version;

    public PolicyVersionStat(String str, long j10) {
        this.host = str;
        this.version = j10;
        boolean z10 = NetworkStatusHelper.f3968a;
        this.netType = b.f3975d;
        this.mnc = b.f3980i;
    }
}
