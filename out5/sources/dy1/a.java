package dy1;

import android.text.TextUtils;
import anetwork.channel.entity.j;
import anetwork.channel.statist.StatisticData;
import com.braintreepayments.api.c3;
import java.util.ArrayList;
import java.util.Map;
import mtopsdk.network.domain.NetworkStats;
import mtopsdk.network.domain.ParcelableRequestBodyImpl;
import mtopsdk.network.impl.ParcelableRequestBodyEntry;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public static NetworkStats a(StatisticData statisticData) {
        if (statisticData == null) {
            return null;
        }
        NetworkStats networkStats = new NetworkStats();
        networkStats.resultCode = statisticData.resultCode;
        networkStats.isRequestSuccess = statisticData.isRequestSuccess;
        networkStats.host = statisticData.host;
        networkStats.ip_port = statisticData.ip_port;
        networkStats.connectionType = statisticData.connectionType;
        networkStats.isSSL = statisticData.isSSL;
        networkStats.oneWayTime_ANet = statisticData.oneWayTime_ANet;
        networkStats.processTime = statisticData.processTime;
        networkStats.firstDataTime = statisticData.firstDataTime;
        networkStats.sendWaitTime = statisticData.sendBeforeTime;
        networkStats.recDataTime = statisticData.recDataTime;
        networkStats.sendSize = statisticData.sendSize;
        networkStats.recvSize = statisticData.totalSize;
        networkStats.serverRT = statisticData.serverRT;
        networkStats.dataSpeed = statisticData.dataSpeed;
        networkStats.retryTimes = statisticData.retryTime;
        networkStats.isSessionReused = statisticData.isSessionReused;
        networkStats.isSpdySessionReused = statisticData.isSpdySessionReused;
        networkStats.cdnType = statisticData.cdnType;
        networkStats.sendDataTime = statisticData.sendDataTime;
        networkStats.connWaitTime = statisticData.connWaitTime;
        return networkStats;
    }

    public static j b(cy1.a aVar) {
        ArrayList arrayList;
        j jVar = new j(aVar.a);
        jVar.l = aVar.e;
        jVar.f = aVar.j;
        jVar.i = aVar.f;
        jVar.j = aVar.g;
        String str = aVar.l;
        if (TextUtils.isEmpty(str)) {
            jVar.k = String.valueOf(aVar.k);
        } else {
            jVar.k = str;
        }
        jVar.c("f-pTraceId", aVar.n);
        String str2 = aVar.b;
        jVar.d = str2;
        Map<String, String> map = aVar.c;
        if (map == null || map.size() < 1) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && c3.e(entry.getKey())) {
                    arrayList.add(new anetwork.channel.entity.a(entry.getKey(), entry.getValue()));
                }
            }
        }
        jVar.c = arrayList;
        jVar.c("APPKEY", aVar.m);
        jVar.c("AuthCode", aVar.o);
        jVar.b = aVar.u;
        if (!TextUtils.isEmpty(aVar.s)) {
            jVar.c("f-traceId", aVar.s);
        }
        Map<String, String> map2 = aVar.t;
        if (map2 != null && !map2.isEmpty()) {
            jVar.m.putAll(aVar.t);
        }
        if (aVar.v) {
            jVar.c("zstd", "enable");
        }
        if (aVar.x) {
            jVar.c("EnableCookie", "false");
        }
        int i = aVar.p;
        if (i == 0) {
            jVar.c("ENVIRONMENT", "online");
        } else if (i == 1) {
            jVar.c("ENVIRONMENT", "pre");
        } else if (i == 2) {
            jVar.c("ENVIRONMENT", "test");
        }
        if ("POST".equalsIgnoreCase(str2)) {
            ParcelableRequestBodyImpl parcelableRequestBodyImpl = aVar.d;
            jVar.h = new ParcelableRequestBodyEntry(parcelableRequestBodyImpl);
            jVar.addHeader("Content-Type", parcelableRequestBodyImpl.contentType());
            long jContentLength = parcelableRequestBodyImpl.contentLength();
            if (jContentLength > 0) {
                jVar.addHeader("Content-Length", String.valueOf(jContentLength));
            }
        }
        return jVar;
    }
}
