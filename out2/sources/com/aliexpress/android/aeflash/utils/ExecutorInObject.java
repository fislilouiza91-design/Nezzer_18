package com.aliexpress.android.aeflash.utils;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.monitor.page.AndroidPage$onLeave$1;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ExecutorInObject {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final ExecutorInObject a = new ExecutorInObject();

    @NotNull
    public static final ArrayList<ExecutorService> b = new ArrayList<>();

    @NotNull
    public static final ConcurrentHashMap<Integer, ExecutorService> c = new ConcurrentHashMap<>();

    static {
        int i = 0;
        do {
            i++;
            b.add(Executors.newSingleThreadScheduledExecutor(h.a.a));
        } while (i < 3);
    }

    public static void a(AndroidPage$onLeave$1 androidPage$onLeave$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1891558114")) {
            iSurgeon.surgeon$dispatch("1891558114", new Object[]{androidPage$onLeave$1});
        } else {
            androidPage$onLeave$1.invoke();
        }
    }

    public static void d(Activity activity, AndroidPage$onLeave$1 androidPage$onLeave$1) {
        ExecutorInObject executorInObject = a;
        ExecutorInObject$runTaskSafeWithFinish$1 executorInObject$runTaskSafeWithFinish$1 = new l<Throwable, kotlin.l>() { // from class: com.aliexpress.android.aeflash.utils.ExecutorInObject$runTaskSafeWithFinish$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final void invoke(@NotNull Throwable th) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "609249676")) {
                    iSurgeon.surgeon$dispatch("609249676", new Object[]{this, th});
                } else {
                    kotlin.jvm.internal.i.f(th, "it");
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return kotlin.l.a;
            }
        };
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1706515997")) {
            iSurgeon.surgeon$dispatch("1706515997", new Object[]{executorInObject, activity, androidPage$onLeave$1, executorInObject$runTaskSafeWithFinish$1});
            return;
        }
        kotlin.jvm.internal.i.f(executorInObject$runTaskSafeWithFinish$1, "failure");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1860739990")) {
            iSurgeon2.surgeon$dispatch("1860739990", new Object[]{executorInObject, activity, androidPage$onLeave$1, executorInObject$runTaskSafeWithFinish$1});
        } else {
            try {
                executorInObject.c(activity, androidPage$onLeave$1);
            } catch (Throwable th) {
                executorInObject$runTaskSafeWithFinish$1.invoke(th);
            }
        }
        executorInObject.b(activity);
    }

    public final void b(@NotNull final Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-764580439")) {
            iSurgeon.surgeon$dispatch("-764580439", new Object[]{this, obj});
            return;
        }
        obj.hashCode();
        b.c(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeflash.utils.ExecutorInObject$finish$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m199invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m199invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-673137761")) {
                    iSurgeon2.surgeon$dispatch("-673137761", new Object[]{this});
                } else {
                    e eVar = e.a;
                    eVar.b(eVar.d(), kotlin.jvm.internal.i.l(obj, "Any.finish and hashCode is "));
                }
            }
        });
        ConcurrentHashMap<Integer, ExecutorService> concurrentHashMap = c;
        if (concurrentHashMap == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
        }
    }

    public final void c(@NotNull Activity activity, @NotNull AndroidPage$onLeave$1 androidPage$onLeave$1) {
        ExecutorService executorService;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227255331")) {
            iSurgeon.surgeon$dispatch("-1227255331", new Object[]{this, activity, androidPage$onLeave$1});
            return;
        }
        final int iHashCode = activity.hashCode();
        b.c(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeflash.utils.ExecutorInObject$runTask$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m200invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m200invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1290532510")) {
                    iSurgeon2.surgeon$dispatch("-1290532510", new Object[]{this});
                } else {
                    e eVar = e.a;
                    eVar.b(eVar.d(), kotlin.jvm.internal.i.l(Integer.valueOf(iHashCode), "Any.runTask and hashCode is "));
                }
            }
        });
        ConcurrentHashMap<Integer, ExecutorService> concurrentHashMap = c;
        ExecutorService executorService2 = concurrentHashMap.get(Integer.valueOf(iHashCode));
        if (executorService2 == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "253371738")) {
                executorService = (ExecutorService) iSurgeon2.surgeon$dispatch("253371738", new Object[]{a});
            } else {
                ExecutorService executorService3 = b.get((int) (System.currentTimeMillis() % ((long) 3)));
                kotlin.jvm.internal.i.e(executorService3, "ExecutorsList[randomInt]");
                executorService = executorService3;
            }
            executorService2 = executorService;
            concurrentHashMap.put(Integer.valueOf(iHashCode), executorService2);
        }
        kotlin.jvm.internal.i.e(executorService2, "ExecutorsMap[this]\n     … it\n                    }");
        executorService2.submit((Runnable) new androidx.core.app.a(androidPage$onLeave$1, 2));
    }
}
