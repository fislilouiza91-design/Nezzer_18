package qx1;

import anetwork.network.cache.RpcCache;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final /* synthetic */ class a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[RpcCache.CacheStatus.values().length];
        a = iArr;
        try {
            iArr[RpcCache.CacheStatus.FRESH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[RpcCache.CacheStatus.NEED_UPDATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
