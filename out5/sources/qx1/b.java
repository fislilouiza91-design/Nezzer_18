package qx1;

import android.os.Handler;
import anetwork.network.cache.RpcCache;
import java.util.concurrent.ExecutorService;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ResponseSource;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static void a(mtopsdk.mtop.util.f fVar, MtopResponse mtopResponse) {
        mtopsdk.mtop.util.f fVar2;
        if (fVar != null) {
            try {
                fVar2 = (mtopsdk.mtop.util.f) fVar.clone();
            } catch (Exception e) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                    TBSdkLog.e("mtopsdk.CacheStatusHandler", fVar.e1, "[finishMtopStatisticsOnCache] clone MtopStatistics error.", e);
                }
                fVar2 = null;
            }
            if (fVar2 != null) {
                mtopResponse.setMtopStat(fVar2);
                fVar2.i1 = fx1.a.a("x-s-traceid", mtopResponse.getHeaderFields());
                fVar2.t = mtopResponse.getResponseCode();
                fVar2.u = mtopResponse.getNetErrorCode();
                fVar2.v = mtopResponse.getRetCode();
                fVar2.j();
            }
        }
    }

    public static void b(ResponseSource responseSource, Handler handler, ExecutorService executorService) {
        f eVar;
        RpcCache rpcCache = responseSource.rpcCache;
        if (rpcCache == null) {
            TBSdkLog.g("mtopsdk.CacheStatusHandler", responseSource.seqNo, "[handleCacheStatus]Didn't  hit local cache ");
            return;
        }
        RpcCache.CacheStatus cacheStatus = rpcCache.cacheStatus;
        if (cacheStatus == null) {
            eVar = new c();
        } else {
            int i = a.a[cacheStatus.ordinal()];
            if (i != 1) {
                eVar = i != 2 ? new c() : new d();
            } else {
                eVar = new e();
            }
        }
        eVar.a(responseSource, handler, executorService);
    }

    public static MtopResponse c(RpcCache rpcCache, MtopRequest mtopRequest) {
        MtopResponse mtopResponse = new MtopResponse();
        mtopResponse.setApi(mtopRequest.getApiName());
        mtopResponse.setV(mtopRequest.getVersion());
        mtopResponse.setBytedata(rpcCache.body);
        mtopResponse.setHeaderFields(rpcCache.header);
        mtopResponse.setResponseCode(200);
        mtopResponse.setNetErrorCode(200);
        nx1.a.c(mtopResponse);
        return mtopResponse;
    }
}
