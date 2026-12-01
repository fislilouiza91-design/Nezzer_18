package c20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.util.pool.TaskPriority;
import com.aliexpress.android.aesearch.srp.util.pool.TaskState;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import d61.f;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @NotNull
    public static final AtomicInteger b;

    @NotNull
    public static final d c;

    @NotNull
    public static final ThreadPoolExecutor d;

    public static final class a implements ThreadFactory {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AtomicInteger a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        @NotNull
        public final Thread newThread(@NotNull Runnable runnable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1768750388")) {
                return (Thread) iSurgeon.surgeon$dispatch("1768750388", new Object[]{this, runnable});
            }
            i.f(runnable, "r");
            Thread thread = new Thread(runnable, a8.a.c(this.a, new StringBuilder("search-pool-worker-")));
            thread.setDaemon(false);
            return thread;
        }
    }

    /* JADX INFO: renamed from: c20.b$b, reason: collision with other inner class name */
    public static final class RunnableC0009b implements Runnable, Comparable<RunnableC0009b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final c20.a a;

        public RunnableC0009b(@NotNull c20.a aVar) {
            this.a = aVar;
        }

        @NotNull
        public final c20.a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1051583768") ? (c20.a) iSurgeon.surgeon$dispatch("1051583768", new Object[]{this}) : this.a;
        }

        @Override // java.lang.Comparable
        public final int compareTo(RunnableC0009b runnableC0009b) {
            RunnableC0009b runnableC0009b2 = runnableC0009b;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "774620205")) {
                return ((Integer) iSurgeon.surgeon$dispatch("774620205", new Object[]{this, runnableC0009b2})).intValue();
            }
            i.f(runnableC0009b2, CyPrCtPickerV2ResultParams.TYPE_OTHER);
            return this.a.compareTo(runnableC0009b2.a);
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "905427868")) {
                iSurgeon.surgeon$dispatch("905427868", new Object[]{this});
                return;
            }
            c20.a aVar = this.a;
            AtomicReference<TaskState> atomicReferenceI = aVar.i();
            TaskState taskState = TaskState.QUEUED;
            TaskState taskState2 = TaskState.RUNNING;
            while (!atomicReferenceI.compareAndSet(taskState, taskState2)) {
                if (atomicReferenceI.get() != taskState) {
                    b.c.c(aVar.d());
                    return;
                }
            }
            Thread threadCurrentThread = Thread.currentThread();
            int priority = threadCurrentThread.getPriority();
            threadCurrentThread.setPriority(aVar.h().getThreadPriority());
            try {
                aVar.b().run();
                threadCurrentThread.setPriority(priority);
                AtomicReference<TaskState> atomicReferenceI2 = aVar.i();
                TaskState taskState3 = TaskState.RUNNING;
                TaskState taskState4 = TaskState.COMPLETED;
                while (!atomicReferenceI2.compareAndSet(taskState3, taskState4) && atomicReferenceI2.get() == taskState3) {
                }
            } catch (Exception e) {
                aVar.d();
                aVar.j();
                b.a(aVar, e);
                threadCurrentThread.setPriority(priority);
                AtomicReference<TaskState> atomicReferenceI3 = aVar.i();
                TaskState taskState5 = TaskState.RUNNING;
                TaskState taskState6 = TaskState.COMPLETED;
                while (!atomicReferenceI3.compareAndSet(taskState5, taskState6) && atomicReferenceI3.get() == taskState5) {
                }
            } finally {
                threadCurrentThread.setPriority(priority);
                AtomicReference<TaskState> atomicReferenceI4 = aVar.i();
                TaskState taskState7 = TaskState.RUNNING;
                TaskState taskState8 = TaskState.COMPLETED;
                while (!atomicReferenceI4.compareAndSet(taskState7, taskState8) && atomicReferenceI4.get() == taskState7) {
                }
                b.c.c(aVar.d());
            }
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TaskState.values().length];
            iArr[TaskState.QUEUED.ordinal()] = 1;
            iArr[TaskState.RUNNING.ordinal()] = 2;
            a = iArr;
        }
    }

    static {
        int i = f.d + 1;
        b = new AtomicInteger(0);
        c = new d();
        d = new ThreadPoolExecutor(i, i * 2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a());
    }

    public static final void a(c20.a aVar, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2094892792")) {
            iSurgeon.surgeon$dispatch("-2094892792", new Object[]{a, aVar, exc});
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("taskId", String.valueOf(aVar.d()));
        String strJ = aVar.j();
        if (strJ != null) {
            linkedHashMap.put("tag", strJ);
        }
        linkedHashMap.put("priority", aVar.h().name());
        String name = Thread.currentThread().getName();
        i.e(name, "currentThread().name");
        linkedHashMap.put("thread", name);
        qx.a.a.a("Page_ProductList", "30002", "SearchThreadPool task failed: " + exc.getClass().getSimpleName() + ": " + exc.getMessage(), linkedHashMap);
    }

    public final void b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "819245087")) {
            ((Integer) iSurgeon.surgeon$dispatch("819245087", new Object[]{this, str})).getClass();
            return;
        }
        Iterator<T> it = c.a(str).iterator();
        while (it.hasNext()) {
            a.d((c20.a) it.next());
        }
    }

    public final boolean c(@NotNull c20.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1680317830") ? ((Boolean) iSurgeon.surgeon$dispatch("-1680317830", new Object[]{this, aVar})).booleanValue() : d(aVar);
    }

    public final boolean d(c20.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-667289945")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-667289945", new Object[]{this, aVar})).booleanValue();
        }
        TaskState taskState = aVar.i().get();
        int i = taskState == null ? -1 : c.a[taskState.ordinal()];
        if (i == 1) {
            AtomicReference<TaskState> atomicReferenceI = aVar.i();
            TaskState taskState2 = TaskState.QUEUED;
            TaskState taskState3 = TaskState.CANCELLED;
            while (!atomicReferenceI.compareAndSet(taskState2, taskState3)) {
                if (atomicReferenceI.get() != taskState2) {
                    return false;
                }
            }
            c.c(aVar.d());
            return true;
        }
        if (i != 2) {
            return false;
        }
        AtomicReference<TaskState> atomicReferenceI2 = aVar.i();
        TaskState taskState4 = TaskState.RUNNING;
        TaskState taskState5 = TaskState.CANCELLED;
        while (!atomicReferenceI2.compareAndSet(taskState4, taskState5)) {
            if (atomicReferenceI2.get() != taskState4) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final c20.c e(@NotNull TaskPriority taskPriority, @Nullable String str, @NotNull Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "104030659")) {
            return (c20.c) iSurgeon.surgeon$dispatch("104030659", new Object[]{this, taskPriority, str, runnable});
        }
        i.f(taskPriority, "priority");
        c20.a aVar = new c20.a(b.getAndIncrement(), taskPriority, str, runnable);
        c.b(aVar);
        d.execute(new RunnableC0009b(aVar));
        return new c20.c(aVar, this);
    }
}
