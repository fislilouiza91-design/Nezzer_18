package r0;

import c1.n;
import c1.p;
import com.taobao.zcache.ResourceRequest;
import com.taobao.zcache.ResourceResponse;
import com.taobao.zcache.ResourceResponseCallback;
import com.taobao.zcache.ZCache;
import com.taobao.zcache.ZCacheInitTask;
import com.taobao.zcache.ZCacheManager;
import com.taobao.zcache.model.ZCacheResourceResponse;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class f implements z0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static f f15562a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f15563b = 20;

    public class a implements ResourceResponseCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v0.a f15564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CountDownLatch f15565b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f15566c;

        public a(v0.a aVar, CountDownLatch countDownLatch, long j10) {
            this.f15564a = aVar;
            this.f15565b = countDownLatch;
            this.f15566c = j10;
        }

        public void finish(ResourceResponse resourceResponse) {
            v0.a aVar = this.f15564a;
            try {
                aVar.wrapZCacheResourceResponse(resourceResponse);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            this.f15565b.countDown();
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f15566c;
            boolean z10 = aVar.zCacheResourceResponse.isSuccess;
            if (z10 && jCurrentTimeMillis > f.f15563b) {
                q0.a.commitFail(q0.a.MONITOR_POINT_ZCACHE_RESPONSE_TIME_OUT, 0, androidx.credentials.e.b(jCurrentTimeMillis, "ZCache请求超时, 用时："), null);
            } else if (z10) {
                q0.a.commitSuccess(q0.a.MONITOR_POINT_ZCACHE_RESPONSE_TIME_OUT, "ZCache请求在正常时限内返回");
            }
        }
    }

    public static f getInstance() {
        if (f15562a == null) {
            synchronized (f.class) {
                try {
                    if (f15562a == null) {
                        f15562a = new f();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f15562a;
    }

    @Override // z0.b
    public z0.c onEvent(int i10, z0.a aVar, Object... objArr) {
        int iIntValue;
        ZCacheResourceResponse zCacheResource;
        Map map;
        if (aVar == null) {
            return new z0.c(false);
        }
        if (i10 != 1004 && i10 != 1008) {
            return new z0.c(false);
        }
        try {
            iIntValue = ((Integer) (i10 == 1004 ? objArr[0] : objArr[1])).intValue();
        } catch (Throwable th2) {
            n.g();
            th2.printStackTrace();
            iIntValue = 2;
        }
        if (iIntValue == 1 || iIntValue == 3) {
            y.f.a();
            f15563b = y.f.f16985a.f17012z;
        } else {
            y.f.a();
            f15563b = y.f.f16985a.A;
        }
        HashMap map2 = new HashMap(3);
        map2.put("apmUrl", aVar.f17365b);
        map2.put("msg", "zcache read start: " + System.currentTimeMillis());
        try {
            o0.a.a("ZCache.Start", map2);
        } catch (Throwable unused) {
        }
        ZCacheInitTask.getInstance().init();
        String str = aVar.f17365b;
        if (str != null && str.contains("https")) {
            aVar.f17365b = aVar.f17365b.replace("https", "http");
        }
        aVar.f17365b = p.c(aVar.f17365b);
        Map map3 = new HashMap();
        if (i10 == 1008) {
            try {
                map3 = (Map) objArr[0];
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }
        y.f.a();
        String str2 = null;
        if (y.f.f16985a.f17011y) {
            v0.a aVar2 = new v0.a();
            ResourceRequest resourceRequest = new ResourceRequest(aVar.f17365b, map3);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            try {
                ZCache.getResource(resourceRequest, new a(aVar2, countDownLatch, System.currentTimeMillis()));
                countDownLatch.await(f15563b, TimeUnit.MILLISECONDS);
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
            zCacheResource = aVar2.zCacheResourceResponse;
        } else {
            try {
                zCacheResource = ZCacheManager.instance().getZCacheResource(aVar.f17365b, map3);
            } catch (Throwable th5) {
                th5.printStackTrace();
                zCacheResource = null;
            }
        }
        if (zCacheResource == null) {
            n.f();
            return new z0.c(false);
        }
        n.f();
        y.f.a();
        if (y.f.f16985a.B && (map = zCacheResource.headers) != null && map.containsKey("Content-Type")) {
            str2 = (String) zCacheResource.headers.get("Content-Type");
            if (str2.contains("text/html")) {
                str2 = "text/html";
            }
            "mimeType= ".concat(str2);
            n.g();
        }
        if (str2 == null) {
            str2 = zCacheResource.mimeType;
        }
        android.taobao.windvane.webview.n nVar = new android.taobao.windvane.webview.n(str2, zCacheResource.encoding, zCacheResource.inputStream, zCacheResource.headers);
        HashMap map4 = new HashMap(3);
        map4.put("apmUrl", aVar.f17365b);
        map4.put("msg", "zcache read end: " + System.currentTimeMillis());
        try {
            o0.a.a("ZCache.End", map4);
        } catch (Throwable unused2) {
        }
        boolean z10 = zCacheResource.isSuccess;
        z0.c cVar = new z0.c();
        cVar.f17366a = z10;
        cVar.f17367b = nVar;
        return cVar;
    }
}
