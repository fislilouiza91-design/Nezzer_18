package kotlinx.coroutines.scheduling;

import androidx.emoji2.text.flatbuffer.d;
import aq0.a0;
import ax1.c;
import ax1.g;
import ax1.h;
import ax1.j;
import ax1.l;
import com.taobao.tao.util.OssImageUrlStrategy;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.random.Random;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.internal.c0;
import kotlinx.coroutines.internal.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nCoroutineScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler\n+ 2 Tasks.kt\nkotlinx/coroutines/scheduling/TasksKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 5 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 6 Tasks.kt\nkotlinx/coroutines/scheduling/Task\n+ 7 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler$Worker\n*L\n1#1,1033:1\n285#1:1036\n283#1:1037\n283#1:1038\n285#1:1039\n280#1:1045\n281#1,5:1046\n291#1:1052\n283#1:1053\n284#1:1054\n283#1:1060\n284#1:1061\n280#1:1062\n288#1:1063\n283#1:1064\n283#1:1067\n284#1:1068\n285#1:1069\n93#2:1034\n93#2:1051\n1#3:1035\n28#4,4:1040\n28#4,4:1055\n20#5:1044\n20#5:1059\n90#6:1065\n610#7:1066\n*S KotlinDebug\n*F\n+ 1 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler\n*L\n281#1:1036\n288#1:1037\n289#1:1038\n298#1:1039\n347#1:1045\n375#1:1046,5\n398#1:1052\n445#1:1053\n446#1:1054\n482#1:1060\n483#1:1061\n489#1:1062\n498#1:1063\n498#1:1064\n576#1:1067\n577#1:1068\n578#1:1069\n119#1:1034\n395#1:1051\n347#1:1040,4\n478#1:1055,4\n347#1:1044\n478#1:1059\n515#1:1065\n522#1:1066\n*E\n"})
public final class CoroutineScheduler implements Executor, Closeable {

    @NotNull
    public static final AtomicLongFieldUpdater h = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack");

    @NotNull
    public static final AtomicLongFieldUpdater i = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState");

    @NotNull
    public static final AtomicIntegerFieldUpdater j = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated");

    @JvmField
    @NotNull
    public static final c0 k = new c0("NOT_IN_STACK");

    @Volatile
    private volatile int _isTerminated;

    @JvmField
    public final int a;

    @JvmField
    public final int b;

    @JvmField
    public final long c;

    @Volatile
    private volatile long controlState;

    @JvmField
    @NotNull
    public final String d;

    @JvmField
    @NotNull
    public final c e;

    @JvmField
    @NotNull
    public final c f;

    @JvmField
    @NotNull
    public final y<b> g;

    @Volatile
    private volatile long parkedWorkersStack;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "", "(Ljava/lang/String;I)V", "CPU_ACQUIRED", "BLOCKING", "PARKING", "DORMANT", "TERMINATED", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum WorkerState {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WorkerState.values().length];
            try {
                iArr[WorkerState.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkerState.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkerState.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkerState.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WorkerState.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    @SourceDebugExtension({"SMAP\nCoroutineScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler$Worker\n+ 2 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Tasks.kt\nkotlinx/coroutines/scheduling/Task\n+ 5 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 6 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n*L\n1#1,1033:1\n298#2:1034\n285#2:1035\n299#2,4:1036\n304#2:1040\n294#2,2:1041\n294#2,2:1045\n280#2:1052\n289#2:1053\n283#2:1054\n280#2:1055\n1#3:1043\n90#4:1044\n28#5,4:1047\n20#6:1051\n*S KotlinDebug\n*F\n+ 1 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler$Worker\n*L\n665#1:1034\n665#1:1035\n665#1:1036,4\n679#1:1040\n753#1:1041,2\n807#1:1045,2\n855#1:1052\n881#1:1053\n881#1:1054\n963#1:1055\n790#1:1044\n851#1:1047,4\n851#1:1051\n*E\n"})
    public final class b extends Thread {

        @NotNull
        public static final AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(b.class, "workerCtl");

        @JvmField
        @NotNull
        public final l a;

        @NotNull
        public final Ref$ObjectRef<g> b;

        @JvmField
        @NotNull
        public WorkerState c;
        public long d;
        public long e;
        public int f;

        @JvmField
        public boolean g;
        private volatile int indexInArray;

        @Nullable
        private volatile Object nextParkedWorker;

        @Volatile
        private volatile int workerCtl;

        public b() {
            throw null;
        }

        public b(int i2) {
            setDaemon(true);
            this.a = new l();
            this.b = new Ref$ObjectRef<>();
            this.c = WorkerState.DORMANT;
            this.nextParkedWorker = CoroutineScheduler.k;
            this.f = Random.INSTANCE.nextInt();
            f(i2);
        }

        @Nullable
        public final g a(boolean z) {
            g gVarE;
            g gVarE2;
            CoroutineScheduler coroutineScheduler;
            long j;
            WorkerState workerState = this.c;
            WorkerState workerState2 = WorkerState.CPU_ACQUIRED;
            g gVar = null;
            l lVar = this.a;
            CoroutineScheduler coroutineScheduler2 = CoroutineScheduler.this;
            if (workerState != workerState2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater = CoroutineScheduler.i;
                do {
                    coroutineScheduler = CoroutineScheduler.this;
                    j = atomicLongFieldUpdater.get(coroutineScheduler);
                    if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                        lVar.getClass();
                        loop1: while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l.b;
                            g gVar2 = (g) atomicReferenceFieldUpdater.get(lVar);
                            if (gVar2 == null || gVar2.b.a != 1) {
                                int i2 = l.d.get(lVar);
                                int i3 = l.c.get(lVar);
                                while (i2 != i3 && l.e.get(lVar) != 0) {
                                    i3--;
                                    g gVarC = lVar.c(i3, true);
                                    if (gVarC != null) {
                                        gVar = gVarC;
                                        break;
                                    }
                                }
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(lVar, gVar2, null)) {
                                    gVar = gVar2;
                                    break loop1;
                                }
                            } while (atomicReferenceFieldUpdater.get(lVar) == gVar2);
                        }
                        if (gVar != null) {
                            return gVar;
                        }
                        g gVarD = coroutineScheduler2.f.d();
                        return gVarD == null ? i(1) : gVarD;
                    }
                } while (!CoroutineScheduler.i.compareAndSet(coroutineScheduler, j, j - 4398046511104L));
                this.c = WorkerState.CPU_ACQUIRED;
            }
            if (z) {
                boolean z2 = d(coroutineScheduler2.a * 2) == 0;
                if (z2 && (gVarE2 = e()) != null) {
                    return gVarE2;
                }
                lVar.getClass();
                g gVarB = (g) l.b.getAndSet(lVar, null);
                if (gVarB == null) {
                    gVarB = lVar.b();
                }
                if (gVarB != null) {
                    return gVarB;
                }
                if (!z2 && (gVarE = e()) != null) {
                    return gVarE;
                }
            } else {
                g gVarE3 = e();
                if (gVarE3 != null) {
                    return gVarE3;
                }
            }
            return i(3);
        }

        public final int b() {
            return this.indexInArray;
        }

        @Nullable
        public final Object c() {
            return this.nextParkedWorker;
        }

        public final int d(int i2) {
            int i3 = this.f;
            int i4 = i3 ^ (i3 << 13);
            int i5 = i4 ^ (i4 >> 17);
            int i6 = i5 ^ (i5 << 5);
            this.f = i6;
            int i7 = i2 - 1;
            return (i7 & i2) == 0 ? i6 & i7 : (i6 & Integer.MAX_VALUE) % i2;
        }

        public final g e() {
            int iD = d(2);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            if (iD == 0) {
                g gVarD = coroutineScheduler.e.d();
                return gVarD != null ? gVarD : coroutineScheduler.f.d();
            }
            g gVarD2 = coroutineScheduler.f.d();
            return gVarD2 != null ? gVarD2 : coroutineScheduler.e.d();
        }

        public final void f(int i2) {
            StringBuilder sb = new StringBuilder();
            sb.append(CoroutineScheduler.this.d);
            sb.append("-worker-");
            sb.append(i2 == 0 ? "TERMINATED" : String.valueOf(i2));
            setName(sb.toString());
            this.indexInArray = i2;
        }

        public final void g(@Nullable Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean h(@NotNull WorkerState workerState) {
            WorkerState workerState2 = this.c;
            boolean z = workerState2 == WorkerState.CPU_ACQUIRED;
            if (z) {
                CoroutineScheduler.i.addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (workerState2 != workerState) {
                this.c = workerState;
            }
            return z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v1, types: [T, ax1.g, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v14, types: [ax1.g] */
        /* JADX WARN: Type inference failed for: r7v4 */
        /* JADX WARN: Type inference failed for: r7v5, types: [ax1.g] */
        public final g i(int i2) {
            int i3;
            long j;
            T tC;
            long j2;
            long j3;
            T t;
            AtomicLongFieldUpdater atomicLongFieldUpdater = CoroutineScheduler.i;
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            int i4 = (int) (atomicLongFieldUpdater.get(coroutineScheduler) & 2097151);
            Object obj = null;
            if (i4 < 2) {
                return null;
            }
            int iD = d(i4);
            int i5 = 0;
            long jMin = Long.MAX_VALUE;
            while (i5 < i4) {
                int i6 = iD + 1;
                if (i6 > i4) {
                    i6 = 1;
                }
                b bVarB = coroutineScheduler.g.b(i6);
                if (bVarB == null || bVarB == this) {
                    i3 = i6;
                } else {
                    l lVar = bVarB.a;
                    if (i2 != 3) {
                        lVar.getClass();
                        int i7 = l.d.get(lVar);
                        int i8 = l.c.get(lVar);
                        boolean z = i2 == 1;
                        while (true) {
                            if (i7 != i8) {
                                j = 0;
                                if (!z || l.e.get(lVar) != 0) {
                                    int i9 = i7 + 1;
                                    tC = lVar.c(i7, z);
                                    if (tC != 0) {
                                        break;
                                    }
                                    i7 = i9;
                                }
                            } else {
                                j = 0;
                            }
                            tC = obj;
                            break;
                        }
                    } else {
                        tC = lVar.b();
                        j = 0;
                    }
                    Ref$ObjectRef<g> ref$ObjectRef = this.b;
                    Object obj2 = obj;
                    if (tC == 0) {
                        while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l.b;
                            ?? r14 = (g) atomicReferenceFieldUpdater.get(lVar);
                            if (r14 == 0) {
                                j2 = -1;
                            } else {
                                j2 = -1;
                                if (((r14.b.a == 1 ? 1 : 2) & i2) != 0) {
                                    j.f.getClass();
                                    i3 = i6;
                                    long jNanoTime = System.nanoTime() - r14.a;
                                    long j4 = j.b;
                                    if (jNanoTime < j4) {
                                        j3 = j4 - jNanoTime;
                                        t = 0;
                                        break;
                                    }
                                    do {
                                        t = 0;
                                        if (atomicReferenceFieldUpdater.compareAndSet(lVar, r14, null)) {
                                            ref$ObjectRef.element = r14;
                                            j3 = -1;
                                            break;
                                        }
                                    } while (atomicReferenceFieldUpdater.get(lVar) == r14);
                                    i6 = i3;
                                    obj2 = null;
                                }
                            }
                            j3 = -2;
                            i3 = i6;
                            t = obj2;
                            break;
                        }
                    } else {
                        ref$ObjectRef.element = tC;
                        i3 = i6;
                        j3 = -1;
                        j2 = -1;
                        t = obj;
                    }
                    if (j3 == j2) {
                        g gVar = ref$ObjectRef.element;
                        ref$ObjectRef.element = t;
                        return gVar;
                    }
                    if (j3 > j) {
                        jMin = Math.min(jMin, j3);
                    }
                }
                i5++;
                iD = i3;
                obj = null;
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.e = jMin;
            return null;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            AtomicLongFieldUpdater atomicLongFieldUpdater;
            long j;
            int i2;
            loop0: while (true) {
                boolean z = false;
                while (true) {
                    CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
                    coroutineScheduler.getClass();
                    if (CoroutineScheduler.j.get(coroutineScheduler) == 0) {
                        WorkerState workerState = this.c;
                        WorkerState workerState2 = WorkerState.TERMINATED;
                        if (workerState == workerState2) {
                            break loop0;
                        }
                        g gVarA = a(this.g);
                        if (gVarA == null) {
                            this.g = false;
                            if (this.e == 0) {
                                Object obj = this.nextParkedWorker;
                                c0 c0Var = CoroutineScheduler.k;
                                long j2 = 2097151;
                                if (obj != c0Var) {
                                    i.set(this, -1);
                                    while (this.nextParkedWorker != CoroutineScheduler.k) {
                                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = i;
                                        if (atomicIntegerFieldUpdater.get(this) != -1) {
                                            break;
                                        }
                                        CoroutineScheduler coroutineScheduler2 = CoroutineScheduler.this;
                                        coroutineScheduler2.getClass();
                                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = CoroutineScheduler.j;
                                        if (atomicIntegerFieldUpdater2.get(coroutineScheduler2) != 0) {
                                            break;
                                        }
                                        WorkerState workerState3 = this.c;
                                        WorkerState workerState4 = WorkerState.TERMINATED;
                                        if (workerState3 == workerState4) {
                                            break;
                                        }
                                        h(WorkerState.PARKING);
                                        Thread.interrupted();
                                        if (this.d == 0) {
                                            this.d = System.nanoTime() + CoroutineScheduler.this.c;
                                        }
                                        LockSupport.parkNanos(CoroutineScheduler.this.c);
                                        if (System.nanoTime() - this.d >= 0) {
                                            this.d = 0L;
                                            CoroutineScheduler coroutineScheduler3 = CoroutineScheduler.this;
                                            synchronized (coroutineScheduler3.g) {
                                                try {
                                                    if (!(atomicIntegerFieldUpdater2.get(coroutineScheduler3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = CoroutineScheduler.i;
                                                        if (((int) (atomicLongFieldUpdater2.get(coroutineScheduler3) & j2)) > coroutineScheduler3.a) {
                                                            if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                                int i3 = this.indexInArray;
                                                                f(0);
                                                                coroutineScheduler3.k(this, i3, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(coroutineScheduler3) & j2);
                                                                if (andDecrement != i3) {
                                                                    b bVarB = coroutineScheduler3.g.b(andDecrement);
                                                                    i.c(bVarB);
                                                                    b bVar = bVarB;
                                                                    coroutineScheduler3.g.c(i3, bVar);
                                                                    bVar.f(i3);
                                                                    coroutineScheduler3.k(bVar, andDecrement, i3);
                                                                }
                                                                coroutineScheduler3.g.c(andDecrement, null);
                                                                kotlin.l lVar = kotlin.l.a;
                                                                this.c = workerState4;
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                            }
                                        }
                                        j2 = j2;
                                    }
                                } else {
                                    CoroutineScheduler coroutineScheduler4 = CoroutineScheduler.this;
                                    coroutineScheduler4.getClass();
                                    if (this.nextParkedWorker == c0Var) {
                                        do {
                                            atomicLongFieldUpdater = CoroutineScheduler.h;
                                            j = atomicLongFieldUpdater.get(coroutineScheduler4);
                                            i2 = this.indexInArray;
                                            this.nextParkedWorker = coroutineScheduler4.g.b((int) (j & 2097151));
                                        } while (!atomicLongFieldUpdater.compareAndSet(coroutineScheduler4, j, ((2097152 + j) & (-2097152)) | ((long) i2)));
                                    }
                                }
                            } else {
                                if (z) {
                                    h(WorkerState.PARKING);
                                    Thread.interrupted();
                                    LockSupport.parkNanos(this.e);
                                    this.e = 0L;
                                    break;
                                }
                                z = true;
                            }
                        } else {
                            this.e = 0L;
                            int i4 = gVarA.b.a;
                            this.d = 0L;
                            if (this.c == WorkerState.PARKING) {
                                this.c = WorkerState.BLOCKING;
                            }
                            CoroutineScheduler coroutineScheduler5 = CoroutineScheduler.this;
                            if (i4 != 0 && h(WorkerState.BLOCKING) && !coroutineScheduler5.r() && !coroutineScheduler5.n(CoroutineScheduler.i.get(coroutineScheduler5))) {
                                coroutineScheduler5.r();
                            }
                            coroutineScheduler5.getClass();
                            try {
                                gVarA.run();
                            } catch (Throwable th2) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
                            }
                            if (i4 != 0) {
                                CoroutineScheduler.i.addAndGet(coroutineScheduler5, -2097152L);
                                if (this.c == workerState2) {
                                    break;
                                }
                                this.c = WorkerState.DORMANT;
                                break;
                            }
                            break;
                        }
                    } else {
                        break loop0;
                    }
                }
            }
            h(WorkerState.TERMINATED);
        }
    }

    public CoroutineScheduler(int i2, int i3, @NotNull String str, long j2) {
        this.a = i2;
        this.b = i3;
        this.c = j2;
        this.d = str;
        if (i2 < 1) {
            throw new IllegalArgumentException(androidx.core.os.l.c(i2, "Core pool size ", " should be at least 1").toString());
        }
        if (i3 < i2) {
            throw new IllegalArgumentException(d.a(i3, i2, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        if (i3 > 2097150) {
            throw new IllegalArgumentException(androidx.core.os.l.c(i3, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j2 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j2 + " must be positive").toString());
        }
        this.e = new c();
        this.f = new c();
        this.g = new y<>((i2 + 1) * 2);
        this.controlState = ((long) i2) << 42;
        this._isTerminated = 0;
    }

    public static /* synthetic */ void i(CoroutineScheduler coroutineScheduler, Runnable runnable, int i2) {
        coroutineScheduler.h(runnable, j.g, (i2 & 4) == 0);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0088  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i2;
        g gVarD;
        if (j.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            b bVar = threadCurrentThread instanceof b ? (b) threadCurrentThread : null;
            if (bVar == null || !i.a(CoroutineScheduler.this, this)) {
                bVar = null;
            }
            synchronized (this.g) {
                i2 = (int) (i.get(this) & 2097151);
            }
            if (1 <= i2) {
                int i3 = 1;
                while (true) {
                    b bVarB = this.g.b(i3);
                    i.c(bVarB);
                    b bVar2 = bVarB;
                    if (bVar2 != bVar) {
                        while (bVar2.isAlive()) {
                            LockSupport.unpark(bVar2);
                            bVar2.join(10000L);
                        }
                        l lVar = bVar2.a;
                        c cVar = this.f;
                        lVar.getClass();
                        g gVar = (g) l.b.getAndSet(lVar, null);
                        if (gVar != null) {
                            cVar.a(gVar);
                        }
                        while (true) {
                            g gVarB = lVar.b();
                            if (gVarB == null) {
                                break;
                            } else {
                                cVar.a(gVarB);
                            }
                        }
                    }
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.f.b();
            this.e.b();
            while (true) {
                if (bVar != null) {
                    gVarD = bVar.a(true);
                    if (gVarD == null) {
                        gVarD = this.e.d();
                        if (gVarD == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    gVarD = this.e.d();
                    if (gVarD == null && (gVarD = this.f.d()) == null) {
                        break;
                    }
                }
                try {
                    gVarD.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (bVar != null) {
                bVar.h(WorkerState.TERMINATED);
            }
            h.set(this, 0L);
            i.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@NotNull Runnable runnable) {
        i(this, runnable, 6);
    }

    public final int f() {
        synchronized (this.g) {
            try {
                if (j.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = i;
                long j2 = atomicLongFieldUpdater.get(this);
                int i2 = (int) (j2 & 2097151);
                int i3 = i2 - ((int) ((j2 & 4398044413952L) >> 21));
                if (i3 < 0) {
                    i3 = 0;
                }
                if (i3 >= this.a) {
                    return 0;
                }
                if (i2 >= this.b) {
                    return 0;
                }
                int i4 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i4 <= 0 || this.g.b(i4) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                b bVar = new b(i4);
                this.g.c(i4, bVar);
                if (i4 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i5 = i3 + 1;
                bVar.start();
                return i5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(@NotNull Runnable runnable, @NotNull h hVar, boolean z) {
        g iVar;
        WorkerState workerState;
        j.f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof g) {
            iVar = (g) runnable;
            iVar.a = jNanoTime;
            iVar.b = hVar;
        } else {
            iVar = new ax1.i(runnable, jNanoTime, hVar);
        }
        boolean z2 = false;
        boolean z3 = iVar.b.a == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = i;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        b bVar = threadCurrentThread instanceof b ? (b) threadCurrentThread : null;
        if (bVar == null || !i.a(CoroutineScheduler.this, this)) {
            bVar = null;
        }
        if (bVar != null && (workerState = bVar.c) != WorkerState.TERMINATED && (iVar.b.a != 0 || workerState != WorkerState.BLOCKING)) {
            bVar.g = true;
            l lVar = bVar.a;
            if (z) {
                iVar = lVar.a(iVar);
            } else {
                lVar.getClass();
                g gVar = (g) l.b.getAndSet(lVar, iVar);
                iVar = gVar == null ? null : lVar.a(gVar);
            }
        }
        if (iVar != null) {
            if (!(iVar.b.a == 1 ? this.f.a(iVar) : this.e.a(iVar))) {
                throw new RejectedExecutionException(a0.b(new StringBuilder(), this.d, " was terminated"));
            }
        }
        if (z && bVar != null) {
            z2 = true;
        }
        if (z3) {
            if (z2 || r() || n(jAddAndGet)) {
                return;
            }
            r();
            return;
        }
        if (z2 || r() || n(atomicLongFieldUpdater.get(this))) {
            return;
        }
        r();
    }

    public final void k(@NotNull b bVar, int i2, int i3) {
        while (true) {
            long j2 = h.get(this);
            int iB = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & (-2097152);
            if (iB == i2) {
                if (i3 == 0) {
                    Object objC = bVar.c();
                    while (true) {
                        if (objC == k) {
                            iB = -1;
                            break;
                        }
                        if (objC == null) {
                            iB = 0;
                            break;
                        }
                        b bVar2 = (b) objC;
                        iB = bVar2.b();
                        if (iB != 0) {
                            break;
                        } else {
                            objC = bVar2.c();
                        }
                    }
                } else {
                    iB = i3;
                }
            }
            if (iB >= 0) {
                if (h.compareAndSet(this, j2, j3 | ((long) iB))) {
                    return;
                }
            }
        }
    }

    public final boolean n(long j2) {
        int i2 = ((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21));
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = this.a;
        if (i2 < i3) {
            int iF = f();
            if (iF == 1 && i3 > 1) {
                f();
            }
            if (iF > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean r() {
        c0 c0Var;
        int iB;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = h;
            long j2 = atomicLongFieldUpdater.get(this);
            b bVarB = this.g.b((int) (2097151 & j2));
            if (bVarB == null) {
                bVarB = null;
            } else {
                long j3 = (2097152 + j2) & (-2097152);
                Object objC = bVarB.c();
                while (true) {
                    c0Var = k;
                    if (objC == c0Var) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    b bVar = (b) objC;
                    iB = bVar.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = bVar.c();
                }
                if (iB >= 0 && atomicLongFieldUpdater.compareAndSet(this, j2, j3 | ((long) iB))) {
                    bVarB.g(c0Var);
                }
            }
            if (bVarB == null) {
                return false;
            }
            if (b.i.compareAndSet(bVarB, -1, 0)) {
                LockSupport.unpark(bVarB);
                return true;
            }
        }
    }

    @NotNull
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        y<b> yVar = this.g;
        int iA = yVar.a();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 1; i7 < iA; i7++) {
            b bVarB = yVar.b(i7);
            if (bVarB != null) {
                l lVar = bVarB.a;
                lVar.getClass();
                int i8 = l.b.get(lVar) != null ? (l.c.get(lVar) - l.d.get(lVar)) + 1 : l.c.get(lVar) - l.d.get(lVar);
                int i9 = a.a[bVarB.c.ordinal()];
                if (i9 == 1) {
                    i4++;
                } else if (i9 == 2) {
                    i3++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i8);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i9 == 3) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i8);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i9 == 4) {
                    i5++;
                    if (i8 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i8);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (i9 == 5) {
                    i6++;
                }
            }
        }
        long j2 = i.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append(OssImageUrlStrategy.FIRST_LEVEL_CONCAT);
        sb4.append(g0.a(this));
        sb4.append("[Pool Size {core = ");
        int i10 = this.a;
        sb4.append(i10);
        sb4.append(", max = ");
        sb4.append(this.b);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i2);
        sb4.append(", blocking = ");
        sb4.append(i3);
        sb4.append(", parked = ");
        sb4.append(i4);
        sb4.append(", dormant = ");
        sb4.append(i5);
        sb4.append(", terminated = ");
        sb4.append(i6);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.e.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j2));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j2) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i10 - ((int) ((j2 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
