package anet.channel.statist;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "okhttp_available")
public class OkHttpAvailableStat extends StatObject {

    @Dimension
    public String error;

    @Dimension
    public int ret;

    public OkHttpAvailableStat(int i12) {
        this.ret = i12;
    }
}
