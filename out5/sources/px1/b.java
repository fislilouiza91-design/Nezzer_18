package px1;

import anetwork.network.cache.RpcCache;
import com.braintreepayments.api.c3;
import com.facebook.m;
import com.lazada.msg.ui.component.translationpanel.i;
import com.taobao.alivfssdk.cache.AVFSCache;
import com.taobao.alivfssdk.cache.AVFSCacheManager;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.common.util.d;
import mtopsdk.mtop.cache.domain.ApiCacheDo;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.ReflectUtil;
import tx1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements a {
    public final d4.a a;

    public b(d4.a aVar) {
        this.a = aVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    @Override // px1.a
    public final String a(hx1.a aVar) {
        String str;
        List<String> list;
        boolean z;
        URL urlB;
        HashMap map;
        String strI;
        if (aVar != null) {
            MtopRequest mtopRequest = aVar.b;
            MtopNetworkProp mtopNetworkProp = aVar.d;
            String str2 = aVar.l;
            HashMap map2 = aVar.m;
            if (mtopRequest != null && mtopNetworkProp != null && str2 != null && map2 != null) {
                ApiCacheDo apiCacheDoB = gx1.b.c().b(mtopRequest.getKey());
                if (apiCacheDoB != null) {
                    z = apiCacheDoB.privateScope;
                    str = apiCacheDoB.cacheKeyType;
                    list = apiCacheDoB.cacheKeyItems;
                } else {
                    str = "ALL";
                    list = null;
                    z = true;
                }
                str.getClass();
                switch (str) {
                    case "ALL":
                        urlB = yx1.a.b(str2, map2);
                        break;
                    case "EXC":
                        if (list == null) {
                            list = mtopNetworkProp.cacheKeyBlackList;
                        }
                        if (list == null) {
                            urlB = yx1.a.b(str2, map2);
                            break;
                        } else {
                            if (mtopRequest.dataParams != null) {
                                Iterator<String> it = list.iterator();
                                while (it.hasNext()) {
                                    mtopRequest.dataParams.remove(it.next());
                                }
                            }
                            String strConvertMapToDataStr = ReflectUtil.convertMapToDataStr(mtopRequest.dataParams);
                            HashMap map3 = new HashMap();
                            for (Map.Entry entry : map2.entrySet()) {
                                if ("data".equals(entry.getKey())) {
                                    map3.put(entry.getKey(), strConvertMapToDataStr);
                                } else if (!"wua".equalsIgnoreCase((String) entry.getKey())) {
                                    map3.put(entry.getKey(), entry.getValue());
                                }
                            }
                            urlB = yx1.a.b(str2, map3);
                            break;
                        }
                        break;
                    case "INC":
                        if (list == null) {
                            urlB = yx1.a.b(str2, null);
                            break;
                        } else {
                            if (mtopRequest.dataParams != null) {
                                map = new HashMap(mtopRequest.dataParams.size());
                                for (String str3 : list) {
                                    map.put(str3, mtopRequest.dataParams.get(str3));
                                }
                            } else {
                                map = null;
                            }
                            urlB = yx1.a.b(str2, map);
                            break;
                        }
                        break;
                    case "NONE":
                        urlB = yx1.a.b(str2, null);
                        break;
                    default:
                        urlB = yx1.a.b(str2, map2);
                        break;
                }
                if (urlB != null) {
                    try {
                        StringBuilder sb = new StringBuilder(urlB.getFile());
                        if (z && (strI = aVar.a.i(mtopNetworkProp.userInfo)) != null) {
                            sb.append(strI);
                        }
                        String str4 = mtopNetworkProp.ttid;
                        if (c3.e(str4)) {
                            sb.append(str4);
                        }
                        return sb.toString();
                    } catch (Exception e) {
                        TBSdkLog.e("mtopsdk.CacheManagerImpl", aVar.h, "[getCacheKey] getCacheKey error.", e);
                    }
                }
            }
        }
        return null;
    }

    @Override // px1.a
    public final String b(String str) {
        ApiCacheDo apiCacheDoB;
        String str2;
        return (c3.c(str) || (apiCacheDoB = gx1.b.c().b(str)) == null || (str2 = apiCacheDoB.blockName) == null) ? "" : str2;
    }

    @Override // px1.a
    public final boolean c(cy1.a aVar) {
        if (!c.r.g) {
            TBSdkLog.g("mtopsdk.CacheManagerImpl", aVar.e, "[isNeedReadCache]GlobalCacheSwitch=false,Don't read local cache.");
            return false;
        }
        if (aVar != null && "GET".equalsIgnoreCase(aVar.b)) {
            return !"no-cache".equalsIgnoreCase(aVar.c.get("cache-control"));
        }
        return false;
    }

    @Override // px1.a
    public final boolean d(cy1.a aVar, Map<String, List<String>> map) {
        c cVar = c.q;
        if (!c.r.g) {
            TBSdkLog.g("mtopsdk.CacheManagerImpl", aVar.e, "[isNeedWriteCache]GlobalCacheSwitch=false,Don't write local cache.");
            return false;
        }
        if (!"GET".equalsIgnoreCase(aVar.b) || map == null) {
            return false;
        }
        String strA = fx1.a.a("cache-control", map);
        if (strA != null && strA.contains("no-cache")) {
            return false;
        }
        String strA2 = fx1.a.a("last-modified", map);
        String strA3 = fx1.a.a("MTOP-XETag", map);
        if (strA3 == null) {
            strA3 = fx1.a.a("etag", map);
        }
        return (strA == null && strA2 == null && strA3 == null) ? false : true;
    }

    @Override // px1.a
    public final boolean e(String str, String str2, MtopResponse mtopResponse) {
        String strA;
        Date date;
        boolean objectForKey = false;
        if (this.a == null) {
            return false;
        }
        RpcCache rpcCache = new RpcCache();
        rpcCache.header = mtopResponse.getHeaderFields();
        rpcCache.body = mtopResponse.getBytedata();
        String str3 = mtopResponse.getMtopStat() != null ? mtopResponse.getMtopStat().e1 : "";
        Map map = rpcCache.header;
        if (map != null) {
            String strA2 = fx1.a.a("last-modified", map);
            String strA3 = fx1.a.a("cache-control", map);
            String strA4 = fx1.a.a("MTOP-XETag", map);
            if (strA4 == null) {
                strA4 = fx1.a.a("etag", map);
            }
            if (strA3 != null || strA2 != null || strA4 != null) {
                if (c3.e(strA3) && c3.e(strA2)) {
                    rpcCache.lastModified = strA2;
                    AtomicInteger atomicInteger = mtopsdk.common.util.c.a;
                    long time = -1;
                    if (!c3.c(strA2)) {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                        try {
                            date = simpleDateFormat.parse(strA2);
                        } catch (Exception unused) {
                            TBSdkLog.d("mtopsdk.MtopUtils", null, "[convertTimeFormatGMT2Long]parse gmt timeformat error");
                            date = null;
                        }
                        if (date != null) {
                            time = date.getTime() / 1000;
                        }
                    }
                    rpcCache.cacheCreateTime = time;
                    String[] strArrSplit = strA3.split(",");
                    if (strArrSplit != null) {
                        for (String str4 : strArrSplit) {
                            try {
                                if (str4.contains("max-age=")) {
                                    rpcCache.maxAge = Long.parseLong(str4.substring(8));
                                } else if ("of=on".equalsIgnoreCase(str4)) {
                                    rpcCache.offline = true;
                                }
                            } catch (Exception unused2) {
                                TBSdkLog.i("mtopsdk.CacheManagerImpl", str3, "[handleResponseCacheFlag] parse cacheControlStr error.".concat(strA3));
                            }
                        }
                    }
                }
                if (c3.e(strA4)) {
                    rpcCache.etag = strA4;
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            AVFSCache aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule(d4.a.b(str2));
            if (aVFSCacheCacheForModule != null) {
                strA = d4.a.a(str);
                try {
                    objectForKey = d.b().i ? aVFSCacheCacheForModule.getSQLiteCache().setObjectForKey(strA, rpcCache) : aVFSCacheCacheForModule.getFileCache().setObjectForKey(strA, rpcCache);
                } catch (Throwable th) {
                    th = th;
                    TBSdkLog.e("mtopsdk.AVFSApiCache", null, m.c("[put] put RpcCache failed!ModuleName=", str2, " cacheKey=", str), th);
                }
            } else {
                strA = null;
            }
        } catch (Throwable th2) {
            th = th2;
            strA = null;
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
            StringBuilder sb = new StringBuilder(64);
            sb.append("[put]put RpcCache result=");
            sb.append(objectForKey);
            sb.append(" ,time cost(ms):");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb.append(",cacheKey=");
            sb.append(str);
            TBSdkLog.b("mtopsdk.AVFSApiCache", null, android.taobao.windvane.jsbridge.a.a(sb, ",md5key=", strA, ",cacheBlockName=", str2));
        }
        return objectForKey;
    }

    @Override // px1.a
    public final RpcCache f(String str, String str2, String str3) {
        String strA;
        RpcCache rpcCache;
        if (this.a == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            AVFSCache aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule(d4.a.b(str2));
            if (aVFSCacheCacheForModule != null) {
                strA = d4.a.a(str);
                try {
                    rpcCache = d.b().i ? (RpcCache) aVFSCacheCacheForModule.getSQLiteCache().objectForKey(strA) : (RpcCache) aVFSCacheCacheForModule.getFileCache().objectForKey(strA);
                } catch (Throwable th) {
                    th = th;
                    TBSdkLog.e("mtopsdk.AVFSApiCache", null, m.c("[get] get cache failed!ModuleName=", str2, " cacheKey=", str), th);
                    rpcCache = null;
                }
            } else {
                rpcCache = null;
                strA = null;
            }
        } catch (Throwable th2) {
            th = th2;
            strA = null;
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
            StringBuilder sbA = androidx.fragment.app.a.a(64, "[get] get RpcCache result=");
            sbA.append(rpcCache != null);
            sbA.append(" ,time cost(ms):");
            sbA.append(System.currentTimeMillis() - jCurrentTimeMillis);
            i.b(sbA, ",cacheKey=", str, ",md5key=", strA);
            sbA.append(",cacheBlockName=");
            sbA.append(str2);
            TBSdkLog.b("mtopsdk.AVFSApiCache", null, sbA.toString());
        }
        if (rpcCache != null) {
            if (rpcCache.body == null) {
                rpcCache.cacheStatus = RpcCache.CacheStatus.TIMEOUT;
            } else {
                String str4 = rpcCache.lastModified;
                if (str4 == null && rpcCache.etag == null) {
                    if (rpcCache.offline) {
                        rpcCache.cacheStatus = RpcCache.CacheStatus.NEED_UPDATE;
                    } else {
                        rpcCache.cacheStatus = RpcCache.CacheStatus.TIMEOUT;
                    }
                } else if (c3.e(str4)) {
                    long j = rpcCache.cacheCreateTime;
                    long j2 = rpcCache.maxAge;
                    long jA = tx1.b.a();
                    if (jA >= j && jA <= j + j2) {
                        rpcCache.cacheStatus = RpcCache.CacheStatus.FRESH;
                    } else if (rpcCache.offline) {
                        rpcCache.cacheStatus = RpcCache.CacheStatus.NEED_UPDATE;
                    } else {
                        rpcCache.cacheStatus = RpcCache.CacheStatus.TIMEOUT;
                    }
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        StringBuilder sbA2 = androidx.fragment.app.a.a(128, "[handleCacheValidation]cacheStatus=");
                        sbA2.append(rpcCache.cacheStatus);
                        sbA2.append(";lastModifiedStr=");
                        sbA2.append(rpcCache.lastModified);
                        sbA2.append(";lastModified=");
                        sbA2.append(j);
                        sbA2.append(";maxAge=");
                        sbA2.append(j2);
                        sbA2.append(";currentTime=");
                        sbA2.append(jA);
                        sbA2.append(";t_offset=");
                        sbA2.append(mtopsdk.xstate.b.b(null, "t_offset"));
                        TBSdkLog.g("mtopsdk.CacheManagerImpl", str3, sbA2.toString());
                    }
                } else if (c3.e(rpcCache.etag)) {
                    rpcCache.cacheStatus = RpcCache.CacheStatus.NEED_UPDATE;
                }
            }
        }
        return rpcCache;
    }
}
