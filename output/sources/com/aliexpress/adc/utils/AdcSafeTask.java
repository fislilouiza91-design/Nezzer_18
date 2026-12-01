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

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f15909e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Runnable f15910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f15911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final AdcPageFragment.d f15913d;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final long a(AdcSafeTask$run$1$cost$1 adcSafeTask$run$1$cost$1) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1730477718")) {
                return ((Long) iSurgeon.surgeon$dispatch("1730477718", new Object[]{AdcSafeTask.f15909e, adcSafeTask$run$1$cost$1})).longValue();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            adcSafeTask$run$1$cost$1.invoke();
            return System.currentTimeMillis() - jCurrentTimeMillis;
        }
    }

    public AdcSafeTask(@NotNull Runnable task, @NotNull String tag, boolean z12, @Nullable AdcPageFragment.d dVar) {
        kotlin.jvm.internal.i.f(task, "task");
        kotlin.jvm.internal.i.f(tag, "tag");
        this.f15910a = task;
        this.f15911b = tag;
        this.f15912c = z12;
        this.f15913d = dVar;
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [com.aliexpress.adc.utils.AdcSafeTask$run$1$cost$1] */
    @Override // java.lang.Runnable
    public final void run() {
        Object objM197constructorimpl;
        String str = this.f15911b;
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

                @Override // kv1.a
                public /* bridge */ /* synthetic */ kotlin.l invoke() {
                    invoke2();
                    return kotlin.l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1751485478")) {
                        iSurgeon2.surgeon$dispatch("-1751485478", new Object[]{this});
                    } else {
                        this.$this_runCatching.f15910a.run();
                    }
                }
            });
            d.f15923a.u("task: " + str + ",run main :" + this.f15912c + ",  cost: " + jA + " ms");
            objM197constructorimpl = Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
        if (thM200exceptionOrNullimpl != null) {
            AdcPageFragment.d dVar = this.f15913d;
            if (dVar != null) {
                dVar.a(thM200exceptionOrNullimpl);
            }
            com.aliexpress.service.utils.l.c("AdcSafeTask", String.valueOf(thM200exceptionOrNullimpl), new Object[0]);
            com.aliexpress.adc.monitor.i.f15610a.b("AdcSafeTask_" + str, thM200exceptionOrNullimpl);
        }
    }
}
