package lx1;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.analysis.abtest.ABTestCenter;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopCallback$MtopFinishListener;
import mtopsdk.mtop.common.MtopFinishEvent;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h implements ix1.b, ix1.a {
    public static boolean e() {
        if (mtopsdk.common.util.d.b().z && Mtop.k) {
            return (ABTestCenter.isTBSpeedEdition("tsEnable") || ABTestCenter.isTBSpeedEdition("preUland")) ? false : true;
        }
        return true;
    }

    @Override // ix1.a
    public final String a(hx1.a aVar) {
        try {
            if (!e()) {
                MtopNetworkProp mtopNetworkProp = aVar.d;
                if (!mtopNetworkProp.streamMode && !mtopNetworkProp.useCache) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (aVar.n.getMtopPrefetch() != null) {
                        mtopsdk.mtop.intf.c mtopPrefetch = aVar.n.getMtopPrefetch();
                        if (!mtopPrefetch.d.get()) {
                            if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                                TBSdkLog.b("mtopsdk.PrefetchDuplexFilter", null, aVar.h + "save prefetch request and get response " + aVar.b.getKey());
                            }
                            if (aVar.c != null) {
                                mtopPrefetch.b = jCurrentTimeMillis;
                                aVar.a.b = jCurrentTimeMillis;
                                ReentrantLock reentrantLock = mtopPrefetch.f;
                                try {
                                    reentrantLock.lock();
                                    mtopPrefetch.d.compareAndSet(false, true);
                                    if (mtopPrefetch.e != null) {
                                        mtopPrefetch.c = jCurrentTimeMillis;
                                        mtopsdk.mtop.intf.c.b(aVar, "TYPE_MERGE", null, mtopPrefetch);
                                        aVar.a.a.remove(aVar.b.getKey());
                                        hx1.a aVar2 = mtopPrefetch.e;
                                        aVar.e = aVar2.e;
                                        aVar.n = aVar2.n;
                                        aVar.g.K1 = true;
                                    }
                                    return "CONTINUE";
                                } finally {
                                    reentrantLock.unlock();
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            TBSdkLog.d("mtopsdk.PrefetchDuplexFilter", aVar.h, "checking after error " + th);
        }
        return "CONTINUE";
    }

    @Override // ix1.b
    public final String b(hx1.a aVar) {
        MtopBuilder mtopBuilder;
        try {
            if (!e() && !aVar.d.streamMode) {
                if (aVar.n.getMtopPrefetch() != null) {
                    aVar.a.c(aVar.n, aVar.b.getKey());
                    return "CONTINUE";
                }
                if (!aVar.d.useCache) {
                    Map<String, String> map = aVar.b.dataParams;
                    boolean zEquals = false;
                    if (map != null && !map.isEmpty() && tx1.c.q.f) {
                        zEquals = TextUtils.equals(map.get(MtopJSBridge.MtopJSParam.IGNORE_PREFETCH), MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                    }
                    if (!zEquals && (mtopBuilder = (MtopBuilder) aVar.a.a.get(aVar.b.getKey())) != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        mtopsdk.mtop.intf.c.b bVarA = ((mtopsdk.mtop.intf.c.C0129c) mtopBuilder.getMtopPrefetch().h).a(aVar.n, mtopBuilder);
                        if (bVarA.a) {
                            try {
                                mtopBuilder.getMtopPrefetch().f.lock();
                                if (!mtopBuilder.getMtopPrefetch().d.get() && mtopBuilder.getMtopPrefetch().e == null) {
                                    mtopBuilder.getMtopPrefetch().e = aVar;
                                    mtopBuilder.getMtopPrefetch().f.unlock();
                                    return "STOP";
                                }
                                mtopBuilder.getMtopPrefetch().f.unlock();
                                if (jCurrentTimeMillis - mtopBuilder.getMtopPrefetch().b <= mtopBuilder.getMtopPrefetch().a) {
                                    mtopsdk.mtop.util.f fVar = aVar.g;
                                    MtopResponse mtopResponse = mtopBuilder.getMtopContext().c;
                                    mtopResponse.setMtopStat(fVar);
                                    mtopsdk.mtop.util.c.b(fVar);
                                    fVar.K1 = true;
                                    MtopFinishEvent mtopFinishEvent = new MtopFinishEvent(mtopResponse);
                                    mtopFinishEvent.seqNo = aVar.h;
                                    fVar.i1 = fx1.a.a("x-s-traceid", mtopResponse.getHeaderFields());
                                    fVar.j1 = fx1.a.a("eagleeye-traceid", mtopResponse.getHeaderFields());
                                    fVar.v = mtopResponse.getRetCode();
                                    fVar.t = mtopResponse.getResponseCode();
                                    fVar.u = mtopResponse.getNetErrorCode();
                                    fVar.y = mtopResponse.getMappingCode();
                                    fVar.j();
                                    mtopsdk.mtop.common.b bVar = aVar.e;
                                    boolean z = aVar.n instanceof MtopBusiness;
                                    if (!z) {
                                        mtopsdk.mtop.util.c.d(fVar);
                                    }
                                    if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                                        TBSdkLog.b("mtopsdk.PrefetchDuplexFilter", null, aVar.h + "hit cache");
                                    }
                                    if (bVar instanceof MtopCallback$MtopFinishListener) {
                                        ((MtopCallback$MtopFinishListener) bVar).onFinished(mtopFinishEvent, aVar.d.reqContext);
                                    }
                                    if (!z) {
                                        mtopsdk.mtop.util.c.c(aVar.g);
                                        fVar.b();
                                    }
                                    mtopBuilder.getMtopPrefetch().c = jCurrentTimeMillis;
                                    mtopsdk.mtop.intf.c.b(aVar, "TYPE_HIT", null, mtopBuilder.getMtopPrefetch());
                                    aVar.a.a.remove(aVar.b.getKey());
                                    return "STOP";
                                }
                                mtopsdk.mtop.intf.c.b(aVar, "TYPE_EXPIRE", null, mtopBuilder.getMtopPrefetch());
                                aVar.a.a.remove(aVar.b.getKey());
                                if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                                    TBSdkLog.b("mtopsdk.PrefetchDuplexFilter", null, aVar.h + "not hit, time expired");
                                    return "CONTINUE";
                                }
                            } catch (Throwable th) {
                                mtopBuilder.getMtopPrefetch().f.unlock();
                                throw th;
                            }
                        } else {
                            mtopsdk.mtop.intf.c.b(aVar, "TYPE_MISS", bVarA.b, mtopBuilder.getMtopPrefetch());
                            if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                                TBSdkLog.b("mtopsdk.PrefetchDuplexFilter", null, aVar.h + "not hit, miss not the same request");
                                return "CONTINUE";
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            TBSdkLog.e("mtopsdk.PrefetchDuplexFilter", aVar.h, "call prefetch filter before error,apiKey=" + aVar.b.getKey(), th2);
        }
        return "CONTINUE";
    }

    @Override // ix1.c
    @NonNull
    public final String getName() {
        return "mtopsdk.PrefetchDuplexFilter";
    }
}
