package anet.channel.statist;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "h3_trans_opt")
public class H3TransOptStat extends StatObject {

    @Dimension
    public int failCnt;

    @Dimension
    public String host;

    @Dimension
    public String type;

    @Dimension
    public String xqcConnEnv;
}
