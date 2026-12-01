package mtopsdk.mtop.intf;

import anet.channel.session.h;
import com.braintreepayments.api.c3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import mtopsdk.mtop.domain.MtopRequest;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    public long a = 5000;
    public volatile long b = 0;
    public long c = 0;
    public final AtomicBoolean d = new AtomicBoolean(false);
    public hx1.a e = null;
    public final ReentrantLock f = new ReentrantLock();
    public List<String> g = new ArrayList();
    public e h = null;
    public final zx1.d i;

    public static class a implements Runnable {
        public a(String str, HashMap map) {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.this.getClass();
            throw null;
        }
    }

    public static class b {
        public boolean a;
        public HashMap<String, String> b;
    }

    /* JADX INFO: renamed from: mtopsdk.mtop.intf.c$c, reason: collision with other inner class name */
    public static class C0129c implements e {
        public static boolean b(String str, String str2, List list) {
            if (c3.c(str) || c3.c(str2)) {
                return false;
            }
            if (str.equals(str2)) {
                return true;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObject2 = new JSONObject(str2);
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (c3.e(next) && (list == null || !list.contains(next))) {
                        map.put(next, jSONObject.getString(next));
                    }
                }
                Iterator<String> itKeys2 = jSONObject2.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    if (c3.e(next2) && (list == null || !list.contains(next2))) {
                        map2.put(next2, jSONObject2.getString(next2));
                    }
                }
                if (map.size() != map2.size()) {
                    return false;
                }
                for (String str3 : map.keySet()) {
                    if (c3.e(str3) && !b((String) map.get(str3), (String) map2.get(str3), list)) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }

        public final b a(MtopBuilder mtopBuilder, MtopBuilder mtopBuilder2) {
            b bVar = new b();
            boolean zB = false;
            bVar.a = false;
            bVar.b = new HashMap<>();
            MtopRequest mtopRequest = mtopBuilder.getMtopContext().b;
            MtopRequest mtopRequest2 = mtopBuilder2.getMtopContext().b;
            List<String> list = mtopBuilder2.getMtopPrefetch().g;
            if (!c3.c(mtopRequest.getKey()) && mtopRequest.getKey().equals(mtopRequest2.getKey()) && mtopRequest.isNeedEcode() == mtopRequest2.isNeedEcode() && mtopRequest.isNeedSession() == mtopRequest2.isNeedSession()) {
                zB = b(mtopRequest.getData(), mtopRequest2.getData(), list);
            }
            bVar.a = zB;
            return bVar;
        }
    }

    public interface d {
    }

    public interface e {
    }

    public c(zx1.d dVar) {
        this.i = dVar;
        System.currentTimeMillis();
    }

    public static HashMap a(hx1.a aVar, String str, HashMap map, c cVar) {
        if (cVar == null || aVar == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        map2.put("data_seq", aVar.h);
        map2.put("data_key", aVar.b.getKey());
        map2.put("data_api", aVar.b.getApiName());
        map2.put("data_version", aVar.b.getVersion());
        long j = cVar.c;
        map2.put("data_cost_time", String.valueOf(j != 0 ? j - cVar.b : -1L));
        if ("TYPE_MISS".equals(str)) {
            map2.put("data_req_param", aVar.b.getData());
        }
        if (map != null) {
            map2.putAll(map);
        }
        return map2;
    }

    public static void b(hx1.a aVar, String str, HashMap map, c cVar) {
        if (cVar != null) {
            try {
                HashMap<String, String> mapA = a(aVar, str, map, cVar);
                mtopsdk.mtop.util.e.h(cVar.new a(str, mapA));
                zx1.d dVar = cVar.i;
                if (dVar != null) {
                    dVar.a(str, mapA);
                }
            } catch (Throwable th) {
                h.e(th, new StringBuilder("onPrefetch Error"), "mtopsdk.MtopPrefetch", (String) null);
            }
        }
    }
}
