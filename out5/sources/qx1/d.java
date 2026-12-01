package qx1;

import android.os.Handler;
import android.text.TextUtils;
import anetwork.network.cache.RpcCache;
import com.braintreepayments.api.c3;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.common.MtopCallback$MtopCacheListener;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ResponseSource;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements f {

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
                TBSdkLog.e("mtopsdk.ExpiredCacheParser", this.d, "do onCached callback error.", e);
            }
        }
    }

    @Override // qx1.f
    public final void a(ResponseSource responseSource, Handler handler, ExecutorService executorService) {
        String str = responseSource.seqNo;
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.ExpiredCacheParser", str, "[parse]ExpiredCacheParser parse called");
        }
        hx1.a aVar = responseSource.mtopContext;
        mtopsdk.mtop.util.f fVar = aVar.g;
        fVar.p = 2;
        fVar.I = mtopsdk.mtop.util.f.e();
        RpcCache rpcCache = responseSource.rpcCache;
        MtopResponse mtopResponseC = b.c(rpcCache, aVar.b);
        mtopResponseC.setSource(MtopResponse.ResponseSource.EXPIRED_CACHE);
        fVar.J = mtopsdk.mtop.util.f.e();
        mtopResponseC.setMtopStat(fVar);
        mtopsdk.mtop.common.b bVar = aVar.e;
        Object obj = aVar.d.reqContext;
        if (bVar instanceof MtopCallback$MtopCacheListener) {
            MtopCacheEvent mtopCacheEvent = new MtopCacheEvent(mtopResponseC);
            mtopCacheEvent.seqNo = str;
            fVar.H = mtopsdk.mtop.util.f.e();
            b.a(fVar, mtopResponseC);
            if (!aVar.d.skipCacheCallback) {
                nx1.a.d(handler, executorService, new a(bVar, mtopCacheEvent, obj, str), aVar.h.hashCode());
            }
        }
        fVar.p = 3;
        cy1.a aVar2 = aVar.k;
        if (aVar2 != null) {
            boolean zE = c3.e(rpcCache.lastModified);
            Map<String, String> map = aVar2.c;
            if (zE) {
                String str2 = rpcCache.lastModified;
                if (!TextUtils.isEmpty("if-modified-since") && !TextUtils.isEmpty(str2)) {
                    map.put("if-modified-since", str2);
                }
            }
            if (c3.e(rpcCache.etag)) {
                String str3 = rpcCache.etag;
                if (!TextUtils.isEmpty("if-none-match") && !TextUtils.isEmpty(str3)) {
                    map.put("if-none-match", str3);
                }
            }
        }
        responseSource.cacheResponse = mtopResponseC;
    }
}
