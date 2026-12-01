package anet.channel;

import anet.channel.statist.RequestStatistic;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface j {
    void onDataReceive(a3.a aVar, boolean z12);

    void onFinish(int i12, String str, RequestStatistic requestStatistic);

    void onResponseCode(int i12, Map<String, List<String>> map);
}
