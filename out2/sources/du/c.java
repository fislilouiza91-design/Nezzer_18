package du;

import com.alibaba.aliexpress.featuremanager.p;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c b = new c();
    public static final AtomicReference<b> a = new AtomicReference<>(null);

    @Nullable
    public final b a() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-418878074")) {
            return (b) iSurgeon.surgeon$dispatch("-418878074", new Object[]{this});
        }
        AtomicReference<b> atomicReference = a;
        b bVar = atomicReference.get();
        if (bVar != null) {
            return bVar;
        }
        if (!b()) {
            System.err.println("AeDaiWrapperServiceFinder, isAIModuleInstalled false, return null");
            return null;
        }
        synchronized (this) {
            try {
                if (atomicReference.get() == null) {
                    try {
                        Object objNewInstance = Class.forName("com.alibaba.aliexpress.feature.aifoundation.AeDaiWrapperServiceImpl").getConstructor(new Class[0]).newInstance(new Object[0]);
                        if (objNewInstance == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.android.ae_dai_wrapper.service.AeDaiWrapperService");
                        }
                        obj = Result.constructor-impl((b) objNewInstance);
                        b bVar2 = Result.isSuccess-impl(obj) ? (b) obj : null;
                        Throwable th = Result.exceptionOrNull-impl(obj);
                        if (th != null) {
                            th.printStackTrace();
                            HashMap map = new HashMap();
                            map.put("isAab", dh0.a.a() ? "1" : "0");
                            AtomicBoolean atomicBoolean = com.aliexpress.module.launcher.monitor.d.b;
                            i.e(com.aliexpress.module.launcher.monitor.d.a.a, "StartupPerfMgr.getInstance()");
                            map.put("installType", android.taobao.windvane.connect.b.f);
                            ke.i.u("AeDaiWrapperService_load_failed", map);
                        }
                        if (bVar2 != null) {
                            AtomicReference<b> atomicReference2 = a;
                            while (!atomicReference2.compareAndSet(null, bVar2) && atomicReference2.get() == null) {
                            }
                            System.out.println((Object) "AeDaiWrapperServiceFinder, find AeDaiWrapperService instance successful");
                        } else {
                            System.err.println("AeDaiWrapperServiceFinder, cannot find AeDaiWrapperService instance");
                        }
                    } catch (Throwable th2) {
                        obj = Result.constructor-impl(g.a(th2));
                    }
                }
                l lVar = l.a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return a.get();
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-916544118")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-916544118", new Object[]{this})).booleanValue();
        }
        if (!dh0.a.a()) {
            return true;
        }
        p.a aVar = p.n;
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        i.e(baseInitApplication, "ApplicationContext.getContext()");
        return aVar.a(baseInitApplication).k("aiFoundation");
    }
}
