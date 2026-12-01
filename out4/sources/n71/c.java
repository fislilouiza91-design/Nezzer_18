package n71;

import aj1.j;
import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import com.aliexpress.traffic.sdk.model.PPCSmartNavigationResult;
import java.util.HashMap;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ FutureTask b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ t31.a.d e;

    public c(String str, FutureTask futureTask, boolean z, String[] strArr, t31.a.d dVar) {
        this.a = str;
        this.b = futureTask;
        this.c = z;
        this.d = strArr;
        this.e = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PPCSmartNavigationResult pPCSmartNavigationResult;
        String str;
        boolean z;
        String str2;
        boolean z2;
        String str3 = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1769490809")) {
            iSurgeon.surgeon$dispatch("-1769490809", new Object[]{this});
            return;
        }
        o71.c.a("PPCManager2", "getResultRunnable start,threadName:" + Thread.currentThread().getName());
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            pPCSmartNavigationResult = (PPCSmartNavigationResult) this.b.get(8000L, TimeUnit.MILLISECONDS);
            str2 = (pPCSmartNavigationResult == null || !x.f(pPCSmartNavigationResult.navigationUrl)) ? str3 : pPCSmartNavigationResult.navigationUrl;
            str = (pPCSmartNavigationResult == null || !x.f(pPCSmartNavigationResult.ahepagedata)) ? "" : pPCSmartNavigationResult.ahepagedata;
            z2 = false;
            z = false;
        } catch (Throwable th) {
            o71.c.b("PPCManager2", th.getMessage());
            boolean z3 = th instanceof TimeoutException;
            HashMap map = new HashMap();
            map.put("errorMsg", th.getMessage());
            j.g(this.c ? "PPCManager_asyncGetPPCDynamicRouteUrl" : "PPCManager_asyncGetPPCDynamicRouteUrlByNoSignRequest", map);
            pPCSmartNavigationResult = null;
            str = "";
            z = z3;
            str2 = str3;
            z2 = true;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (pPCSmartNavigationResult == null) {
            pPCSmartNavigationResult = new PPCSmartNavigationResult();
        }
        pPCSmartNavigationResult.navigationUrl = str2;
        pPCSmartNavigationResult.ahepagedata = str;
        pPCSmartNavigationResult.cost = jElapsedRealtime2;
        pPCSmartNavigationResult.traceId = this.d[0];
        pPCSmartNavigationResult.hasException = z2;
        pPCSmartNavigationResult.isTimeoutException = z;
        this.e.a(pPCSmartNavigationResult);
        o71.c.a("PPCManager2", "getResultRunnable end ,result:" + pPCSmartNavigationResult + ",threadName:" + Thread.currentThread().getName());
        o71.b.a("resolveSmartNavi_onSuccess", "");
    }
}
