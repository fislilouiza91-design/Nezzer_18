package anetwork.channel.stat;

import anetwork.channel.statist.StatisticData;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import u3.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class NetworkStatCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, String> f4363a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final NetworkStatCache f4364a;

        static {
            final NetworkStatCache networkStatCache = new NetworkStatCache();
            networkStatCache.f4363a = Collections.synchronizedMap(new LinkedHashMap<String, String>() { // from class: anetwork.channel.stat.NetworkStatCache.1
                @Override // java.util.LinkedHashMap
                public boolean removeEldestEntry(Map.Entry<String, String> entry) {
                    return size() > 100;
                }
            });
            f4364a = networkStatCache;
        }
    }

    public final void a(String str, StatisticData statisticData) {
        if (q.c(str)) {
            return;
        }
        StringBuilder sbA = androidx.fragment.app.a.a(48, "{\"oneWayTime\" : ");
        sbA.append(statisticData.oneWayTime_ANet);
        sbA.append(", \"totalSize\" : ");
        sbA.append(statisticData.totalSize);
        sbA.append("}");
        this.f4363a.put(str, sbA.toString());
    }
}
