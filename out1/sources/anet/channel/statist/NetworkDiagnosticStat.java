package anet.channel.statist;

import anet.channel.status.NetworkStatusHelper;
import anet.channel.status.b;
import u3.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "networkDiagnostic")
public class NetworkDiagnosticStat extends StatObject {
    public static final int DIAGNOSTIC_TYPE_AUTO = 2;
    public static final int DIAGNOSTIC_TYPE_USER = 1;

    @Dimension
    public int code = 1;

    @Dimension
    public int ipStackType;

    @Dimension
    public boolean isProxy;

    @Dimension
    public String netType;

    @Dimension
    public int type;

    public NetworkDiagnosticStat(int i10) {
        this.type = i10;
        boolean z10 = NetworkStatusHelper.f3968a;
        this.netType = b.f3974c.toString();
        this.isProxy = NetworkStatusHelper.e();
        this.ipStackType = j.f();
    }
}
