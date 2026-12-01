package anet.channel.statist;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "amdcAseResult")
public class AmdcAesStatistic extends StatObject {

    @Dimension
    public String amdcAesResult;

    @Measure
    public volatile long amdcAesTime;

    @Dimension
    public String amdcAesType;
}
