package io.reactivex.internal.operators.observable;

import io.reactivex.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l<T> extends uu1.l<T> {
    public final T[] a;

    public static final class a<T> extends io.reactivex.internal.observers.b<T> {
        public final uu1.q<? super T> a;
        public final T[] b;
        public int c;
        public boolean d;
        public volatile boolean e;

        public a(uu1.q<? super T> qVar, T[] tArr) {
            this.a = qVar;
            this.b = tArr;
        }

        @Override // av1.g
        public final void clear() {
            this.c = this.b.length;
        }

        @Override // io.reactivex.disposables.b
        public final void dispose() {
            this.e = true;
        }

        @Override // io.reactivex.disposables.b
        public final boolean isDisposed() {
            return this.e;
        }

        @Override // av1.g
        public final boolean isEmpty() {
            return this.c == this.b.length;
        }

        @Override // av1.g
        @Nullable
        public final T poll() {
            int i = this.c;
            T[] tArr = this.b;
            if (i == tArr.length) {
                return null;
            }
            this.c = i + 1;
            T t = tArr[i];
            io.reactivex.internal.functions.a.b(t, "The array element is null");
            return t;
        }

        @Override // av1.c
        public final int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.d = true;
            return 1;
        }
    }

    public l(T[] tArr) {
        this.a = tArr;
    }

    @Override // uu1.l
    public final void j(uu1.q<? super T> qVar) {
        T[] tArr = this.a;
        a aVar = new a(qVar, tArr);
        qVar.onSubscribe(aVar);
        if (aVar.d) {
            return;
        }
        int length = tArr.length;
        for (int i = 0; i < length && !aVar.e; i++) {
            T t = tArr[i];
            if (t == null) {
                aVar.a.onError(new NullPointerException(androidx.core.os.l.c(i, "The element at index ", " is null")));
                return;
            }
            aVar.a.onNext(t);
        }
        if (aVar.e) {
            return;
        }
        aVar.a.onComplete();
    }
}
