package io.reactivex.subjects;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import uu1.h;
import uu1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class MaybeSubject<T> extends h<T> implements i<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final MaybeDisposable[] f56462e = new MaybeDisposable[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final MaybeDisposable[] f56463f = new MaybeDisposable[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f56466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f56467d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f56465b = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<MaybeDisposable<T>[]> f56464a = new AtomicReference<>(f56462e);

    public static final class MaybeDisposable<T> extends AtomicReference<MaybeSubject<T>> implements io.reactivex.disposables.b {
        private static final long serialVersionUID = -7650903191002190468L;
        final i<? super T> downstream;

        public MaybeDisposable(i<? super T> iVar, MaybeSubject<T> maybeSubject) {
            this.downstream = iVar;
            lazySet(maybeSubject);
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            MaybeSubject<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.c(this);
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return get() == null;
        }
    }

    @Override // uu1.h
    public final void b(i<? super T> iVar) {
        MaybeDisposable<T> maybeDisposable = new MaybeDisposable<>(iVar, this);
        iVar.onSubscribe(maybeDisposable);
        while (true) {
            AtomicReference<MaybeDisposable<T>[]> atomicReference = this.f56464a;
            MaybeDisposable<T>[] maybeDisposableArr = atomicReference.get();
            if (maybeDisposableArr == f56463f) {
                Throwable th2 = this.f56467d;
                if (th2 != null) {
                    iVar.onError(th2);
                    return;
                }
                T t7 = this.f56466c;
                if (t7 == null) {
                    iVar.onComplete();
                    return;
                } else {
                    iVar.onSuccess(t7);
                    return;
                }
            }
            int length = maybeDisposableArr.length;
            MaybeDisposable<T>[] maybeDisposableArr2 = new MaybeDisposable[length + 1];
            System.arraycopy(maybeDisposableArr, 0, maybeDisposableArr2, 0, length);
            maybeDisposableArr2[length] = maybeDisposable;
            do {
                if (atomicReference.compareAndSet(maybeDisposableArr, maybeDisposableArr2)) {
                    if (maybeDisposable.isDisposed()) {
                        c(maybeDisposable);
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == maybeDisposableArr);
        }
    }

    public final void c(MaybeDisposable<T> maybeDisposable) {
        MaybeDisposable<T>[] maybeDisposableArr;
        while (true) {
            AtomicReference<MaybeDisposable<T>[]> atomicReference = this.f56464a;
            MaybeDisposable<T>[] maybeDisposableArr2 = atomicReference.get();
            int length = maybeDisposableArr2.length;
            if (length == 0) {
                return;
            }
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    i12 = -1;
                    break;
                } else if (maybeDisposableArr2[i12] == maybeDisposable) {
                    break;
                } else {
                    i12++;
                }
            }
            if (i12 < 0) {
                return;
            }
            if (length == 1) {
                maybeDisposableArr = f56462e;
            } else {
                MaybeDisposable<T>[] maybeDisposableArr3 = new MaybeDisposable[length - 1];
                System.arraycopy(maybeDisposableArr2, 0, maybeDisposableArr3, 0, i12);
                System.arraycopy(maybeDisposableArr2, i12 + 1, maybeDisposableArr3, i12, (length - i12) - 1);
                maybeDisposableArr = maybeDisposableArr3;
            }
            while (!atomicReference.compareAndSet(maybeDisposableArr2, maybeDisposableArr)) {
                if (atomicReference.get() != maybeDisposableArr2) {
                }
            }
            return;
        }
    }

    @Override // uu1.i
    public final void onComplete() {
        if (this.f56465b.compareAndSet(false, true)) {
            for (MaybeDisposable<T> maybeDisposable : this.f56464a.getAndSet(f56463f)) {
                maybeDisposable.downstream.onComplete();
            }
        }
    }

    @Override // uu1.i
    public final void onError(Throwable th2) {
        io.reactivex.internal.functions.a.b(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f56465b.compareAndSet(false, true)) {
            bv1.a.b(th2);
            return;
        }
        this.f56467d = th2;
        for (MaybeDisposable<T> maybeDisposable : this.f56464a.getAndSet(f56463f)) {
            maybeDisposable.downstream.onError(th2);
        }
    }

    @Override // uu1.i
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (this.f56464a.get() == f56463f) {
            bVar.dispose();
        }
    }

    @Override // uu1.i
    public final void onSuccess(T t7) {
        io.reactivex.internal.functions.a.b(t7, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f56465b.compareAndSet(false, true)) {
            this.f56466c = t7;
            for (MaybeDisposable<T> maybeDisposable : this.f56464a.getAndSet(f56463f)) {
                maybeDisposable.downstream.onSuccess(t7);
            }
        }
    }
}
