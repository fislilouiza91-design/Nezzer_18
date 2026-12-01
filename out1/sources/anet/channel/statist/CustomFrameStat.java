package anet.channel.statist;

import anet.channel.status.NetworkStatusHelper;
import anet.channel.status.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "CustomFrame")
public class CustomFrameStat extends StatObject {

    @Dimension
    public String connType;

    @Dimension
    public int dataChannel;

    @Dimension
    public int dataQoS;

    @Dimension
    public int errCode;

    @Dimension
    public String host;

    @Dimension
    public boolean isAccs;

    @Dimension
    public String netType;

    @Dimension
    public int ret = 0;

    public CustomFrameStat() {
        boolean z10 = NetworkStatusHelper.f3968a;
        this.netType = b.f3974c.toString();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("CustomFrameStat{host='");
        sb2.append(this.host);
        sb2.append("', isAccs=");
        sb2.append(this.isAccs);
        sb2.append(", ret=");
        sb2.append(this.ret);
        sb2.append(", errCode=");
        sb2.append(this.errCode);
        sb2.append(", netType='");
        sb2.append(this.netType);
        sb2.append(", connType='");
        sb2.append(this.connType);
        sb2.append(", dataChannel=");
        sb2.append(this.dataChannel);
        sb2.append(", dataQoS=");
        return com.alibaba.fastjson.serializer.b.c(this.dataQoS, "'}", sb2);
    }
}
