package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;
import uu1.r;
import uu1.s;
import uu1.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a<T> extends s<T> {
    public final c a;
    public final long b;
    public final TimeUnit c;
    public final r d;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.single.a$a, reason: collision with other inner class name */
    public final class C0077a implements t<T> {
        public final SequentialDisposable a;
        public final t<? super T> b;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.single.a$a$a, reason: collision with other inner class name */
        public final class RunnableC0078a implements Runnable {
            public final Throwable a;

            public RunnableC0078a(Throwable th) {
                this.a = th;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C0077a.this.b.onError(this.a);
            }
        }

        /* JADX INFO: renamed from: io.reactivex.internal.operators.single.a$a$b */
        public final class b implements Runnable {
            public final T a;

            public b(T t) {
                this.a = t;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C0077a.this.b.onSuccess(this.a);
            }
        }

        public C0077a(SequentialDisposable sequentialDisposable, t<? super T> tVar) {
            this.a = sequentialDisposable;
            this.b = tVar;
        }

        @Override // uu1.t
        public final void onError(Throwable th) {
            a aVar = a.this;
            this.a.replace(aVar.d.d(new RunnableC0078a(th), 0L, aVar.c));
        }

        @Override // uu1.t
        public final void onSubscribe(io.reactivex.disposables.b bVar) {
            this.a.replace(bVar);
        }

        @Override // uu1.t
        public final void onSuccess(T t) {
            a aVar = a.this;
            this.a.replace(aVar.d.d(new b(t), aVar.b, aVar.c));
        }
    }

    public a(c cVar, r rVar) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.a = cVar;
        this.b = 400L;
        this.c = timeUnit;
        this.d = rVar;
    }

    @Override // uu1.s
    public final void b(t<? super T> tVar) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        tVar.onSubscribe(sequentialDisposable);
        this.a.a(new C0077a(sequentialDisposable, tVar));
    }
}
