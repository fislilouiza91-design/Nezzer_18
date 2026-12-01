package kotlinx.coroutines.internal;

import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.PublishedApi;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.internal.g0;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@InternalCoroutinesApi
@SourceDebugExtension({"SMAP\nThreadSafeHeap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n28#2,4:169\n28#2,4:174\n28#2,4:179\n28#2,4:184\n28#2,4:189\n28#2,4:194\n28#2,4:199\n28#2,4:204\n20#3:173\n20#3:178\n20#3:183\n20#3:188\n20#3:193\n20#3:198\n20#3:203\n20#3:208\n1#4:209\n*S KotlinDebug\n*F\n+ 1 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n*L\n35#1:169,4\n42#1:174,4\n50#1:179,4\n52#1:184,4\n60#1:189,4\n69#1:194,4\n72#1:199,4\n81#1:204,4\n35#1:173\n42#1:178\n50#1:183\n52#1:188\n60#1:193\n69#1:198\n72#1:203\n81#1:208\n*E\n"})
public class f0<T extends g0 & Comparable<? super T>> {

    @NotNull
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(f0.class, "_size");

    @Volatile
    private volatile int _size;

    @Nullable
    public T[] a;

    @PublishedApi
    public final void a(@NotNull w0.c cVar) {
        cVar.b((w0.d) this);
        T[] tArr = this.a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        if (tArr == null) {
            tArr = (T[]) new g0[4];
            this.a = tArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= tArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(tArr, atomicIntegerFieldUpdater.get(this) * 2);
            kotlin.jvm.internal.i.e(objArrCopyOf, "copyOf(this, newSize)");
            tArr = (T[]) ((g0[]) objArrCopyOf);
            this.a = tArr;
        }
        int i = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i + 1);
        tArr[i] = cVar;
        cVar.b = i;
        e(i);
    }

    @Nullable
    public final T b() {
        T t;
        synchronized (this) {
            T[] tArr = this.a;
            t = tArr != null ? tArr[0] : null;
        }
        return t;
    }

    public final void c(@NotNull w0.c cVar) {
        synchronized (this) {
            if (cVar.h() != null) {
                d(cVar.b);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0047  */
    /* JADX WARN: Code duplicated, block: B:14:0x0054  */
    /* JADX WARN: Code duplicated, block: B:17:0x0067  */
    /* JADX WARN: Code duplicated, block: B:21:0x007b A[LOOP:0: B:9:0x003c->B:21:0x007b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0080 A[EDGE_INSN: B:24:0x0080->B:22:0x0080 BREAK  A[LOOP:0: B:9:0x003c->B:21:0x007b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0080 A[EDGE_INSN: B:25:0x0080->B:22:0x0080 BREAK  A[LOOP:0: B:9:0x003c->B:21:0x007b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    @PublishedApi
    @NotNull
    public final T d(int i) {
        int i2;
        int i3;
        T[] tArr;
        int i4;
        T t;
        T t2;
        T t3;
        T t4;
        T[] tArr2 = this.a;
        kotlin.jvm.internal.i.c(tArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i < atomicIntegerFieldUpdater.get(this)) {
            f(i, atomicIntegerFieldUpdater.get(this));
            int i5 = (i - 1) / 2;
            if (i > 0) {
                T t5 = tArr2[i];
                kotlin.jvm.internal.i.c(t5);
                T t6 = tArr2[i5];
                kotlin.jvm.internal.i.c(t6);
                if (((Comparable) t5).compareTo(t6) < 0) {
                    f(i, i5);
                    e(i5);
                } else {
                    while (true) {
                        i2 = i * 2;
                        i3 = i2 + 1;
                        if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        tArr = this.a;
                        kotlin.jvm.internal.i.c(tArr);
                        i4 = i2 + 2;
                        if (i4 < atomicIntegerFieldUpdater.get(this)) {
                            t3 = tArr[i4];
                            kotlin.jvm.internal.i.c(t3);
                            t4 = tArr[i3];
                            kotlin.jvm.internal.i.c(t4);
                            if (((Comparable) t3).compareTo(t4) >= 0) {
                                i4 = i3;
                            }
                        } else {
                            i4 = i3;
                        }
                        t = tArr[i];
                        kotlin.jvm.internal.i.c(t);
                        t2 = tArr[i4];
                        kotlin.jvm.internal.i.c(t2);
                        if (((Comparable) t).compareTo(t2) <= 0) {
                            break;
                        }
                        f(i, i4);
                        i = i4;
                    }
                }
            } else {
                while (true) {
                    i2 = i * 2;
                    i3 = i2 + 1;
                    if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    tArr = this.a;
                    kotlin.jvm.internal.i.c(tArr);
                    i4 = i2 + 2;
                    if (i4 < atomicIntegerFieldUpdater.get(this)) {
                        t3 = tArr[i4];
                        kotlin.jvm.internal.i.c(t3);
                        t4 = tArr[i3];
                        kotlin.jvm.internal.i.c(t4);
                        if (((Comparable) t3).compareTo(t4) >= 0) {
                            i4 = i3;
                        }
                    } else {
                        i4 = i3;
                    }
                    t = tArr[i];
                    kotlin.jvm.internal.i.c(t);
                    t2 = tArr[i4];
                    kotlin.jvm.internal.i.c(t2);
                    if (((Comparable) t).compareTo(t2) <= 0) {
                        break;
                        break;
                    }
                    f(i, i4);
                    i = i4;
                }
            }
        }
        T t7 = tArr2[atomicIntegerFieldUpdater.get(this)];
        kotlin.jvm.internal.i.c(t7);
        t7.b(null);
        t7.d(-1);
        tArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return t7;
    }

    public final void e(int i) {
        while (i > 0) {
            T[] tArr = this.a;
            kotlin.jvm.internal.i.c(tArr);
            int i2 = (i - 1) / 2;
            T t = tArr[i2];
            kotlin.jvm.internal.i.c(t);
            T t2 = tArr[i];
            kotlin.jvm.internal.i.c(t2);
            if (((Comparable) t).compareTo(t2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        T[] tArr = this.a;
        kotlin.jvm.internal.i.c(tArr);
        T t = tArr[i2];
        kotlin.jvm.internal.i.c(t);
        T t2 = tArr[i];
        kotlin.jvm.internal.i.c(t2);
        tArr[i] = t;
        tArr[i2] = t2;
        t.d(i);
        t2.d(i2);
    }
}
