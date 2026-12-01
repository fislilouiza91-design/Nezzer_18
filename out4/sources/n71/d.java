package n71;

import android.os.Process;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.traffic.sdk.http.AEGTMtopRequestModel;
import java.util.HashMap;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        public static final d a = new d();
    }

    public static class b extends Thread {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "375515436")) {
                iSurgeon.surgeon$dispatch("375515436", new Object[]{this});
                return;
            }
            try {
                Process.setThreadPriority(-8);
                o71.c.a("PPCManager2", "UrgentThread start run");
            } catch (Throwable th) {
                HashMap map = new HashMap();
                com.alibaba.sky.auth.user.pojo.a.d(th, map, "errorMsg", "UrgentThread_run", map);
            }
            super.run();
        }
    }

    public static d a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1116715153") ? (d) iSurgeon.surgeon$dispatch("-1116715153", new Object[0]) : a.a;
    }

    public final void b(AEGTMtopRequestModel aEGTMtopRequestModel, String str, t31.a.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2094829771")) {
            iSurgeon.surgeon$dispatch("-2094829771", new Object[]{this, aEGTMtopRequestModel, str, dVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1612340995")) {
            iSurgeon2.surgeon$dispatch("-1612340995", new Object[]{this, str, dVar, aEGTMtopRequestModel});
            return;
        }
        String[] strArr = {""};
        boolean zIsNeedSign = aEGTMtopRequestModel.isNeedSign();
        FutureTask futureTask = new FutureTask(new n71.b(zIsNeedSign, str, aEGTMtopRequestModel, strArr));
        String str2 = zIsNeedSign ? "asyncGetPPCDynamicRouteUrl" : "asyncGetPPCDynamicRouteUrlByNoSignRequest";
        new b(futureTask).start();
        o71.c.a("PPCManager2", "%s, UrgentThread for Mtop FutureTask start".concat(str2));
        new b(new c(str, futureTask, zIsNeedSign, strArr, dVar)).start();
    }
}
