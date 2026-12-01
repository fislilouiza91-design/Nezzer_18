package io.reactivex.subjects;

import io.reactivex.annotations.NonNull;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import uu1.s;
import uu1.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SingleSubject<T> extends s<T> implements t<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SingleDisposable[] f56472e = new SingleDisposable[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final SingleDisposable[] f56473f = new SingleDisposable[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f56476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f56477d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f56475b = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<SingleDisposable<T>[]> f56474a = new AtomicReference<>(f56472e);

    public static final class SingleDisposable<T> extends AtomicReference<SingleSubject<T>> implements io.reactivex.disposables.b {
        private static final long serialVersionUID = -7650903191002190468L;
        final t<? super T> downstream;

        public SingleDisposable(t<? super T> tVar, SingleSubject<T> singleSubject) {
            this.downstream = tVar;
            lazySet(singleSubject);
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            SingleSubject<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.c(this);
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return get() == null;
        }
    }

    @Override // uu1.s
    public final void b(@NonNull t<? super T> tVar) {
        SingleDisposable<T> singleDisposable = new SingleDisposable<>(tVar, this);
        tVar.onSubscribe(singleDisposable);
        while (true) {
            AtomicReference<SingleDisposable<T>[]> atomicReference = this.f56474a;
            SingleDisposable<T>[] singleDisposableArr = atomicReference.get();
            if (singleDisposableArr == f56473f) {
                Throwable th2 = this.f56477d;
                if (th2 != null) {
                    tVar.onError(th2);
                    return;
                } else {
                    tVar.onSuccess(this.f56476c);
                    return;
                }
            }
            int length = singleDisposableArr.length;
            SingleDisposable<T>[] singleDisposableArr2 = new SingleDisposable[length + 1];
            System.arraycopy(singleDisposableArr, 0, singleDisposableArr2, 0, length);
            singleDisposableArr2[length] = singleDisposable;
            do {
                if (atomicReference.compareAndSet(singleDisposableArr, singleDisposableArr2)) {
                    if (singleDisposable.isDisposed()) {
                        c(singleDisposable);
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == singleDisposableArr);
        }
    }

    public final void c(@NonNull SingleDisposable<T> singleDisposable) {
        SingleDisposable<T>[] singleDisposableArr;
        while (true) {
            AtomicReference<SingleDisposable<T>[]> atomicReference = this.f56474a;
            SingleDisposable<T>[] singleDisposableArr2 = atomicReference.get();
            int length = singleDisposableArr2.length;
            if (length == 0) {
                return;
            }
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    i12 = -1;
                    break;
                } else if (singleDisposableArr2[i12] == singleDisposable) {
                    break;
                } else {
                    i12++;
                }
            }
            if (i12 < 0) {
                return;
            }
            if (length == 1) {
                singleDisposableArr = f56472e;
            } else {
                SingleDisposable<T>[] singleDisposableArr3 = new SingleDisposable[length - 1];
                System.arraycopy(singleDisposableArr2, 0, singleDisposableArr3, 0, i12);
                System.arraycopy(singleDisposableArr2, i12 + 1, singleDisposableArr3, i12, (length - i12) - 1);
                singleDisposableArr = singleDisposableArr3;
            }
            while (!atomicReference.compareAndSet(singleDisposableArr2, singleDisposableArr)) {
                if (atomicReference.get() != singleDisposableArr2) {
                }
            }
            return;
        }
    }

    @Override // uu1.t
    public final void onError(@NonNull Throwable th2) {
        io.reactivex.internal.functions.a.b(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f56475b.compareAndSet(false, true)) {
            bv1.a.b(th2);
            return;
        }
        this.f56477d = th2;
        for (SingleDisposable<T> singleDisposable : this.f56474a.getAndSet(f56473f)) {
            singleDisposable.downstream.onError(th2);
        }
    }

    @Override // uu1.t
    public final void onSubscribe(@NonNull io.reactivex.disposables.b bVar) {
        if (this.f56474a.get() == f56473f) {
            bVar.dispose();
        }
    }

    @Override // uu1.t
    public final void onSuccess(@NonNull T t7) {
        io.reactivex.internal.functions.a.b(t7, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f56475b.compareAndSet(false, true)) {
            this.f56476c = t7;
            for (SingleDisposable<T> singleDisposable : this.f56474a.getAndSet(f56473f)) {
                singleDisposable.downstream.onSuccess(t7);
            }
        }
    }
}
