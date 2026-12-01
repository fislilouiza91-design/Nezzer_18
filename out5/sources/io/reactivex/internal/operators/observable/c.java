package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c<T, U extends Collection<? super T>> extends io.reactivex.internal.operators.observable.a<T, U> {
    public final long b;
    public final long c;
    public final TimeUnit d;
    public final uu1.r e;
    public final Callable<U> f;
    public final int g;

    public static final class a<T, U extends Collection<? super T>> extends io.reactivex.internal.observers.e<T, U, U> implements Runnable, io.reactivex.disposables.b {
        public final Callable<U> f;
        public final long g;
        public final TimeUnit h;
        public final int i;
        public final uu1.r.c j;
        public U k;
        public io.reactivex.disposables.b l;
        public io.reactivex.disposables.b m;
        public long n;
        public long o;

        public a(io.reactivex.observers.c cVar, Callable callable, long j, TimeUnit timeUnit, int i, uu1.r.c cVar2) {
            super(cVar, new MpscLinkedQueue());
            this.f = callable;
            this.g = j;
            this.h = timeUnit;
            this.i = i;
            this.j = cVar2;
        }

        @Override // io.reactivex.internal.observers.e
        public final void a(io.reactivex.observers.c cVar, Object obj) {
            cVar.onNext((Collection) obj);
        }

        @Override // io.reactivex.disposables.b
        public final void dispose() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.m.dispose();
            this.j.dispose();
            synchronized (this) {
                this.k = null;
            }
        }

        @Override // io.reactivex.disposables.b
        public final boolean isDisposed() {
            return this.d;
        }

        @Override // uu1.q
        public final void onComplete() {
            U u;
            this.j.dispose();
            synchronized (this) {
                u = this.k;
                this.k = null;
            }
            if (u != null) {
                this.c.offer(u);
                this.e = true;
                if (b()) {
                    com.google.android.gms.common.internal.w.c(this.c, this.b, this, this);
                }
            }
        }

        @Override // uu1.q
        public final void onError(Throwable th) {
            synchronized (this) {
                this.k = null;
            }
            this.b.onError(th);
            this.j.dispose();
        }

        @Override // uu1.q
        public final void onNext(T t) {
            synchronized (this) {
                try {
                    U u = this.k;
                    if (u == null) {
                        return;
                    }
                    u.add(t);
                    if (u.size() < this.i) {
                        return;
                    }
                    this.k = null;
                    this.n++;
                    c(u, this);
                    try {
                        U uCall = this.f.call();
                        io.reactivex.internal.functions.a.b(uCall, "The buffer supplied is null");
                        U u2 = uCall;
                        synchronized (this) {
                            this.k = u2;
                            this.o++;
                        }
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.a(th);
                        this.b.onError(th);
                        dispose();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // uu1.q
        public final void onSubscribe(io.reactivex.disposables.b bVar) {
            io.reactivex.observers.c cVar = this.b;
            if (DisposableHelper.validate(this.m, bVar)) {
                this.m = bVar;
                try {
                    U uCall = this.f.call();
                    io.reactivex.internal.functions.a.b(uCall, "The buffer supplied is null");
                    this.k = uCall;
                    cVar.onSubscribe(this);
                    TimeUnit timeUnit = this.h;
                    uu1.r.c cVar2 = this.j;
                    long j = this.g;
                    this.l = cVar2.c(this, j, j, timeUnit);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.a(th);
                    bVar.dispose();
                    EmptyDisposable.error(th, cVar);
                    this.j.dispose();
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                U uCall = this.f.call();
                io.reactivex.internal.functions.a.b(uCall, "The bufferSupplier returned a null buffer");
                U u = uCall;
                synchronized (this) {
                    U u2 = this.k;
                    if (u2 != null && this.n == this.o) {
                        this.k = u;
                        c(u2, this);
                    }
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.a(th);
                dispose();
                this.b.onError(th);
            }
        }
    }

    public static final class b<T, U extends Collection<? super T>> extends io.reactivex.internal.observers.e<T, U, U> implements Runnable, io.reactivex.disposables.b {
        public final Callable<U> f;
        public final long g;
        public final TimeUnit h;
        public final uu1.r i;
        public io.reactivex.disposables.b j;
        public U k;
        public final AtomicReference<io.reactivex.disposables.b> l;

        public b(io.reactivex.observers.c cVar, Callable callable, long j, TimeUnit timeUnit, uu1.r rVar) {
            super(cVar, new MpscLinkedQueue());
            this.l = new AtomicReference<>();
            this.f = callable;
            this.g = j;
            this.h = timeUnit;
            this.i = rVar;
        }

        @Override // io.reactivex.internal.observers.e
        public final void a(io.reactivex.observers.c cVar, Object obj) {
            this.b.onNext((Collection) obj);
        }

        @Override // io.reactivex.disposables.b
        public final void dispose() {
            DisposableHelper.dispose(this.l);
            this.j.dispose();
        }

        @Override // io.reactivex.disposables.b
        public final boolean isDisposed() {
            return this.l.get() == DisposableHelper.DISPOSED;
        }

        @Override // uu1.q
        public final void onComplete() {
            U u;
            synchronized (this) {
                u = this.k;
                this.k = null;
            }
            if (u != null) {
                this.c.offer(u);
                this.e = true;
                if (b()) {
                    com.google.android.gms.common.internal.w.c(this.c, this.b, (io.reactivex.disposables.b) null, this);
                }
            }
            DisposableHelper.dispose(this.l);
        }

        @Override // uu1.q
        public final void onError(Throwable th) {
            synchronized (this) {
                this.k = null;
            }
            this.b.onError(th);
            DisposableHelper.dispose(this.l);
        }

        @Override // uu1.q
        public final void onNext(T t) {
            synchronized (this) {
                try {
                    U u = this.k;
                    if (u == null) {
                        return;
                    }
                    u.add(t);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // uu1.q
        public final void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.j, bVar)) {
                this.j = bVar;
                try {
                    U uCall = this.f.call();
                    io.reactivex.internal.functions.a.b(uCall, "The buffer supplied is null");
                    this.k = uCall;
                    this.b.onSubscribe(this);
                    if (!this.d) {
                        uu1.r rVar = this.i;
                        long j = this.g;
                        io.reactivex.disposables.b bVarE = rVar.e(this, j, j, this.h);
                        AtomicReference<io.reactivex.disposables.b> atomicReference = this.l;
                        while (!atomicReference.compareAndSet(null, bVarE)) {
                            if (atomicReference.get() != null) {
                                bVarE.dispose();
                                return;
                            }
                        }
                    }
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.a(th);
                    dispose();
                    EmptyDisposable.error(th, this.b);
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            U u;
            try {
                U uCall = this.f.call();
                io.reactivex.internal.functions.a.b(uCall, "The bufferSupplier returned a null buffer");
                U u2 = uCall;
                synchronized (this) {
                    try {
                        u = this.k;
                        if (u != null) {
                            this.k = u2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (u == null) {
                    DisposableHelper.dispose(this.l);
                    return;
                }
                AtomicInteger atomicInteger = this.a;
                int i = atomicInteger.get();
                io.reactivex.observers.c cVar = this.b;
                MpscLinkedQueue mpscLinkedQueue = this.c;
                if (i == 0 && atomicInteger.compareAndSet(0, 1)) {
                    a(cVar, u);
                    if (atomicInteger.addAndGet(-1) == 0) {
                        return;
                    }
                } else {
                    mpscLinkedQueue.offer(u);
                    if (!b()) {
                        return;
                    }
                }
                com.google.android.gms.common.internal.w.c(mpscLinkedQueue, cVar, this, this);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.a(th2);
                this.b.onError(th2);
                dispose();
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.c$c, reason: collision with other inner class name */
    public static final class RunnableC0075c<T, U extends Collection<? super T>> extends io.reactivex.internal.observers.e<T, U, U> implements Runnable, io.reactivex.disposables.b {
        public final Callable<U> f;
        public final long g;
        public final long h;
        public final TimeUnit i;
        public final uu1.r.c j;
        public final LinkedList k;
        public io.reactivex.disposables.b l;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.c$c$a */
        public final class a implements Runnable {
            public final U a;

            public a(U u) {
                this.a = u;
            }

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (RunnableC0075c.this) {
                    RunnableC0075c.this.k.remove(this.a);
                }
                RunnableC0075c runnableC0075c = RunnableC0075c.this;
                runnableC0075c.c(this.a, runnableC0075c.j);
            }
        }

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.c$c$b */
        public final class b implements Runnable {
            public final U a;

            public b(U u) {
                this.a = u;
            }

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (RunnableC0075c.this) {
                    RunnableC0075c.this.k.remove(this.a);
                }
                RunnableC0075c runnableC0075c = RunnableC0075c.this;
                runnableC0075c.c(this.a, runnableC0075c.j);
            }
        }

        public RunnableC0075c(io.reactivex.observers.c cVar, Callable callable, long j, long j2, TimeUnit timeUnit, uu1.r.c cVar2) {
            super(cVar, new MpscLinkedQueue());
            this.f = callable;
            this.g = j;
            this.h = j2;
            this.i = timeUnit;
            this.j = cVar2;
            this.k = new LinkedList();
        }

        @Override // io.reactivex.internal.observers.e
        public final void a(io.reactivex.observers.c cVar, Object obj) {
            cVar.onNext((Collection) obj);
        }

        @Override // io.reactivex.disposables.b
        public final void dispose() {
            if (this.d) {
                return;
            }
            this.d = true;
            synchronized (this) {
                this.k.clear();
            }
            this.l.dispose();
            this.j.dispose();
        }

        @Override // io.reactivex.disposables.b
        public final boolean isDisposed() {
            return this.d;
        }

        @Override // uu1.q
        public final void onComplete() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.k);
                this.k.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.c.offer((Collection) it.next());
            }
            this.e = true;
            if (b()) {
                com.google.android.gms.common.internal.w.c(this.c, this.b, this.j, this);
            }
        }

        @Override // uu1.q
        public final void onError(Throwable th) {
            this.e = true;
            synchronized (this) {
                this.k.clear();
            }
            this.b.onError(th);
            this.j.dispose();
        }

        @Override // uu1.q
        public final void onNext(T t) {
            synchronized (this) {
                try {
                    Iterator it = this.k.iterator();
                    while (it.hasNext()) {
                        ((Collection) it.next()).add(t);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // uu1.q
        public final void onSubscribe(io.reactivex.disposables.b bVar) {
            uu1.r.c cVar = this.j;
            io.reactivex.observers.c cVar2 = this.b;
            if (DisposableHelper.validate(this.l, bVar)) {
                this.l = bVar;
                try {
                    U uCall = this.f.call();
                    io.reactivex.internal.functions.a.b(uCall, "The buffer supplied is null");
                    U u = uCall;
                    this.k.add(u);
                    cVar2.onSubscribe(this);
                    TimeUnit timeUnit = this.i;
                    uu1.r.c cVar3 = this.j;
                    long j = this.h;
                    cVar3.c(this, j, j, timeUnit);
                    cVar.b(new b(u), this.g, this.i);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.a(th);
                    bVar.dispose();
                    EmptyDisposable.error(th, cVar2);
                    cVar.dispose();
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.d) {
                return;
            }
            try {
                U uCall = this.f.call();
                io.reactivex.internal.functions.a.b(uCall, "The bufferSupplier returned a null buffer");
                U u = uCall;
                synchronized (this) {
                    try {
                        if (this.d) {
                            return;
                        }
                        this.k.add(u);
                        this.j.b(new a(u), this.g, this.i);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.a(th2);
                this.b.onError(th2);
                dispose();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(PublishSubject publishSubject, long j, long j2, uu1.r rVar, Callable callable) {
        super(publishSubject);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.b = j;
        this.c = j2;
        this.d = timeUnit;
        this.e = rVar;
        this.f = callable;
        this.g = Integer.MAX_VALUE;
    }

    @Override // uu1.l
    public final void j(uu1.q<? super U> qVar) {
        long j = this.c;
        uu1.o<T> oVar = this.a;
        long j2 = this.b;
        if (j2 == j && this.g == Integer.MAX_VALUE) {
            oVar.subscribe(new b(new io.reactivex.observers.c(qVar), this.f, j2, this.d, this.e));
            return;
        }
        uu1.r.c cVarA = this.e.a();
        long j3 = this.b;
        long j4 = this.c;
        if (j3 == j4) {
            oVar.subscribe(new a(new io.reactivex.observers.c(qVar), this.f, j3, this.d, this.g, cVarA));
        } else {
            oVar.subscribe(new RunnableC0075c(new io.reactivex.observers.c(qVar), this.f, j3, j4, this.d, cVarA));
        }
    }
}
