package tx1;

import com.braintreepayments.api.c3;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static long a() {
        long j;
        String strB = mtopsdk.xstate.b.b(null, "t_offset");
        if (c3.e(strB)) {
            try {
                j = Long.parseLong(strB);
            } catch (NumberFormatException unused) {
                TBSdkLog.d("mtopsdk.SDKUtils", null, "[getTimeOffset]parse t_offset failed");
                j = 0;
            }
            return (System.currentTimeMillis() / 1000) + j;
        }
        mtopsdk.xstate.b.f(null, "t_offset", "0");
        j = 0;
        return (System.currentTimeMillis() / 1000) + j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v7, types: [boolean] */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean b(java.lang.String r5) {
        /*
            java.lang.String r0 = "INNER"
            r1 = 0
            mtopsdk.mtop.intf.Mtop r0 = mtopsdk.mtop.intf.Mtop.instance(r0, r1)
            tx1.a r0 = r0.d
            d4.a r0 = r0.q
            r2 = 0
            if (r0 == 0) goto L4f
            com.taobao.alivfssdk.cache.AVFSCacheManager r0 = com.taobao.alivfssdk.cache.AVFSCacheManager.getInstance()     // Catch: java.lang.Throwable -> L2d
            java.lang.String r3 = d4.a.b(r5)     // Catch: java.lang.Throwable -> L2d
            com.taobao.alivfssdk.cache.AVFSCache r0 = r0.cacheForModule(r3)     // Catch: java.lang.Throwable -> L2d
            if (r0 == 0) goto L4b
            mtopsdk.common.util.d r3 = mtopsdk.common.util.d.b()     // Catch: java.lang.Throwable -> L2d
            boolean r3 = r3.i     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L2f
            com.taobao.alivfssdk.cache.IAVFSCache r0 = r0.getSQLiteCache()     // Catch: java.lang.Throwable -> L2d
            boolean r5 = r0.removeAllObject()     // Catch: java.lang.Throwable -> L2d
            goto L4c
        L2d:
            r0 = move-exception
            goto L38
        L2f:
            com.taobao.alivfssdk.cache.IAVFSCache r0 = r0.getFileCache()     // Catch: java.lang.Throwable -> L2d
            boolean r5 = r0.removeAllObject()     // Catch: java.lang.Throwable -> L2d
            goto L4c
        L38:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "remove all cache for module failed! ModuleName="
            r3.<init>(r4)
            r3.append(r5)
            java.lang.String r5 = r3.toString()
            java.lang.String r3 = "mtopsdk.AVFSApiCache"
            mtopsdk.common.util.TBSdkLog.e(r3, r1, r5, r0)
        L4b:
            r5 = 0
        L4c:
            if (r5 == 0) goto L4f
            r2 = 1
        L4f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: tx1.b.b(java.lang.String):boolean");
    }
}
