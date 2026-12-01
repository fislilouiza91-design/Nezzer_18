package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.SequentialDisposable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e<T, U> extends uu1.l<T> {
    public final j a;
    public final ObservableTimer b;

    public final class a implements uu1.q<U> {
        public final SequentialDisposable a;
        public final uu1.q<? super T> b;
        public boolean c;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.e$a$a, reason: collision with other inner class name */
        public final class C0076a implements uu1.q<T> {
            public C0076a() {
            }

            @Override // uu1.q
            public final void onComplete() {
                a.this.b.onComplete();
            }

            @Override // uu1.q
            public final void onError(Throwable th) {
                a.this.b.onError(th);
            }

            @Override // uu1.q
            public final void onNext(T t) {
                a.this.b.onNext(t);
            }

            @Override // uu1.q
            public final void onSubscribe(io.reactivex.disposables.b bVar) {
                a.this.a.update(bVar);
            }
        }

        public a(SequentialDisposable sequentialDisposable, uu1.q<? super T> qVar) {
            this.a = sequentialDisposable;
            this.b = qVar;
        }

        @Override // uu1.q
        public final void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            e.this.a.subscribe(new C0076a());
        }

        @Override // uu1.q
        public final void onError(Throwable th) {
            if (this.c) {
                bv1.a.b(th);
            } else {
                this.c = true;
                this.b.onError(th);
            }
        }

        @Override // uu1.q
        public final void onNext(U u) {
            onComplete();
        }

        @Override // uu1.q
        public final void onSubscribe(io.reactivex.disposables.b bVar) {
            this.a.update(bVar);
        }
    }

    public e(j jVar, ObservableTimer observableTimer) {
        this.a = jVar;
        this.b = observableTimer;
    }

    @Override // uu1.l
    public final void j(uu1.q<? super T> qVar) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        qVar.onSubscribe(sequentialDisposable);
        this.b.subscribe(new a(sequentialDisposable, qVar));
    }
}
