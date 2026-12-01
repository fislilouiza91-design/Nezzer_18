package n71;

import aj1.j;
import android.os.SystemClock;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.netscene.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.traffic.sdk.http.AEGTMtopRequestModel;
import com.aliexpress.traffic.sdk.model.PPCNoSignSmartNavigationRequest;
import com.aliexpress.traffic.sdk.model.PPCSmartNavigationRequest;
import com.aliexpress.traffic.sdk.model.PPCSmartNavigationResult;
import ec.l;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Callable<PPCSmartNavigationResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ String b;
    public final /* synthetic */ AEGTMtopRequestModel c;
    public final /* synthetic */ String[] d;

    public b(boolean z, String str, AEGTMtopRequestModel aEGTMtopRequestModel, String[] strArr) {
        this.a = z;
        this.b = str;
        this.c = aEGTMtopRequestModel;
        this.d = strArr;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [com.aliexpress.traffic.sdk.model.PPCSmartNavigationResult] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.aliexpress.traffic.sdk.model.PPCSmartNavigationResult] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // java.util.concurrent.Callable
    public final PPCSmartNavigationResult call() throws Exception {
        String str;
        PPCSmartNavigationResult pPCSmartNavigationResult;
        com.alibaba.aliexpress.gundam.ocean.netscene.d dVar;
        l lVar;
        PPCSmartNavigationResult pPCSmartNavigationResult2;
        com.alibaba.aliexpress.gundam.ocean.netscene.d dVar2;
        l lVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1331589639")) {
            return (PPCSmartNavigationResult) iSurgeon.surgeon$dispatch("-1331589639", new Object[]{this});
        }
        boolean z = this.a;
        StringBuilder sbA = androidx.appcompat.view.a.a("handleSmartNavigate start,", z ? "asyncGetPPCDynamicRouteUrl" : "asyncGetPPCDynamicRouteUrlByNoSignRequest", ",threadName:");
        sbA.append(Thread.currentThread().getName());
        o71.c.a("PPCManager2", sbA.toString());
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ?? r3 = 0;
        String[] strArr = this.d;
        ?? r8 = this.b;
        AEGTMtopRequestModel aEGTMtopRequestModel = this.c;
        try {
            try {
                if (z) {
                    PPCSmartNavigationRequest pPCSmartNavigationRequest = new PPCSmartNavigationRequest(r8, aEGTMtopRequestModel.getApiName(), aEGTMtopRequestModel.getApiVersionStr());
                    pPCSmartNavigationResult2 = (PPCSmartNavigationResult) pPCSmartNavigationRequest.request();
                    com.alibaba.aliexpress.gundam.ocean.netscene.b bVar = ((e) pPCSmartNavigationRequest).rr;
                    r8 = pPCSmartNavigationResult2;
                    if (bVar != null && (dVar2 = bVar.b) != null && (lVar2 = dVar2.b) != null) {
                        r8 = pPCSmartNavigationResult2;
                        r8 = pPCSmartNavigationResult2;
                        strArr[0] = lVar2.n;
                        r8 = pPCSmartNavigationResult2;
                    }
                } else {
                    PPCNoSignSmartNavigationRequest pPCNoSignSmartNavigationRequest = new PPCNoSignSmartNavigationRequest(r8, aEGTMtopRequestModel.getApiName(), aEGTMtopRequestModel.getApiVersionStr());
                    pPCSmartNavigationResult = (PPCSmartNavigationResult) pPCNoSignSmartNavigationRequest.request();
                    com.alibaba.aliexpress.gundam.ocean.netscene.b bVar2 = ((e) pPCNoSignSmartNavigationRequest).rr;
                    r8 = pPCSmartNavigationResult;
                    if (bVar2 != null && (dVar = bVar2.b) != null && (lVar = dVar.b) != null) {
                        r8 = pPCSmartNavigationResult;
                        r8 = pPCSmartNavigationResult;
                        strArr[0] = lVar.n;
                        r8 = pPCSmartNavigationResult;
                    }
                }
                r8 = pPCSmartNavigationResult;
                r8 = pPCSmartNavigationResult;
                r8 = pPCSmartNavigationResult;
                r8 = pPCSmartNavigationResult2;
                r8 = pPCSmartNavigationResult2;
                r8 = pPCSmartNavigationResult2;
                r3 = r8;
                o71.c.a("PPCManager2", "handleSmartNavigate end,cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                return r3;
            } catch (GdmBaseException e) {
                e = e;
                o71.c.b("PPCManager2", e.getMessage());
                HashMap map = new HashMap();
                map.put("errorMsg", e.getMessage());
                if (z) {
                    str = "PPCManager_asyncGetPPCDynamicRouteUrl";
                } else {
                    str = "PPCManager_asyncGetPPCDynamicRouteUrlByNoSignRequest";
                }
                j.g(str, map);
                return r3;
            }
        } catch (GdmBaseException e2) {
            e = e2;
            r3 = r8;
            o71.c.b("PPCManager2", e.getMessage());
            HashMap map2 = new HashMap();
            map2.put("errorMsg", e.getMessage());
            if (z) {
                str = "PPCManager_asyncGetPPCDynamicRouteUrl";
            } else {
                str = "PPCManager_asyncGetPPCDynamicRouteUrlByNoSignRequest";
            }
            j.g(str, map2);
            return r3;
        }
    }
}
