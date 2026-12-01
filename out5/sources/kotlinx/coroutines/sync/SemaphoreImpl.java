package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.internal.c0;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nSemaphore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n+ 5 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreSegment\n*L\n1#1,397:1\n205#1,10:411\n205#1,10:421\n1#2:398\n332#3,12:399\n72#4,3:431\n46#4,8:434\n72#4,3:445\n46#4,8:448\n375#5:442\n375#5:443\n367#5:444\n378#5:456\n367#5:457\n375#5:458\n*S KotlinDebug\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreImpl\n*L\n197#1:411,10\n221#1:421,10\n187#1:399,12\n289#1:431,3\n289#1:434,8\n322#1:445,3\n322#1:448,8\n293#1:442\n299#1:443\n313#1:444\n328#1:456\n334#1:457\n337#1:458\n*E\n"})
public class SemaphoreImpl implements d {

    @NotNull
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "head");

    @NotNull
    public static final AtomicLongFieldUpdater c = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "deqIdx");

    @NotNull
    public static final AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "tail");

    @NotNull
    public static final AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "enqIdx");

    @NotNull
    public static final AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(SemaphoreImpl.class, "_availablePermits");

    @Volatile
    private volatile int _availablePermits;

    @NotNull
    public final l<Throwable, kotlin.l> a;

    @Volatile
    private volatile long deqIdx;

    @Volatile
    private volatile long enqIdx;

    @Volatile
    @Nullable
    private volatile Object head;

    @Volatile
    @Nullable
    private volatile Object tail;

    public SemaphoreImpl() {
        f fVar = new f(0L, null, 2);
        this.head = fVar;
        this.tail = fVar;
        this._availablePermits = 1;
        this.a = new l<Throwable, kotlin.l>() { // from class: kotlinx.coroutines.sync.SemaphoreImpl$onCancellationRelease$1
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th) {
                invoke2(th);
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Throwable th) {
                this.this$0.release();
            }
        };
    }

    public final boolean c(h2 h2Var) {
        Object objA;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
        f fVar = (f) atomicReferenceFieldUpdater.get(this);
        long andIncrement = e.getAndIncrement(this);
        SemaphoreImpl$addAcquireToQueue$createNewSegment$1 semaphoreImpl$addAcquireToQueue$createNewSegment$1 = SemaphoreImpl$addAcquireToQueue$createNewSegment$1.INSTANCE;
        long j = andIncrement / ((long) e.f);
        loop0: while (true) {
            objA = kotlinx.coroutines.internal.d.a(fVar, j, semaphoreImpl$addAcquireToQueue$createNewSegment$1);
            if (!b0.b(objA)) {
                a0 a0VarA = b0.a(objA);
                while (true) {
                    a0 a0Var = (a0) atomicReferenceFieldUpdater.get(this);
                    if (a0Var.c >= a0VarA.c) {
                        break loop0;
                    }
                    if (!a0VarA.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, a0Var, a0VarA)) {
                            if (!a0Var.e()) {
                                break loop0;
                            }
                            a0Var.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == a0Var);
                    if (a0VarA.e()) {
                        a0VarA.d();
                    }
                }
            } else {
                break;
            }
        }
        f fVar2 = (f) b0.a(objA);
        int i = (int) (andIncrement % ((long) e.f));
        AtomicReferenceArray atomicReferenceArray = fVar2.e;
        while (!atomicReferenceArray.compareAndSet(i, null, h2Var)) {
            if (atomicReferenceArray.get(i) != null) {
                c0 c0Var = e.b;
                c0 c0Var2 = e.c;
                while (!atomicReferenceArray.compareAndSet(i, c0Var, c0Var2)) {
                    if (atomicReferenceArray.get(i) != c0Var) {
                        return false;
                    }
                }
                if (h2Var instanceof i) {
                    ((i) h2Var).g(kotlin.l.a, this.a);
                    return true;
                }
                if (h2Var instanceof kotlinx.coroutines.selects.i) {
                    ((kotlinx.coroutines.selects.i) h2Var).b(kotlin.l.a);
                    return true;
                }
                throw new IllegalStateException(("unexpected: " + h2Var).toString());
            }
        }
        h2Var.a(fVar2, i);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    @Override // kotlinx.coroutines.sync.d
    public final void release() {
        boolean zD;
        int i;
        Object objA;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            zD = true;
            if (andIncrement >= 1) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 1));
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            f fVar = (f) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = c.getAndIncrement(this);
            long j = andIncrement2 / ((long) e.f);
            SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 semaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 = SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1.INSTANCE;
            while (true) {
                objA = kotlinx.coroutines.internal.d.a(fVar, j, semaphoreImpl$tryResumeNextFromQueue$createNewSegment$1);
                if (!b0.b(objA)) {
                    a0 a0VarA = b0.a(objA);
                    while (true) {
                        a0 a0Var = (a0) atomicReferenceFieldUpdater.get(this);
                        if (a0Var.c >= a0VarA.c) {
                            break;
                        }
                        if (!a0VarA.i()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, a0Var, a0VarA)) {
                                if (!a0Var.e()) {
                                    break;
                                }
                                a0Var.d();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == a0Var);
                        if (a0VarA.e()) {
                            a0VarA.d();
                        }
                    }
                } else {
                    break;
                }
            }
            f fVar2 = (f) b0.a(objA);
            fVar2.a();
            boolean z = false;
            if (fVar2.c > j) {
                zD = false;
            } else {
                int i2 = (int) (andIncrement2 % ((long) e.f));
                c0 c0Var = e.b;
                AtomicReferenceArray atomicReferenceArray = fVar2.e;
                Object andSet = atomicReferenceArray.getAndSet(i2, c0Var);
                if (andSet == null) {
                    int i3 = e.a;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= i3) {
                            c0 c0Var2 = e.b;
                            c0 c0Var3 = e.d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i2, c0Var2, c0Var3)) {
                                    z = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i2) == c0Var2);
                            zD = true ^ z;
                            break;
                        }
                        if (atomicReferenceArray.get(i2) == e.c) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                } else if (andSet == e.e) {
                    zD = false;
                } else if (andSet instanceof i) {
                    i iVar = (i) andSet;
                    c0 c0VarE = iVar.e(kotlin.l.a, this.a);
                    if (c0VarE != null) {
                        iVar.q(c0VarE);
                    } else {
                        zD = false;
                    }
                } else {
                    if (!(andSet instanceof kotlinx.coroutines.selects.i)) {
                        throw new IllegalStateException(("unexpected: " + andSet).toString());
                    }
                    zD = ((kotlinx.coroutines.selects.i) andSet).d(this, kotlin.l.a);
                }
            }
        } while (!zD);
    }
}
