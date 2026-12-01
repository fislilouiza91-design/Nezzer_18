package io.reactivex.subjects;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class CompletableSubject extends uu1.a implements uu1.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final CompletableDisposable[] f56457d = new CompletableDisposable[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CompletableDisposable[] f56458e = new CompletableDisposable[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Throwable f56461c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f56460b = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<CompletableDisposable[]> f56459a = new AtomicReference<>(f56457d);

    public static final class CompletableDisposable extends AtomicReference<CompletableSubject> implements io.reactivex.disposables.b {
        private static final long serialVersionUID = -7650903191002190468L;
        final uu1.b downstream;

        public CompletableDisposable(uu1.b bVar, CompletableSubject completableSubject) {
            this.downstream = bVar;
            lazySet(completableSubject);
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            CompletableSubject andSet = getAndSet(null);
            if (andSet != null) {
                andSet.c(this);
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return get() == null;
        }
    }

    @Override // uu1.a
    public final void b(uu1.b bVar) {
        CompletableDisposable completableDisposable = new CompletableDisposable(bVar, this);
        bVar.onSubscribe(completableDisposable);
        while (true) {
            AtomicReference<CompletableDisposable[]> atomicReference = this.f56459a;
            CompletableDisposable[] completableDisposableArr = atomicReference.get();
            if (completableDisposableArr == f56458e) {
                Throwable th2 = this.f56461c;
                if (th2 != null) {
                    bVar.onError(th2);
                    return;
                } else {
                    bVar.onComplete();
                    return;
                }
            }
            int length = completableDisposableArr.length;
            CompletableDisposable[] completableDisposableArr2 = new CompletableDisposable[length + 1];
            System.arraycopy(completableDisposableArr, 0, completableDisposableArr2, 0, length);
            completableDisposableArr2[length] = completableDisposable;
            do {
                if (atomicReference.compareAndSet(completableDisposableArr, completableDisposableArr2)) {
                    if (completableDisposable.isDisposed()) {
                        c(completableDisposable);
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == completableDisposableArr);
        }
    }

    public final void c(CompletableDisposable completableDisposable) {
        CompletableDisposable[] completableDisposableArr;
        while (true) {
            AtomicReference<CompletableDisposable[]> atomicReference = this.f56459a;
            CompletableDisposable[] completableDisposableArr2 = atomicReference.get();
            int length = completableDisposableArr2.length;
            if (length == 0) {
                return;
            }
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    i12 = -1;
                    break;
                } else if (completableDisposableArr2[i12] == completableDisposable) {
                    break;
                } else {
                    i12++;
                }
            }
            if (i12 < 0) {
                return;
            }
            if (length == 1) {
                completableDisposableArr = f56457d;
            } else {
                CompletableDisposable[] completableDisposableArr3 = new CompletableDisposable[length - 1];
                System.arraycopy(completableDisposableArr2, 0, completableDisposableArr3, 0, i12);
                System.arraycopy(completableDisposableArr2, i12 + 1, completableDisposableArr3, i12, (length - i12) - 1);
                completableDisposableArr = completableDisposableArr3;
            }
            while (!atomicReference.compareAndSet(completableDisposableArr2, completableDisposableArr)) {
                if (atomicReference.get() != completableDisposableArr2) {
                }
            }
            return;
        }
    }

    @Override // uu1.b
    public final void onComplete() {
        if (this.f56460b.compareAndSet(false, true)) {
            for (CompletableDisposable completableDisposable : this.f56459a.getAndSet(f56458e)) {
                completableDisposable.downstream.onComplete();
            }
        }
    }

    @Override // uu1.b
    public final void onError(Throwable th2) {
        io.reactivex.internal.functions.a.b(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f56460b.compareAndSet(false, true)) {
            bv1.a.b(th2);
            return;
        }
        this.f56461c = th2;
        for (CompletableDisposable completableDisposable : this.f56459a.getAndSet(f56458e)) {
            completableDisposable.downstream.onError(th2);
        }
    }

    @Override // uu1.b
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (this.f56459a.get() == f56458e) {
            bVar.dispose();
        }
    }
}
