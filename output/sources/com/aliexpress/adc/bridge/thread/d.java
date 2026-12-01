package com.aliexpress.adc.bridge.thread;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.AdcSafeTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f15414a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ThreadPoolExecutor f15415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final ThreadPoolExecutor f15416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final ThreadPoolExecutor f15417d;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15418a;

        static {
            int[] iArr = new int[Priority.values().length];
            try {
                iArr[Priority.HIGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Priority.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Priority.LOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15418a = iArr;
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 5, 60L, timeUnit, new LinkedBlockingQueue(), new c(Priority.HIGH.getValue(), "adc-high-thread"));
        threadPoolExecutor.prestartCoreThread();
        f15415b = threadPoolExecutor;
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(2, 3, 60L, timeUnit, new LinkedBlockingQueue(), new c(Priority.MEDIUM.getValue(), "adc-middle-thread"));
        threadPoolExecutor2.prestartCoreThread();
        f15416c = threadPoolExecutor2;
        ThreadPoolExecutor threadPoolExecutor3 = new ThreadPoolExecutor(1, 2, 60L, timeUnit, new LinkedBlockingQueue(), new c(Priority.LOW.getValue(), "adc-low-thread"));
        threadPoolExecutor3.prestartCoreThread();
        f15417d = threadPoolExecutor3;
    }

    public final void a(AdcSafeTask adcSafeTask, Priority priority) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "743140330")) {
            iSurgeon.surgeon$dispatch("743140330", new Object[]{this, adcSafeTask, priority});
            return;
        }
        int i12 = a.f15418a[priority.ordinal()];
        if (i12 == 1) {
            f15415b.execute(adcSafeTask);
        } else if (i12 == 2) {
            f15416c.execute(adcSafeTask);
        } else {
            if (i12 != 3) {
                return;
            }
            f15417d.execute(adcSafeTask);
        }
    }

    public final void b(@NotNull AdcSafeTask adcSafeTask) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-30510567")) {
            iSurgeon.surgeon$dispatch("-30510567", new Object[]{this, adcSafeTask});
        } else {
            a(adcSafeTask, Priority.HIGH);
        }
    }

    public final void c(@NotNull AdcSafeTask adcSafeTask) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1389907852")) {
            iSurgeon.surgeon$dispatch("-1389907852", new Object[]{this, adcSafeTask});
        } else {
            a(adcSafeTask, Priority.MEDIUM);
        }
    }
}
