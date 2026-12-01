package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class ObservableZip<T, R> extends uu1.l<R> {
    public final uu1.o<? extends T>[] a;
    public final ArrayList b;
    public final yu1.h<? super Object[], ? extends R> c;
    public final int d;

    public static final class ZipCoordinator<T, R> extends AtomicInteger implements io.reactivex.disposables.b {
        private static final long serialVersionUID = 2983708048395377667L;
        volatile boolean cancelled;
        final boolean delayError;
        final uu1.q<? super R> downstream;
        final a<T, R>[] observers;
        final T[] row;
        final yu1.h<? super Object[], ? extends R> zipper;

        public ZipCoordinator(uu1.q<? super R> qVar, yu1.h<? super Object[], ? extends R> hVar, int i, boolean z) {
            this.downstream = qVar;
            this.zipper = hVar;
            this.observers = new a[i];
            this.row = (T[]) new Object[i];
            this.delayError = z;
        }

        public void cancel() {
            clear();
            cancelSources();
        }

        public void cancelSources() {
            for (a<T, R> aVar : this.observers) {
                DisposableHelper.dispose(aVar.e);
            }
        }

        public boolean checkTerminated(boolean z, boolean z2, uu1.q<? super R> qVar, boolean z3, a<?, ?> aVar) {
            if (this.cancelled) {
                cancel();
                return true;
            }
            if (!z) {
                return false;
            }
            if (z3) {
                if (!z2) {
                    return false;
                }
                Throwable th = aVar.d;
                this.cancelled = true;
                cancel();
                if (th != null) {
                    qVar.onError(th);
                } else {
                    qVar.onComplete();
                }
                return true;
            }
            Throwable th2 = aVar.d;
            if (th2 != null) {
                this.cancelled = true;
                cancel();
                qVar.onError(th2);
                return true;
            }
            if (!z2) {
                return false;
            }
            this.cancelled = true;
            cancel();
            qVar.onComplete();
            return true;
        }

        public void clear() {
            for (a<T, R> aVar : this.observers) {
                aVar.b.clear();
            }
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            cancelSources();
            if (getAndIncrement() == 0) {
                clear();
            }
        }

        public void drain() {
            Throwable th;
            if (getAndIncrement() != 0) {
                return;
            }
            a<T, R>[] aVarArr = this.observers;
            uu1.q<? super R> qVar = this.downstream;
            T[] tArr = this.row;
            boolean z = this.delayError;
            int iAddAndGet = 1;
            while (true) {
                int i = 0;
                int i2 = 0;
                for (a<T, R> aVar : aVarArr) {
                    if (tArr[i2] == null) {
                        boolean z2 = aVar.c;
                        T tPoll = aVar.b.poll();
                        boolean z3 = tPoll == null;
                        if (checkTerminated(z2, z3, qVar, z, aVar)) {
                            return;
                        }
                        if (z3) {
                            i++;
                        } else {
                            tArr[i2] = tPoll;
                        }
                    } else if (aVar.c && !z && (th = aVar.d) != null) {
                        this.cancelled = true;
                        cancel();
                        qVar.onError(th);
                        return;
                    }
                    i2++;
                }
                if (i != 0) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        R rApply = this.zipper.apply(tArr.clone());
                        io.reactivex.internal.functions.a.b(rApply, "The zipper returned a null value");
                        qVar.onNext(rApply);
                        Arrays.fill(tArr, (Object) null);
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.a(th2);
                        cancel();
                        qVar.onError(th2);
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void subscribe(uu1.o<? extends T>[] oVarArr, int i) {
            a<T, R>[] aVarArr = this.observers;
            int length = aVarArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                aVarArr[i2] = new a<>(this, i);
            }
            lazySet(0);
            this.downstream.onSubscribe(this);
            for (int i3 = 0; i3 < length && !this.cancelled; i3++) {
                oVarArr[i3].subscribe(aVarArr[i3]);
            }
        }
    }

    public static final class a<T, R> implements uu1.q<T> {
        public final ZipCoordinator<T, R> a;
        public final io.reactivex.internal.queue.a<T> b;
        public volatile boolean c;
        public Throwable d;
        public final AtomicReference<io.reactivex.disposables.b> e = new AtomicReference<>();

        public a(ZipCoordinator<T, R> zipCoordinator, int i) {
            this.a = zipCoordinator;
            this.b = new io.reactivex.internal.queue.a<>(i);
        }

        @Override // uu1.q
        public final void onComplete() {
            this.c = true;
            this.a.drain();
        }

        @Override // uu1.q
        public final void onError(Throwable th) {
            this.d = th;
            this.c = true;
            this.a.drain();
        }

        @Override // uu1.q
        public final void onNext(T t) {
            this.b.offer(t);
            this.a.drain();
        }

        @Override // uu1.q
        public final void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this.e, bVar);
        }
    }

    public ObservableZip(uu1.o[] oVarArr, ArrayList arrayList, yu1.h hVar, int i) {
        this.a = oVarArr;
        this.b = arrayList;
        this.c = hVar;
        this.d = i;
    }

    @Override // uu1.l
    public final void j(uu1.q<? super R> qVar) {
        int length;
        uu1.o<? extends T>[] oVarArr = this.a;
        if (oVarArr == null) {
            oVarArr = new uu1.l[8];
            length = 0;
            for (uu1.o<? extends T> oVar : this.b) {
                if (length == oVarArr.length) {
                    uu1.o<? extends T>[] oVarArr2 = new uu1.o[(length >> 2) + length];
                    System.arraycopy(oVarArr, 0, oVarArr2, 0, length);
                    oVarArr = oVarArr2;
                }
                oVarArr[length] = oVar;
                length++;
            }
        } else {
            length = oVarArr.length;
        }
        if (length == 0) {
            EmptyDisposable.complete(qVar);
        } else {
            new ZipCoordinator(qVar, this.c, length, false).subscribe(oVarArr, this.d);
        }
    }
}
