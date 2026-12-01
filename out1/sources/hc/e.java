package hc;

import android.os.SystemClock;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.task.task.TaskStats;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class e extends d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public GdmOceanNetScene f13748w;

    public e(int i10, com.aliexpress.service.task.task.async.a aVar, GdmOceanNetScene gdmOceanNetScene, b61.b bVar, boolean z10) {
        super(aVar, i10, bVar, z10);
        this.f13748w = gdmOceanNetScene;
        w();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:52:0x0105  */
    /* JADX WARN: Code duplicated, block: B:54:0x011b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0145  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [hc.c] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v14, types: [com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException] */
    /* JADX WARN: Type inference failed for: r10v23 */
    public void h(d61.f.e eVar) {
        Object objRequest;
        ?? r10;
        GdmOceanNetScene gdmOceanNetScene;
        ?? cVar;
        GdmOceanNetScene gdmOceanNetScene2;
        c cVar2;
        GdmOceanNetScene gdmOceanNetScene3;
        TaskStats taskStats = ((b61.d) this).j;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-418773988")) {
            iSurgeon.surgeon$dispatch("-418773988", new Object[]{this, eVar});
            return;
        }
        GdmOceanNetScene gdmOceanNetScene4 = this.f13748w;
        Object e10 = null;
        if (gdmOceanNetScene4 != null) {
            try {
                try {
                    gdmOceanNetScene4.setTaskStats(taskStats);
                    taskStats.netsceneRequestTime = SystemClock.uptimeMillis();
                    objRequest = this.f13748w.request();
                    try {
                        l.e("GdmOceanRequestTask", "AsyncReq: begin callback", new Object[0]);
                        GdmOceanNetScene gdmOceanNetScene5 = this.f13748w;
                        if (gdmOceanNetScene5 != null && gdmOceanNetScene5.isDelayUnregisterLister()) {
                            com.alibaba.aliexpress.gundam.ocean.mtop.e.a().d(this.f13748w);
                        }
                    } catch (GdmBaseException e11) {
                        e = e11;
                        if (e.isNeedRefreshToken()) {
                            taskStats.isSessionExpired = true;
                            if (com.alibaba.aliexpress.gundam.ocean.mtop.b.c()) {
                                try {
                                    l.e("GdmOceanRequestTask", this + " 401 retry request begin", new Object[0]);
                                    objRequest = this.f13748w.request();
                                    l.e("GdmOceanRequestTask", this + " 401 retry request success", new Object[0]);
                                } catch (GdmBaseException e12) {
                                    e10 = e12;
                                    l.c("GdmOceanRequestTask", this + " 401 retry request failed GdmBaseException: " + e10, new Object[0]);
                                } catch (Exception e13) {
                                    l.c("GdmOceanRequestTask", this + " 401 retry request failed Exception: " + e13, new Object[0]);
                                }
                            } else {
                                e10 = e;
                            }
                        } else {
                            e10 = e;
                        }
                        GdmOceanNetScene gdmOceanNetScene6 = this.f13748w;
                        if (gdmOceanNetScene6 != null && gdmOceanNetScene6.isDelayUnregisterLister()) {
                        }
                        Object obj = e10;
                        e10 = objRequest;
                        r10 = obj;
                        taskStats.netsceneRequestEndTime = SystemClock.uptimeMillis();
                        if (e10 != null) {
                            cVar2 = new c();
                            cVar2.g(e10);
                            gdmOceanNetScene3 = this.f13748w;
                            if (gdmOceanNetScene3 != null) {
                                cVar2.h(gdmOceanNetScene3.getResponseHeader());
                                cVar2.f(this.f13748w.rr.f7837b.f7841b);
                            }
                            j(true, cVar2);
                            return;
                        }
                        gdmOceanNetScene = this.f13748w;
                        if (gdmOceanNetScene == null) {
                        }
                        cVar = new c();
                        cVar.e(r10);
                        gdmOceanNetScene2 = this.f13748w;
                        if (gdmOceanNetScene2 != null) {
                            cVar.h(gdmOceanNetScene2.getResponseHeader());
                            cVar.f(this.f13748w.rr.f7837b.f7841b);
                        }
                        j(false, (c) cVar);
                    }
                } catch (GdmBaseException e14) {
                    e = e14;
                    objRequest = null;
                }
                Object obj2 = e10;
                e10 = objRequest;
                r10 = obj2;
                taskStats.netsceneRequestEndTime = SystemClock.uptimeMillis();
            } catch (Throwable th2) {
                GdmOceanNetScene gdmOceanNetScene7 = this.f13748w;
                if (gdmOceanNetScene7 != null && gdmOceanNetScene7.isDelayUnregisterLister()) {
                    com.alibaba.aliexpress.gundam.ocean.mtop.e.a().d(this.f13748w);
                }
                throw th2;
            }
        } else {
            r10 = 0;
        }
        if (e10 != null) {
            cVar2 = new c();
            cVar2.g(e10);
            gdmOceanNetScene3 = this.f13748w;
            if (gdmOceanNetScene3 != null) {
                cVar2.h(gdmOceanNetScene3.getResponseHeader());
                cVar2.f(this.f13748w.rr.f7837b.f7841b);
            }
            j(true, cVar2);
            return;
        }
        gdmOceanNetScene = this.f13748w;
        if (gdmOceanNetScene == null && gdmOceanNetScene.getDataVerifier() != null && !this.f13748w.getDataVerifier().a()) {
            l.a("GdmOceanRequestTask", " verifyData not pass", new Object[0]);
            return;
        }
        cVar = new c();
        cVar.e(r10);
        gdmOceanNetScene2 = this.f13748w;
        if (gdmOceanNetScene2 != null) {
            cVar.h(gdmOceanNetScene2.getResponseHeader());
            cVar.f(this.f13748w.rr.f7837b.f7841b);
        }
        j(false, (c) cVar);
    }

    public final com.alibaba.aliexpress.gundam.ocean.netscene.e v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1858353488") ? (com.alibaba.aliexpress.gundam.ocean.netscene.e) iSurgeon.surgeon$dispatch("-1858353488", new Object[]{this}) : this.f13748w;
    }

    public final void w() {
        GdmOceanNetScene gdmOceanNetScene;
        com.alibaba.aliexpress.gundam.ocean.netscene.b bVar;
        com.alibaba.aliexpress.gundam.ocean.netscene.c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-589384888")) {
            iSurgeon.surgeon$dispatch("-589384888", new Object[]{this});
            return;
        }
        BusinessResult businessResultN = n();
        if (businessResultN == null || (gdmOceanNetScene = this.f13748w) == null || (bVar = gdmOceanNetScene.rr) == null || (cVar = bVar.f7836a) == null) {
            return;
        }
        businessResultN.setRequestParams(cVar.d());
    }

    public e(int i10, com.aliexpress.service.task.task.async.a aVar, GdmOceanNetScene gdmOceanNetScene, b61.b bVar) {
        super(aVar, i10, bVar, false);
        this.f13748w = gdmOceanNetScene;
        w();
    }
}
