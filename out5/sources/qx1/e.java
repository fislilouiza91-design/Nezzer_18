package qx1;

import android.os.Handler;
import java.util.concurrent.ExecutorService;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.common.MtopCallback$MtopCacheListener;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ResponseSource;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements f {

    public class a implements Runnable {
        public final /* synthetic */ mtopsdk.mtop.common.b a;
        public final /* synthetic */ MtopCacheEvent b;
        public final /* synthetic */ Object c;
        public final /* synthetic */ String d;

        public a(mtopsdk.mtop.common.b bVar, MtopCacheEvent mtopCacheEvent, Object obj, String str) {
            this.a = bVar;
            this.b = mtopCacheEvent;
            this.c = obj;
            this.d = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                ((MtopCallback$MtopCacheListener) this.a).onCached(this.b, this.c);
            } catch (Exception e) {
                TBSdkLog.e("mtopsdk.FreshCacheParser", this.d, "do onCached callback error.", e);
            }
        }
    }

    @Override // qx1.f
    public final void a(ResponseSource responseSource, Handler handler, ExecutorService executorService) {
        String str = responseSource.seqNo;
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.FreshCacheParser", str, "[parse]FreshCacheParser parse called");
        }
        responseSource.requireConnection = false;
        hx1.a aVar = responseSource.mtopContext;
        MtopRequest mtopRequest = aVar.b;
        mtopsdk.mtop.util.f fVar = aVar.g;
        fVar.p = 1;
        fVar.I = mtopsdk.mtop.util.f.e();
        MtopResponse mtopResponseC = b.c(responseSource.rpcCache, mtopRequest);
        mtopResponseC.setSource(MtopResponse.ResponseSource.FRESH_CACHE);
        fVar.J = mtopsdk.mtop.util.f.e();
        mtopResponseC.setMtopStat(fVar);
        responseSource.cacheResponse = mtopResponseC;
        fVar.H = mtopsdk.mtop.util.f.e();
        MtopNetworkProp mtopNetworkProp = aVar.d;
        if (mtopNetworkProp.forceRefreshCache) {
            responseSource.requireConnection = true;
            mtopsdk.mtop.common.b bVar = aVar.e;
            if (bVar instanceof MtopCallback$MtopCacheListener) {
                Object obj = mtopNetworkProp.reqContext;
                MtopCacheEvent mtopCacheEvent = new MtopCacheEvent(mtopResponseC);
                mtopCacheEvent.seqNo = str;
                b.a(fVar, mtopResponseC);
                if (!aVar.d.skipCacheCallback) {
                    nx1.a.d(handler, executorService, new a(bVar, mtopCacheEvent, obj, str), aVar.h.hashCode());
                }
                fVar.p = 3;
            }
        }
    }
}
