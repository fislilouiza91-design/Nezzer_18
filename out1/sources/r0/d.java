package r0;

import c1.n;
import c1.p;
import com.taobao.zcache.ZCacheInitTask;
import com.taobao.zcache.ZCacheManager;
import com.taobao.zcache.model.ZCacheResourceResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class d {
    public static final String TAG = "PackageApp-Runtime";

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f15558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b f15559b;

        public a(String str, b bVar) {
            this.f15558a = str;
            this.f15559b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15559b.callback(d.getZCacheResourceResponse(this.f15558a));
        }
    }

    public interface b {
        void callback(t0.a aVar);
    }

    public static void getZCacheResourceResponse(String str, b bVar) {
        a1.b.b().a(new a(str, bVar));
    }

    public static boolean isLocalVisit(String str) {
        return ZCacheManager.instance().isResourceInstalled(str);
    }

    public static t0.a getZCacheResourceResponse(String str) {
        String strC = p.c(str);
        ZCacheInitTask.getInstance().init();
        ZCacheResourceResponse zCacheResource = ZCacheManager.instance().getZCacheResource(strC);
        t0.a aVar = new t0.a();
        if (zCacheResource != null) {
            n.f();
            aVar.encoding = zCacheResource.encoding;
            aVar.headers = zCacheResource.headers;
            aVar.inputStream = zCacheResource.inputStream;
            aVar.isSuccess = zCacheResource.isSuccess;
            aVar.mimeType = zCacheResource.mimeType;
            return aVar;
        }
        n.f();
        return aVar;
    }
}
