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

    @NotNull
    public static final d a = new d();

    @NotNull
    public static final ThreadPoolExecutor b;

    @NotNull
    public static final ThreadPoolExecutor c;

    @NotNull
    public static final ThreadPoolExecutor d;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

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
            a = iArr;
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 5, 60L, timeUnit, new LinkedBlockingQueue(), new c(Priority.HIGH.getValue(), "adc-high-thread"));
        threadPoolExecutor.prestartCoreThread();
        b = threadPoolExecutor;
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(2, 3, 60L, timeUnit, new LinkedBlockingQueue(), new c(Priority.MEDIUM.getValue(), "adc-middle-thread"));
        threadPoolExecutor2.prestartCoreThread();
        c = threadPoolExecutor2;
        ThreadPoolExecutor threadPoolExecutor3 = new ThreadPoolExecutor(1, 2, 60L, timeUnit, new LinkedBlockingQueue(), new c(Priority.LOW.getValue(), "adc-low-thread"));
        threadPoolExecutor3.prestartCoreThread();
        d = threadPoolExecutor3;
    }

    public final void a(AdcSafeTask adcSafeTask, Priority priority) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "743140330")) {
            iSurgeon.surgeon$dispatch("743140330", new Object[]{this, adcSafeTask, priority});
            return;
        }
        int i = a.a[priority.ordinal()];
        if (i == 1) {
            b.execute(adcSafeTask);
        } else if (i == 2) {
            c.execute(adcSafeTask);
        } else {
            if (i != 3) {
                return;
            }
            d.execute(adcSafeTask);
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
