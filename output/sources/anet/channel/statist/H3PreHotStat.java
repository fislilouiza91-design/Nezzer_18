package anet.channel.statist;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "h3_pre_hot")
public class H3PreHotStat extends StatObject {

    @Measure
    public int deprecatedCnt = 0;

    @Dimension
    public String hasConnectingSesison;

    @Dimension
    public String host;

    @Dimension
    public String preHotType;
}
