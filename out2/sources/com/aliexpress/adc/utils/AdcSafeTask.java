package com.aliexpress.adc.utils;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.impl.page.AdcPageFragment;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AdcSafeTask implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a e = new a();

    @NotNull
    public final Runnable a;

    @NotNull
    public final String b;
    public final boolean c;

    @Nullable
    public final AdcPageFragment.d d;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final long a(AdcSafeTask$run$1$cost$1 adcSafeTask$run$1$cost$1) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1730477718")) {
                return ((Long) iSurgeon.surgeon$dispatch("1730477718", new Object[]{AdcSafeTask.e, adcSafeTask$run$1$cost$1})).longValue();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            adcSafeTask$run$1$cost$1.invoke();
            return System.currentTimeMillis() - jCurrentTimeMillis;
        }
    }

    public AdcSafeTask(@NotNull Runnable runnable, @NotNull String str, boolean z, @Nullable AdcPageFragment.d dVar) {
        kotlin.jvm.internal.i.f(runnable, "task");
        kotlin.jvm.internal.i.f(str, "tag");
        this.a = runnable;
        this.b = str;
        this.c = z;
        this.d = dVar;
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [com.aliexpress.adc.utils.AdcSafeTask$run$1$cost$1] */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        String str = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5881933")) {
            iSurgeon.surgeon$dispatch("-5881933", new Object[]{this});
            return;
        }
        try {
            long jA = a.a(new kv1.a<kotlin.l>() { // from class: com.aliexpress.adc.utils.AdcSafeTask$run$1$cost$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m49invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m49invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1751485478")) {
                        iSurgeon2.surgeon$dispatch("-1751485478", new Object[]{this});
                    } else {
                        this.$this_runCatching.a.run();
                    }
                }
            });
            d.a.u("task: " + str + ",run main :" + this.c + ",  cost: " + jA + " ms");
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            AdcPageFragment.d dVar = this.d;
            if (dVar != null) {
                dVar.a(th2);
            }
            com.aliexpress.service.utils.l.c("AdcSafeTask", String.valueOf(th2), new Object[0]);
            com.aliexpress.adc.monitor.i.a.b("AdcSafeTask_" + str, th2);
        }
    }
}
