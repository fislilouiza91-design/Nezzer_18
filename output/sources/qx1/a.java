package qx1;

import anetwork.network.cache.RpcCache;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f66917a;

    static {
        int[] iArr = new int[RpcCache.CacheStatus.values().length];
        f66917a = iArr;
        try {
            iArr[RpcCache.CacheStatus.FRESH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f66917a[RpcCache.CacheStatus.NEED_UPDATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
