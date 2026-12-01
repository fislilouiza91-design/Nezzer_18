package vh;

import com.taobao.alivfssdk.cache.AVFSCache;
import com.taobao.alivfssdk.cache.AVFSCacheManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AVFSCache f71510a = null;

    public final synchronized AVFSCache a() {
        try {
            if (this.f71510a == null) {
                this.f71510a = AVFSCacheManager.getInstance().cacheForModule("PrefetchX");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f71510a;
    }
}
