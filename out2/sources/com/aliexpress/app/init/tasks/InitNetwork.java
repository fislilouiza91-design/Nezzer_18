package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.os.SystemClock;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.module.aekernel.adapter.network.EnvConfig;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0011\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitNetwork;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", InitSecurityBridge.BLANK_STRING, "needRecordInitCost", "()Z", "com/aliexpress/app/init/tasks/InitNetwork$b", "interceptor", "Lcom/aliexpress/app/init/tasks/InitNetwork$b;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "addedInterceptor", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitNetwork extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final String TAG = "Network";

    @NotNull
    private final AtomicBoolean addedInterceptor;

    @NotNull
    private final b interceptor;

    /* JADX INFO: renamed from: com.aliexpress.app.init.tasks.InitNetwork$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final EnvConfig a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1672435456")) {
                return (EnvConfig) iSurgeon.surgeon$dispatch("-1672435456", new Object[]{this});
            }
            za0.g gVar = (za0.g) za0.k.d(za0.g.class);
            if (gVar.x()) {
                return EnvConfig.ONLINE;
            }
            return gVar.n() ? EnvConfig.PREPARE : EnvConfig.TEST;
        }

        @NotNull
        public final com.aliexpress.common.config.EnvConfig b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1235627606")) {
                return (com.aliexpress.common.config.EnvConfig) iSurgeon.surgeon$dispatch("-1235627606", new Object[]{this});
            }
            com.aliexpress.common.config.EnvConfig envConfigH = ((za0.g) za0.k.d(za0.g.class)).h();
            kotlin.jvm.internal.i.e(envConfigH, "getEnvConfig(...)");
            return envConfigH;
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1918097541") ? ((Boolean) iSurgeon.surgeon$dispatch("1918097541", new Object[]{this})).booleanValue() : ((za0.g) za0.k.d(za0.g.class)).v();
        }
    }

    public static final class b implements com.alibaba.aliexpress.gundam.ocean.netscene.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final ConcurrentHashMap<String, Long> a = new ConcurrentHashMap<>();
        public final ConcurrentHashMap<String, Long> b = new ConcurrentHashMap<>();
        public final LinkedHashMap<String, Long> c = new LinkedHashMap<>();
        public final ArrayList d = new ArrayList();
        public final int e = 5;

        public final /* synthetic */ com.alibaba.aliexpress.gundam.ocean.netscene.g interceptRequest(com.alibaba.aliexpress.gundam.ocean.netscene.e eVar) {
            return null;
        }

        public final /* synthetic */ boolean interceptStreamRequest(com.alibaba.aliexpress.gundam.ocean.netscene.e eVar, nc.a aVar) {
            return false;
        }

        public final boolean onPostExecute(com.alibaba.aliexpress.gundam.ocean.netscene.e<?> eVar, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2023165962")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2023165962", new Object[]{this, eVar, obj})).booleanValue();
            }
            return false;
        }

        public final boolean onPostExecuteForStream(com.alibaba.aliexpress.gundam.ocean.netscene.e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1598708601")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1598708601", new Object[]{this, eVar})).booleanValue();
            }
            return false;
        }

        public final boolean onPreExecute(com.alibaba.aliexpress.gundam.ocean.netscene.e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "124700649")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("124700649", new Object[]{this, eVar})).booleanValue();
            }
            String apiName = eVar.getApiName();
            ConcurrentHashMap<String, Long> concurrentHashMap = this.a;
            if (concurrentHashMap.size() < this.e && !concurrentHashMap.containsKey(apiName)) {
                AtomicLong atomicLong = com.aliexpress.module.launcher.monitor.util.b.a;
                concurrentHashMap.put(apiName, Long.valueOf(SystemClock.elapsedRealtime()));
                ArrayList arrayList = this.d;
                kotlin.jvm.internal.i.c(apiName);
                arrayList.add(apiName);
            }
            return false;
        }

        public final boolean onPostExecute(com.alibaba.aliexpress.gundam.ocean.netscene.e<?> eVar, ec.f fVar) {
            LinkedHashMap<String, Long> linkedHashMap;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1619452229")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1619452229", new Object[]{this, eVar, fVar})).booleanValue();
            }
            ConcurrentHashMap<String, Long> concurrentHashMap = this.b;
            int size = concurrentHashMap.size();
            int i = this.e;
            if (size < i) {
                String apiName = eVar.getApiName();
                ConcurrentHashMap<String, Long> concurrentHashMap2 = this.a;
                if (concurrentHashMap2.containsKey(apiName)) {
                    AtomicLong atomicLong = com.aliexpress.module.launcher.monitor.util.b.a;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    Long l = concurrentHashMap2.get(apiName);
                    kotlin.jvm.internal.i.c(l);
                    concurrentHashMap.put(apiName, Long.valueOf(jElapsedRealtime - l.longValue()));
                }
                if (concurrentHashMap.size() == i) {
                    ArrayList arrayList = this.d;
                    if (arrayList.size() == i) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            linkedHashMap = this.c;
                            if (!zHasNext) {
                                break;
                            }
                            String str = (String) it.next();
                            Long l2 = concurrentHashMap.get(str);
                            kotlin.jvm.internal.i.c(l2);
                            linkedHashMap.put(str, l2);
                        }
                        com.aliexpress.module.launcher.monitor.util.a.b(InitNetwork.TAG, "top " + i + " mtopNetwork cost: " + linkedHashMap, new Object[0]);
                    }
                }
            }
            return false;
        }

        public final boolean onPostExecuteForStream(com.alibaba.aliexpress.gundam.ocean.netscene.e<?> eVar, GdmMtopStreamResponse gdmMtopStreamResponse) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1129931599")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1129931599", new Object[]{this, eVar, gdmMtopStreamResponse})).booleanValue();
            }
            return false;
        }
    }

    public InitNetwork() {
        super(TAG);
        this.interceptor = new b();
        this.addedInterceptor = new AtomicBoolean(false);
    }

    public boolean needRecordInitCost() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1915393928")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1915393928", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "574146535")) {
            iSurgeon.surgeon$dispatch("574146535", new Object[]{this, app, params});
            return;
        }
        if (StartupAB.G().f() || isDebug()) {
            Companion companion = INSTANCE;
            com.alibaba.aliexpress.gundam.init.b.g(app, companion.b(), companion.c(), com.aliexpress.service.utils.u.a(app), new com.aliexpress.module.launcher.biz.task.a());
        } else {
            Companion companion2 = INSTANCE;
            com.alibaba.aliexpress.gundam.init.b.f(app, companion2.b(), companion2.c(), com.aliexpress.service.utils.u.a(app));
        }
        if (com.aliexpress.module.launcher.monitor.util.a.a && this.addedInterceptor.compareAndSet(false, true)) {
            com.alibaba.aliexpress.gundam.ocean.netscene.i.b().a(this.interceptor);
        }
    }
}
