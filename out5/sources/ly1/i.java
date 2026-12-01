package ly1;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.network.domain.NetworkStats;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i implements anetwork.channel.f, anetwork.channel.c, anetwork.channel.e {
    public Map<String, List<String>> a;
    public c b;
    public by1.e c;

    public final void onDataReceived(anetwork.channel.h hVar, Object obj) {
        if (hVar == null || hVar.getBytedata() == null) {
            return;
        }
        by1.e eVar = this.c;
        if (eVar instanceof g) {
            byte[] bArrCopyOf = Arrays.copyOf(hVar.getBytedata(), hVar.getSize());
            g gVar = (g) eVar;
            if (gVar.c) {
                return;
            }
            f fVar = new f(gVar, bArrCopyOf);
            gy1.g gVar2 = gVar.a;
            Handler handler = gVar2.a.handler;
            gVar2.b.getClass();
            ny1.a.c(handler, fVar);
        }
    }

    public final void onFinished(anetwork.channel.g gVar, Object obj) {
        NetworkStats networkStatsA = dy1.a.a(gVar.getStatisticData());
        cy1.c.a aVar = new cy1.c.a();
        aVar.a = this.b.a;
        aVar.b = gVar.getHttpCode();
        aVar.c = gVar.getNetErrorCode();
        aVar.d = gVar.getDesc();
        aVar.e = this.a;
        aVar.g = networkStatsA;
        this.c.a(aVar.a());
    }

    public final boolean onResponseCode(int i, Map<String, List<String>> map, Object obj) {
        this.a = map;
        by1.e eVar = this.c;
        if (eVar instanceof g) {
            g gVar = (g) eVar;
            gy1.g gVar2 = gVar.a;
            try {
                String strA = fx1.a.a("x-service-domain", map);
                String strA2 = fx1.a.a("x-token-validation", map);
                if (!TextUtils.isEmpty(strA2)) {
                    gVar2.d.X = strA2;
                }
                if (!TextUtils.isEmpty(strA)) {
                    gVar2.d.C0 = strA;
                    Context context = gVar2.j.d.e;
                    String host = Uri.parse(gVar2.g.url).getHost();
                    ConcurrentHashMap<String, String> concurrentHashMap = ny1.c.a;
                    String str = concurrentHashMap.get(host);
                    if (!TextUtils.isEmpty(strA) && !TextUtils.equals(str, strA)) {
                        concurrentHashMap.put(host, strA);
                        mtopsdk.common.util.b.b().getClass();
                        mtopsdk.common.util.b.c(context, "SSRConfigStore", "SSR_STORE_", host, strA);
                    }
                }
            } catch (Throwable th) {
                TBSdkLog.e("ssr.SsrNetworkCallbackAdapter", gVar2.b, "ssr domain parse error", th);
            }
            boolean z = false;
            try {
                String strA3 = fx1.a.a("x-retcode", map);
                String strA4 = fx1.a.a("x-sec-reason", map);
                boolean zD = gVar.d(i, u3.h.c("Location", map));
                if (gVar.c(strA3) || gVar.c(strA4) || zD) {
                    z = true;
                }
            } catch (Throwable th2) {
                TBSdkLog.e("ssr.SsrNetworkCallbackAdapter", gVar2.b, "shouldInterruptedCallback.", th2);
            }
            gVar.c = z;
            if (!z) {
                gy1.b bVar = gVar2.d;
                bVar.getClass();
                bVar.p = gy1.b.c();
                e eVar2 = new e(gVar, i, map);
                Handler handler = gVar2.a.handler;
                gVar2.b.getClass();
                ny1.a.c(handler, eVar2);
            }
        }
        return true;
    }
}
