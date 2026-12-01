package mtopsdk.mtop.domain;

import androidx.annotation.NonNull;
import anetwork.network.cache.RpcCache;
import com.braintreepayments.api.c3;
import java.io.Serializable;
import px1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ResponseSource implements Serializable {
    private String cacheBlock;
    private String cacheKey;
    public a cacheManager;
    public MtopResponse cacheResponse;
    public hx1.a mtopContext;
    public String seqNo;
    public RpcCache rpcCache = null;
    public boolean requireConnection = true;

    public ResponseSource(@NonNull hx1.a aVar, @NonNull a aVar2) {
        this.mtopContext = aVar;
        this.cacheManager = aVar2;
        this.seqNo = aVar.f55454h;
    }

    public String getCacheBlock() {
        if (c3.e(this.cacheBlock)) {
            return this.cacheBlock;
        }
        String strB = this.cacheManager.b(this.mtopContext.f55448b.getKey());
        this.cacheBlock = strB;
        return strB;
    }

    public String getCacheKey() {
        if (c3.e(this.cacheKey)) {
            return this.cacheKey;
        }
        String strA = this.cacheManager.a(this.mtopContext);
        this.cacheKey = strA;
        return strA;
    }
}
