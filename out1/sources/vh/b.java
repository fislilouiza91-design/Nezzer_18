package vh;

import com.taobao.alivfssdk.cache.AVFSCache;
import com.taobao.alivfssdk.cache.AVFSCacheManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AVFSCache f16682a = null;

    public final synchronized AVFSCache a() {
        try {
            if (this.f16682a == null) {
                this.f16682a = AVFSCacheManager.getInstance().cacheForModule("PrefetchX");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f16682a;
    }
}
