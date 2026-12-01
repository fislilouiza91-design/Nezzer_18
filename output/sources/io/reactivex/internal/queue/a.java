package io.reactivex.internal.queue;

import av1.f;
import io.reactivex.annotations.Nullable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a<T> implements f<T> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f56342i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f56343j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f56344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f56345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f56346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f56347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AtomicReferenceArray<Object> f56348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f56349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AtomicReferenceArray<Object> f56350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicLong f56351h;

    public a(int i12) {
        AtomicLong atomicLong = new AtomicLong();
        this.f56344a = atomicLong;
        this.f56351h = new AtomicLong();
        int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(Math.max(8, i12) - 1));
        int i13 = iNumberOfLeadingZeros - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iNumberOfLeadingZeros + 1);
        this.f56348e = atomicReferenceArray;
        this.f56347d = i13;
        this.f56345b = Math.min(iNumberOfLeadingZeros / 4, f56342i);
        this.f56350g = atomicReferenceArray;
        this.f56349f = i13;
        this.f56346c = iNumberOfLeadingZeros - 2;
        atomicLong.lazySet(0L);
    }

    public final boolean a(T t7, T t12) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f56348e;
        AtomicLong atomicLong = this.f56344a;
        long j12 = atomicLong.get();
        long j13 = 2 + j12;
        int i12 = this.f56347d;
        if (atomicReferenceArray.get(((int) j13) & i12) == null) {
            int i13 = ((int) j12) & i12;
            atomicReferenceArray.lazySet(i13 + 1, t12);
            atomicReferenceArray.lazySet(i13, t7);
            atomicLong.lazySet(j13);
        } else {
            AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
            this.f56348e = atomicReferenceArray2;
            int i14 = ((int) j12) & i12;
            atomicReferenceArray2.lazySet(i14 + 1, t12);
            atomicReferenceArray2.lazySet(i14, t7);
            atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
            atomicReferenceArray.lazySet(i14, f56343j);
            atomicLong.lazySet(j13);
        }
        return true;
    }

    @Override // av1.g
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // av1.g
    public final boolean isEmpty() {
        return this.f56344a.get() == this.f56351h.get();
    }

    @Override // av1.g
    public final boolean offer(T t7) {
        if (t7 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray<Object> atomicReferenceArray = this.f56348e;
        AtomicLong atomicLong = this.f56344a;
        long j12 = atomicLong.get();
        int i12 = this.f56347d;
        int i13 = ((int) j12) & i12;
        if (j12 < this.f56346c) {
            atomicReferenceArray.lazySet(i13, t7);
            atomicLong.lazySet(j12 + 1);
            return true;
        }
        long j13 = ((long) this.f56345b) + j12;
        if (atomicReferenceArray.get(((int) j13) & i12) == null) {
            this.f56346c = j13 - 1;
            atomicReferenceArray.lazySet(i13, t7);
            atomicLong.lazySet(j12 + 1);
            return true;
        }
        long j14 = j12 + 1;
        if (atomicReferenceArray.get(((int) j14) & i12) == null) {
            atomicReferenceArray.lazySet(i13, t7);
            atomicLong.lazySet(j14);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f56348e = atomicReferenceArray2;
        this.f56346c = (j12 + ((long) i12)) - 1;
        atomicReferenceArray2.lazySet(i13, t7);
        atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
        atomicReferenceArray.lazySet(i13, f56343j);
        atomicLong.lazySet(j14);
        return true;
    }

    public final T peek() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f56350g;
        int i12 = (int) this.f56351h.get();
        int i13 = this.f56349f;
        int i14 = i12 & i13;
        T t7 = (T) atomicReferenceArray.get(i14);
        if (t7 != f56343j) {
            return t7;
        }
        int i15 = i13 + 1;
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i15);
        atomicReferenceArray.lazySet(i15, null);
        this.f56350g = atomicReferenceArray2;
        return (T) atomicReferenceArray2.get(i14);
    }

    @Override // av1.g
    @Nullable
    public final T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f56350g;
        AtomicLong atomicLong = this.f56351h;
        long j12 = atomicLong.get();
        int i12 = this.f56349f;
        int i13 = ((int) j12) & i12;
        T t7 = (T) atomicReferenceArray.get(i13);
        boolean z12 = t7 == f56343j;
        if (t7 != null && !z12) {
            atomicReferenceArray.lazySet(i13, null);
            atomicLong.lazySet(j12 + 1);
            return t7;
        }
        if (!z12) {
            return null;
        }
        int i14 = i12 + 1;
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i14);
        atomicReferenceArray.lazySet(i14, null);
        this.f56350g = atomicReferenceArray2;
        T t12 = (T) atomicReferenceArray2.get(i13);
        if (t12 != null) {
            atomicReferenceArray2.lazySet(i13, null);
            atomicLong.lazySet(j12 + 1);
        }
        return t12;
    }
}
