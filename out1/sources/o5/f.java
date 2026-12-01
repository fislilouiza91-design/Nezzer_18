package o5;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Comparator;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends ThreadPoolExecutor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicLong f15026a = new AtomicLong(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f15027b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f15028c = new b();

    public class a implements ThreadFactory {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f15029a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(@NonNull Runnable runnable) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "798508113") ? (Thread) iSurgeon.surgeon$dispatch("798508113", new Object[]{this, runnable}) : new Thread(runnable, a8.a.c(this.f15029a, new StringBuilder("download#")));
        }
    }

    public class b implements Comparator {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int i10 = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1958468137")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1958468137", new Object[]{this, obj, obj2})).intValue();
            }
            if ((obj instanceof g) && (obj2 instanceof g)) {
                g gVar = (g) obj;
                g gVar2 = (g) obj2;
                i10 = gVar.f15030a - gVar2.f15030a;
                if (i10 == 0) {
                    return (int) (gVar.f15032c - gVar2.f15032c);
                }
            }
            return i10;
        }
    }

    public class c implements Comparator {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int i10 = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1950708778")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1950708778", new Object[]{this, obj, obj2})).intValue();
            }
            if ((obj instanceof g) && (obj2 instanceof g)) {
                g gVar = (g) obj;
                g gVar2 = (g) obj2;
                i10 = gVar.f15030a - gVar2.f15030a;
                if (i10 == 0) {
                    return (int) (gVar2.f15032c - gVar.f15032c);
                }
            }
            return i10;
        }
    }

    public f(int i10) {
        super(i10, 128, 3L, TimeUnit.SECONDS, new PriorityBlockingQueue(128, f15028c), f15027b);
        try {
            allowCoreThreadTimeOut(true);
        } catch (Throwable unused) {
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1406742882")) {
            iSurgeon.surgeon$dispatch("-1406742882", new Object[]{this, runnable});
            return;
        }
        try {
            if (runnable instanceof g) {
                ((g) runnable).f15032c = f15026a.getAndIncrement();
            }
            super.execute(runnable);
        } catch (Throwable th2) {
            b5.b.a(n4.a.a(th2));
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-635242936")) {
            iSurgeon.surgeon$dispatch("-635242936", new Object[]{this});
        } else {
            getQueue().clear();
        }
    }
}
