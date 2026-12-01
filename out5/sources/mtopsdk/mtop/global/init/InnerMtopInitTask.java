package mtopsdk.mtop.global.init;

import android.content.Context;
import android.os.Process;
import com.aidc.immortal.b;
import com.braintreepayments.api.c3;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.Objects;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.common.util.d;
import mtopsdk.mtop.domain.EntranceEnum;
import mtopsdk.mtop.features.MtopFeatureManager;
import mtopsdk.mtop.intf.Mtop;
import tx1.a;
import vx1.c;
import zx1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class InnerMtopInitTask implements IExtendMtopInitTask {
    private static final String TAG = "mtopsdk.InnerMtopInitTask";

    @Override // mtopsdk.mtop.global.init.IExtendMtopInitTask, ux1.a
    public void executeCoreTask(a aVar) {
        b bVar = new b();
        boolean z = TBSdkLog.a;
        try {
            TBSdkLog.e = bVar;
        } catch (Throwable unused) {
        }
        Objects.toString(bVar);
        String str = aVar.a;
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g(TAG, null, str + " [executeInitCoreTask]MtopSDK initcore start. ");
        }
        try {
            Mtop mtop = aVar.b;
            MtopFeatureManager.a(1, mtop);
            MtopFeatureManager.a(2, mtop);
            MtopFeatureManager.a(4, mtop);
            MtopFeatureManager.a(5, mtop);
            if (aVar.r == null) {
                aVar.r = new e();
            }
            aVar.t = new c();
            mtopsdk.xstate.b.c(aVar.e);
            mtopsdk.xstate.b.f(str, MtopJSBridge.MtopJSParam.TTID, aVar.k);
            aVar.t.a(aVar.k);
            d.b().d(aVar.e);
            aVar.n = Process.myPid();
            aVar.D = new mx1.b();
            if (aVar.s == null) {
                aVar.s = new ox1.a(aVar.e);
            }
            if (aVar.C == null) {
                Context context = aVar.e;
                mtopsdk.network.impl.a aVar2 = new mtopsdk.network.impl.a();
                aVar2.a = context;
                aVar.C = aVar2;
            }
        } catch (Throwable th) {
            TBSdkLog.e(TAG, null, str + " [executeInitCoreTask]MtopSDK initCore error", th);
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g(TAG, null, str + " [executeInitCoreTask]MtopSDK initCore end");
        }
    }

    @Override // mtopsdk.mtop.global.init.IExtendMtopInitTask, ux1.a
    public void executeExtraTask(a aVar) {
        String str = aVar.a;
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g(TAG, null, str + " [executeInitExtraTask]MtopSDK initExtra start");
        }
        try {
            if (aVar.v) {
                if (rx1.b.c == null) {
                    synchronized (rx1.b.class) {
                        try {
                            if (rx1.b.c == null) {
                                rx1.b.c = new rx1.b();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                rx1.b.c.a(aVar.e, aVar.h);
            }
            tx1.c.q.b(aVar.e);
            gx1.b.c().f(aVar);
            d dVar = tx1.c.r;
            if (dVar.F && dVar.G) {
                String str2 = aVar.b.c;
                if (str2 != null && str2.equals("INNER")) {
                    mtopsdk.instanceconfigs.a.a().c(aVar.e, aVar.h, "", 5000L);
                }
            }
        } catch (Throwable th2) {
            TBSdkLog.e(TAG, null, str + " [executeInitExtraTask] execute MtopSDK initExtraTask error.", th2);
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g(TAG, null, str + " [executeInitExtraTask]MtopSDK initExtra end");
        }
    }

    @Override // mtopsdk.mtop.global.init.IExtendMtopInitTask
    public void executeSignTask(a aVar) {
        ey1.b bVar = aVar.j;
        if (bVar == null) {
            bVar = new ey1.b();
        }
        bVar.l(aVar);
        aVar.d = EntranceEnum.GW_INNER;
        aVar.j = bVar;
        if (c3.d(aVar.h)) {
            aVar.h = bVar.f(aVar.i, null);
        }
    }
}
