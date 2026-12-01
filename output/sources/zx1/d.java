package zx1;

import anet.channel.session.h;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile AtomicBoolean f75766c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f75767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f75768b = "";

    public d(e eVar) {
        this.f75767a = eVar;
    }

    public final void a(String str, HashMap<String, String> map) {
        int i12;
        if (map == null) {
            return;
        }
        String str2 = map.get("data_seq");
        this.f75768b = str2;
        if (this.f75767a == null) {
            TBSdkLog.d("mtopsdk.PrefetchStatistics", str2, "[doPrefetchCommit]register MtopStats error, uploadStats=null");
            return;
        }
        if ("TYPE_HIT".equals(str)) {
            i12 = 1;
        } else if ("TYPE_MISS".equals(str)) {
            i12 = 2;
        } else if ("TYPE_EXPIRE".equals(str)) {
            i12 = 3;
        } else if ("TYPE_CLEAR".equals(str)) {
            i12 = 4;
        } else {
            i12 = "TYPE_MERGE".equals(str) ? 5 : 0;
        }
        if (f75766c.compareAndSet(false, true)) {
            e eVar = this.f75767a;
            try {
                if (eVar == null) {
                    TBSdkLog.d("mtopsdk.PrefetchStatistics", this.f75768b, "[registerPrefetchStats]register MtopStats error, uploadStats=null");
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
            } catch (Throwable th2) {
                h.e(th2, new StringBuilder("[registerPrefetchStats] register MtopStats error ---"), "mtopsdk.PrefetchStatistics", this.f75768b);
            }
        }
        try {
            HashMap map2 = new HashMap();
            map2.put("api", map.get("data_api"));
            map2.put("version", map.get("data_version"));
            map2.put("key", map.get("data_key"));
            HashMap map3 = new HashMap();
            map3.put("time", Double.valueOf(Double.parseDouble(map.get("data_cost_time"))));
            map3.put("type", Double.valueOf(i12));
            this.f75767a.a("mtopsdk", "mtopPrefetch", map2, map3);
        } catch (Throwable th3) {
            h.e(th3, new StringBuilder("[doPrefetchCommit] commit mtopStats error ---"), "mtopsdk.PrefetchStatistics", this.f75768b);
        }
    }
}
