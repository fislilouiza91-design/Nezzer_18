package zx1;

import anet.channel.session.h;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {
    public static volatile AtomicBoolean c = new AtomicBoolean(false);
    public final e a;
    public String b = "";

    public d(e eVar) {
        this.a = eVar;
    }

    public final void a(String str, HashMap<String, String> map) {
        int i;
        if (map == null) {
            return;
        }
        String str2 = map.get("data_seq");
        this.b = str2;
        if (this.a == null) {
            TBSdkLog.d("mtopsdk.PrefetchStatistics", str2, "[doPrefetchCommit]register MtopStats error, uploadStats=null");
            return;
        }
        if ("TYPE_HIT".equals(str)) {
            i = 1;
        } else if ("TYPE_MISS".equals(str)) {
            i = 2;
        } else if ("TYPE_EXPIRE".equals(str)) {
            i = 3;
        } else if ("TYPE_CLEAR".equals(str)) {
            i = 4;
        } else {
            i = "TYPE_MERGE".equals(str) ? 5 : 0;
        }
        if (c.compareAndSet(false, true)) {
            e eVar = this.a;
            try {
                if (eVar == null) {
                    TBSdkLog.d("mtopsdk.PrefetchStatistics", this.b, "[registerPrefetchStats]register MtopStats error, uploadStats=null");
                } else {
                    HashSet hashSet = new HashSet();
                    hashSet.add("api");
                    hashSet.add("version");
                    hashSet.add("key");
                    HashSet hashSet2 = new HashSet();
                    hashSet2.add("time");
                    hashSet2.add("type");
                    eVar.b("mtopsdk", "mtopPrefetch", hashSet, hashSet2);
                }
            } catch (Throwable th) {
                h.e(th, new StringBuilder("[registerPrefetchStats] register MtopStats error ---"), "mtopsdk.PrefetchStatistics", this.b);
            }
        }
        try {
            HashMap map2 = new HashMap();
            map2.put("api", map.get("data_api"));
            map2.put("version", map.get("data_version"));
            map2.put("key", map.get("data_key"));
            HashMap map3 = new HashMap();
            map3.put("time", Double.valueOf(Double.parseDouble(map.get("data_cost_time"))));
            map3.put("type", Double.valueOf(i));
            this.a.a("mtopsdk", "mtopPrefetch", map2, map3);
        } catch (Throwable th2) {
            h.e(th2, new StringBuilder("[doPrefetchCommit] commit mtopStats error ---"), "mtopsdk.PrefetchStatistics", this.b);
        }
    }
}
