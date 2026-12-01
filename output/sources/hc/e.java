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
    public GdmOceanNetScene f54547w;

    public e(int i12, com.aliexpress.service.task.task.async.a aVar, GdmOceanNetScene gdmOceanNetScene, b61.b bVar, boolean z12) {
        super(aVar, i12, bVar, z12);
        this.f54547w = gdmOceanNetScene;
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
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // b61.d
    public void h(d61.f.e eVar) {
        Object objRequest;
        ?? r12;
        GdmOceanNetScene gdmOceanNetScene;
        ?? cVar;
        GdmOceanNetScene gdmOceanNetScene2;
        c cVar2;
        GdmOceanNetScene gdmOceanNetScene3;
        TaskStats taskStats = this.f5652j;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-418773988")) {
            iSurgeon.surgeon$dispatch("-418773988", new Object[]{this, eVar});
            return;
        }
        GdmOceanNetScene gdmOceanNetScene4 = this.f54547w;
        Object e12 = null;
        if (gdmOceanNetScene4 != null) {
            try {
                try {
                    gdmOceanNetScene4.setTaskStats(taskStats);
                    taskStats.netsceneRequestTime = SystemClock.uptimeMillis();
                    objRequest = this.f54547w.request();
                    try {
                        l.e("GdmOceanRequestTask", "AsyncReq: begin callback", new Object[0]);
                        GdmOceanNetScene gdmOceanNetScene5 = this.f54547w;
                        if (gdmOceanNetScene5 != null && gdmOceanNetScene5.isDelayUnregisterLister()) {
                            com.alibaba.aliexpress.gundam.ocean.mtop.e.a().d(this.f54547w);
                        }
                    } catch (GdmBaseException e13) {
                        e = e13;
                        if (e.isNeedRefreshToken()) {
                            taskStats.isSessionExpired = true;
                            if (com.alibaba.aliexpress.gundam.ocean.mtop.b.c()) {
                                try {
                                    l.e("GdmOceanRequestTask", this + " 401 retry request begin", new Object[0]);
                                    objRequest = this.f54547w.request();
                                    l.e("GdmOceanRequestTask", this + " 401 retry request success", new Object[0]);
                                } catch (GdmBaseException e14) {
                                    e12 = e14;
                                    l.c("GdmOceanRequestTask", this + " 401 retry request failed GdmBaseException: " + e12, new Object[0]);
                                } catch (Exception e15) {
                                    l.c("GdmOceanRequestTask", this + " 401 retry request failed Exception: " + e15, new Object[0]);
                                }
                            } else {
                                e12 = e;
                            }
                        } else {
                            e12 = e;
                        }
                        GdmOceanNetScene gdmOceanNetScene6 = this.f54547w;
                        if (gdmOceanNetScene6 != null && gdmOceanNetScene6.isDelayUnregisterLister()) {
                        }
                        Object obj = e12;
                        e12 = objRequest;
                        r12 = obj;
                        taskStats.netsceneRequestEndTime = SystemClock.uptimeMillis();
                        if (e12 != null) {
                            cVar2 = new c();
                            cVar2.g(e12);
                            gdmOceanNetScene3 = this.f54547w;
                            if (gdmOceanNetScene3 != null) {
                                cVar2.h(gdmOceanNetScene3.getResponseHeader());
                                cVar2.f(this.f54547w.f9950rr.f9943b.f9947b);
                            }
                            j(true, cVar2);
                            return;
                        }
                        gdmOceanNetScene = this.f54547w;
                        if (gdmOceanNetScene == null) {
                        }
                        cVar = new c();
                        cVar.e(r12);
                        gdmOceanNetScene2 = this.f54547w;
                        if (gdmOceanNetScene2 != null) {
                            cVar.h(gdmOceanNetScene2.getResponseHeader());
                            cVar.f(this.f54547w.f9950rr.f9943b.f9947b);
                        }
                        j(false, cVar);
                    }
                } catch (GdmBaseException e16) {
                    e = e16;
                    objRequest = null;
                }
                Object obj2 = e12;
                e12 = objRequest;
                r12 = obj2;
                taskStats.netsceneRequestEndTime = SystemClock.uptimeMillis();
            } catch (Throwable th2) {
                GdmOceanNetScene gdmOceanNetScene7 = this.f54547w;
                if (gdmOceanNetScene7 != null && gdmOceanNetScene7.isDelayUnregisterLister()) {
                    com.alibaba.aliexpress.gundam.ocean.mtop.e.a().d(this.f54547w);
                }
                throw th2;
            }
        } else {
            r12 = 0;
        }
        if (e12 != null) {
            cVar2 = new c();
            cVar2.g(e12);
            gdmOceanNetScene3 = this.f54547w;
            if (gdmOceanNetScene3 != null) {
                cVar2.h(gdmOceanNetScene3.getResponseHeader());
                cVar2.f(this.f54547w.f9950rr.f9943b.f9947b);
            }
            j(true, cVar2);
            return;
        }
        gdmOceanNetScene = this.f54547w;
        if (gdmOceanNetScene == null && gdmOceanNetScene.getDataVerifier() != null && !this.f54547w.getDataVerifier().a()) {
            l.a("GdmOceanRequestTask", " verifyData not pass", new Object[0]);
            return;
        }
        cVar = new c();
        cVar.e(r12);
        gdmOceanNetScene2 = this.f54547w;
        if (gdmOceanNetScene2 != null) {
            cVar.h(gdmOceanNetScene2.getResponseHeader());
            cVar.f(this.f54547w.f9950rr.f9943b.f9947b);
        }
        j(false, cVar);
    }

    public final com.alibaba.aliexpress.gundam.ocean.netscene.e v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1858353488") ? (com.alibaba.aliexpress.gundam.ocean.netscene.e) iSurgeon.surgeon$dispatch("-1858353488", new Object[]{this}) : this.f54547w;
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
        if (businessResultN == null || (gdmOceanNetScene = this.f54547w) == null || (bVar = gdmOceanNetScene.f9950rr) == null || (cVar = bVar.f9942a) == null) {
            return;
        }
        businessResultN.setRequestParams(cVar.d());
    }

    public e(int i12, com.aliexpress.service.task.task.async.a aVar, GdmOceanNetScene gdmOceanNetScene, b61.b bVar) {
        super(aVar, i12, bVar, false);
        this.f54547w = gdmOceanNetScene;
        w();
    }
}
