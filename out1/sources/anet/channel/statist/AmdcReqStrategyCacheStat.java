package anet.channel.statist;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "amdcReqStrategyCache")
public class AmdcReqStrategyCacheStat extends StatObject {

    @AmdcStrategyExpire
    @Dimension
    public int expire;

    @Dimension
    public String host;

    @Dimension
    public long sinceInitTs;

    @AmdcStrategyRefer
    @Dimension
    public int strategyRefer;
}
