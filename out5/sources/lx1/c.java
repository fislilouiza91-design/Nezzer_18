package lx1;

import android.content.Context;
import com.braintreepayments.api.c3;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.cache.domain.ApiCacheDo;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ResponseSource;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements ix1.b, ix1.a {
    public static final ConcurrentHashMap a = new ConcurrentHashMap(2);

    /* JADX WARN: Code duplicated, block: B:10:0x0034  */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    /* JADX WARN: Code duplicated, block: B:21:0x0072  */
    /* JADX WARN: Code duplicated, block: B:23:0x008e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0096  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a4  */
    @Override // ix1.a
    public final String a(hx1.a aVar) {
        MtopResponse mtopResponse;
        ResponseSource responseSource;
        Map<String, List<String>> headerFields;
        px1.a aVar2;
        String cacheBlock;
        String strA;
        gx1.b bVarC;
        String api;
        String v;
        String strB;
        ApiCacheDo apiCacheDoB;
        Context context;
        tx1.c cVar = tx1.c.q;
        if (cVar.a != null) {
            String key = aVar.b.getKey();
            if (cVar.a.contains(key)) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.g("mtopsdk.CacheDuplexFilter", aVar.h, "apiKey in degradeApiCacheList,apiKey=" + key);
                    return "CONTINUE";
                }
            } else if (!aVar.d.streamMode) {
                mtopResponse = aVar.c;
                responseSource = aVar.j;
                if (mtopResponse.isApiSuccess() && responseSource != null) {
                    headerFields = mtopResponse.getHeaderFields();
                    aVar2 = responseSource.cacheManager;
                    if (aVar2.d(aVar.k, headerFields)) {
                        aVar2.e(responseSource.getCacheKey(), responseSource.getCacheBlock(), mtopResponse);
                        cacheBlock = responseSource.getCacheBlock();
                        strA = fx1.a.a("cache-control", headerFields);
                        if (!c3.c(strA)) {
                            bVarC = gx1.b.c();
                            api = mtopResponse.getApi();
                            v = mtopResponse.getV();
                            strB = c3.b(api, v);
                            apiCacheDoB = bVarC.b(strB);
                            context = aVar.a.d.e;
                            if (apiCacheDoB != null) {
                                ApiCacheDo apiCacheDo = new ApiCacheDo(api, v, cacheBlock);
                                gx1.b.e(strA, apiCacheDo);
                                bVarC.a(strB, apiCacheDo);
                                mtopsdk.mtop.util.e.h(new gx1.a(bVarC, context, aVar.h));
                            } else if (!strA.equals(apiCacheDoB.cacheControlHeader)) {
                                gx1.b.e(strA, apiCacheDoB);
                                mtopsdk.mtop.util.e.h(new gx1.a(bVarC, context, aVar.h));
                                return "CONTINUE";
                            }
                        }
                    }
                }
            }
        } else if (!aVar.d.streamMode) {
            mtopResponse = aVar.c;
            responseSource = aVar.j;
            if (mtopResponse.isApiSuccess()) {
                headerFields = mtopResponse.getHeaderFields();
                aVar2 = responseSource.cacheManager;
                if (aVar2.d(aVar.k, headerFields)) {
                    aVar2.e(responseSource.getCacheKey(), responseSource.getCacheBlock(), mtopResponse);
                    cacheBlock = responseSource.getCacheBlock();
                    strA = fx1.a.a("cache-control", headerFields);
                    if (!c3.c(strA)) {
                        bVarC = gx1.b.c();
                        api = mtopResponse.getApi();
                        v = mtopResponse.getV();
                        strB = c3.b(api, v);
                        apiCacheDoB = bVarC.b(strB);
                        context = aVar.a.d.e;
                        if (apiCacheDoB != null) {
                            ApiCacheDo apiCacheDo2 = new ApiCacheDo(api, v, cacheBlock);
                            gx1.b.e(strA, apiCacheDo2);
                            bVarC.a(strB, apiCacheDo2);
                            mtopsdk.mtop.util.e.h(new gx1.a(bVarC, context, aVar.h));
                        } else if (!strA.equals(apiCacheDoB.cacheControlHeader)) {
                            gx1.b.e(strA, apiCacheDoB);
                            mtopsdk.mtop.util.e.h(new gx1.a(bVarC, context, aVar.h));
                            return "CONTINUE";
                        }
                    }
                }
            }
        }
        return "CONTINUE";
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0034  */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0049  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    /* JADX WARN: Code duplicated, block: B:19:0x006b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075  */
    /* JADX WARN: Code duplicated, block: B:24:0x007e A[Catch: all -> 0x0087, TryCatch #1 {all -> 0x0087, blocks: (B:22:0x0076, B:24:0x007e, B:27:0x0089), top: B:51:0x0076 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096 A[Catch: Exception -> 0x00b9, TRY_LEAVE, TryCatch #0 {Exception -> 0x00b9, blocks: (B:32:0x008e, B:34:0x0096), top: B:49:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d9 A[DONT_INVERT, PHI: r1
      0x00d9: PHI (r1v9 mtopsdk.mtop.domain.ResponseSource) = (r1v11 mtopsdk.mtop.domain.ResponseSource), (r1v7 mtopsdk.mtop.domain.ResponseSource) binds: [B:42:0x00d8, B:33:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00db  */
    /* JADX WARN: Code duplicated, block: B:51:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x0051, please report this as an issue */
    @Override // ix1.b
    public final String b(hx1.a aVar) {
        d4.a aVar2;
        ConcurrentHashMap concurrentHashMap;
        px1.a bVar;
        ResponseSource responseSource;
        ResponseSource responseSource2;
        Exception e;
        tx1.c cVar = tx1.c.q;
        if (cVar.a != null) {
            String key = aVar.b.getKey();
            if (cVar.a.contains(key)) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.g("mtopsdk.CacheDuplexFilter", aVar.h, "apiKey in degradeApiCacheList,apiKey=" + key);
                    return "CONTINUE";
                }
            } else if (!aVar.d.streamMode) {
                aVar.g.r = 1;
                aVar2 = aVar.a.d.q;
                if (aVar2 == null) {
                    concurrentHashMap = a;
                    bVar = (px1.a) concurrentHashMap.get(aVar2);
                    if (bVar == null) {
                        synchronized (concurrentHashMap) {
                            try {
                                bVar = (px1.a) concurrentHashMap.get(aVar2);
                                if (bVar == null) {
                                    bVar = new px1.b(aVar2);
                                    concurrentHashMap.put(aVar2, bVar);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    responseSource = null;
                    try {
                        if (bVar.c(aVar.k)) {
                            responseSource2 = new ResponseSource(aVar, bVar);
                            try {
                                aVar.j = responseSource2;
                                responseSource2.rpcCache = bVar.f(responseSource2.getCacheKey(), responseSource2.getCacheBlock(), aVar.h);
                                MtopNetworkProp mtopNetworkProp = aVar.d;
                                qx1.b.b(responseSource2, mtopNetworkProp.handler, mtopNetworkProp.executorService);
                            } catch (Exception e2) {
                                e = e2;
                                TBSdkLog.e("mtopsdk.CacheDuplexFilter", aVar.h, "[initResponseSource] initResponseSource error,apiKey=" + aVar.b.getKey(), e);
                            }
                            responseSource = responseSource2;
                            if (responseSource != null && !responseSource.requireConnection) {
                                aVar.c = responseSource.cacheResponse;
                                nx1.a.b(aVar);
                                return "STOP";
                            }
                        } else if (responseSource != null) {
                            aVar.c = responseSource.cacheResponse;
                            nx1.a.b(aVar);
                            return "STOP";
                        }
                    } catch (Exception e3) {
                        responseSource2 = null;
                        e = e3;
                    }
                } else if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.b("mtopsdk.CacheDuplexFilter", aVar.h, " CacheImpl is null. instanceId=" + aVar.a.c);
                    return "CONTINUE";
                }
            }
        } else if (!aVar.d.streamMode) {
            aVar.g.r = 1;
            aVar2 = aVar.a.d.q;
            if (aVar2 == null) {
                concurrentHashMap = a;
                bVar = (px1.a) concurrentHashMap.get(aVar2);
                if (bVar == null) {
                    synchronized (concurrentHashMap) {
                        bVar = (px1.a) concurrentHashMap.get(aVar2);
                        if (bVar == null) {
                            bVar = new px1.b(aVar2);
                            concurrentHashMap.put(aVar2, bVar);
                        }
                    }
                }
                responseSource = null;
                if (bVar.c(aVar.k)) {
                    responseSource2 = new ResponseSource(aVar, bVar);
                    aVar.j = responseSource2;
                    responseSource2.rpcCache = bVar.f(responseSource2.getCacheKey(), responseSource2.getCacheBlock(), aVar.h);
                    MtopNetworkProp mtopNetworkProp2 = aVar.d;
                    qx1.b.b(responseSource2, mtopNetworkProp2.handler, mtopNetworkProp2.executorService);
                    responseSource = responseSource2;
                    if (responseSource != null) {
                        aVar.c = responseSource.cacheResponse;
                        nx1.a.b(aVar);
                        return "STOP";
                    }
                } else if (responseSource != null) {
                    aVar.c = responseSource.cacheResponse;
                    nx1.a.b(aVar);
                    return "STOP";
                }
            } else if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.b("mtopsdk.CacheDuplexFilter", aVar.h, " CacheImpl is null. instanceId=" + aVar.a.c);
                return "CONTINUE";
            }
        }
        return "CONTINUE";
    }

    @Override // ix1.c
    public final String getName() {
        return "mtopsdk.CacheDuplexFilter";
    }
}
