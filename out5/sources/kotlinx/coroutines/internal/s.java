package kotlinx.coroutines.internal;

import com.taobao.uikit.feature.view.TRecyclerView;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.JvmField;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nLockFreeTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeTaskQueue.kt\nkotlinx/coroutines/internal/LockFreeTaskQueueCore\n+ 2 LockFreeTaskQueue.kt\nkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,308:1\n299#2,3:309\n299#2,3:312\n299#2,3:315\n299#2,3:318\n299#2,3:321\n299#2,3:325\n299#2,3:328\n1#3:324\n*S KotlinDebug\n*F\n+ 1 LockFreeTaskQueue.kt\nkotlinx/coroutines/internal/LockFreeTaskQueueCore\n*L\n91#1:309,3\n92#1:312,3\n107#1:315,3\n167#1:318,3\n200#1:321,3\n231#1:325,3\n247#1:328,3\n*E\n"})
public final class s<E> {

    @NotNull
    public static final AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_next");

    @NotNull
    public static final AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(s.class, "_state");

    @JvmField
    @NotNull
    public static final c0 g = new c0("REMOVE_FROZEN");

    @Volatile
    @Nullable
    private volatile Object _next;

    @Volatile
    private volatile long _state;
    public final int a;
    public final boolean b;
    public final int c;

    @NotNull
    public final AtomicReferenceArray d;

    public static final class a {

        @JvmField
        public final int a;

        public a(int i) {
            this.a = i;
        }
    }

    public s(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i & i2) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final int a(@NotNull Runnable runnable) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) != 0) {
                return (TRecyclerView.ID_FOOTER & j) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            int i3 = this.c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            AtomicReferenceArray atomicReferenceArray = this.d;
            if (!this.b && atomicReferenceArray.get(i2 & i3) != null) {
                int i4 = this.a;
                if (i4 < 1024 || ((i2 - i) & 1073741823) > (i4 >> 1)) {
                    return 1;
                }
            } else if (atomicLongFieldUpdater.compareAndSet(this, j, ((-1152921503533105153L) & j) | (((long) ((i2 + 1) & 1073741823)) << 30))) {
                atomicReferenceArray.set(i2 & i3, runnable);
                s<E> sVarC = this;
                while ((atomicLongFieldUpdater.get(sVarC) & TRecyclerView.ID_HEADER) != 0) {
                    sVarC = sVarC.c();
                    AtomicReferenceArray atomicReferenceArray2 = sVarC.d;
                    int i5 = sVarC.c & i2;
                    Object obj = atomicReferenceArray2.get(i5);
                    if ((obj instanceof a) && ((a) obj).a == i2) {
                        atomicReferenceArray2.set(i5, runnable);
                    } else {
                        sVarC = null;
                    }
                    if (sVarC == null) {
                        return 0;
                    }
                }
                return 0;
            }
        }
    }

    public final boolean b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        do {
            atomicLongFieldUpdater = f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & TRecyclerView.ID_FOOTER) != 0) {
                return true;
            }
            if ((TRecyclerView.ID_HEADER & j) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, TRecyclerView.ID_FOOTER | j));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final s<E> c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        s<E> sVar;
        while (true) {
            atomicLongFieldUpdater = f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & TRecyclerView.ID_HEADER) != 0) {
                sVar = this;
                break;
            }
            long j2 = TRecyclerView.ID_HEADER | j;
            sVar = this;
            if (atomicLongFieldUpdater.compareAndSet(sVar, j, j2)) {
                j = j2;
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            s<E> sVar2 = (s) atomicReferenceFieldUpdater.get(this);
            if (sVar2 != null) {
                return sVar2;
            }
            s sVar3 = new s(sVar.a * 2, sVar.b);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = sVar.c;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                Object aVar = sVar.d.get(i4);
                if (aVar == null) {
                    aVar = new a(i);
                }
                sVar3.d.set(sVar3.c & i, aVar);
                i++;
            }
            atomicLongFieldUpdater.set(sVar3, (-1152921504606846977L) & j);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, sVar3) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    @Nullable
    public final Object d() {
        s<E> sVarC = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(sVarC);
            if ((j & TRecyclerView.ID_HEADER) != 0) {
                return g;
            }
            int i = (int) (j & 1073741823);
            int i2 = sVarC.c;
            int i3 = ((int) ((1152921503533105152L & j) >> 30)) & i2;
            int i4 = i2 & i;
            if (i3 != i4) {
                AtomicReferenceArray atomicReferenceArray = sVarC.d;
                Object obj = atomicReferenceArray.get(i4);
                boolean z = sVarC.b;
                if (obj == null) {
                    if (z) {
                    }
                } else if (!(obj instanceof a)) {
                    long j2 = (i + 1) & 1073741823;
                    if (atomicLongFieldUpdater.compareAndSet(sVarC, j, (j & (-1073741824)) | j2)) {
                        atomicReferenceArray.set(i4, null);
                        return obj;
                    }
                    sVarC = this;
                    if (z) {
                        while (true) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f;
                            long j3 = atomicLongFieldUpdater2.get(sVarC);
                            int i5 = (int) (j3 & 1073741823);
                            if ((j3 & TRecyclerView.ID_HEADER) != 0) {
                                sVarC = sVarC.c();
                            } else {
                                s<E> sVar = sVarC;
                                sVarC = sVar;
                                if (atomicLongFieldUpdater2.compareAndSet(sVar, j3, (j3 & (-1073741824)) | j2)) {
                                    sVarC.d.set(sVarC.c & i5, null);
                                    sVarC = null;
                                } else {
                                    continue;
                                }
                            }
                            if (sVarC == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
