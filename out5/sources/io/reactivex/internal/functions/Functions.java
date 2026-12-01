package io.reactivex.internal.functions;

import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.io.Serializable;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class Functions {
    public static final e a = new e();
    public static final d b = new d();
    public static final b c = new b();
    public static final c d = new c();
    public static final g e = new g();

    public enum HashSetCallable implements Callable<Set<Object>> {
        INSTANCE;

        @Override // java.util.concurrent.Callable
        public Set<Object> call() throws Exception {
            return new HashSet();
        }
    }

    public enum NaturalComparator implements Comparator<Object> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    public static final class a<T1, T2, R> implements h<Object[], R> {
        public final yu1.c<? super T1, ? super T2, ? extends R> a;

        public a(yu1.c<? super T1, ? super T2, ? extends R> cVar) {
            this.a = cVar;
        }

        @Override // yu1.h
        public final Object apply(Object[] objArr) throws Exception {
            Object[] objArr2 = objArr;
            if (objArr2.length == 2) {
                return this.a.apply(objArr2[0], objArr2[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr2.length);
        }
    }

    public static final class b implements yu1.a {
        @Override // yu1.a
        public final void run() {
        }

        public final String toString() {
            return "EmptyAction";
        }
    }

    public static final class c implements yu1.g<Object> {
        @Override // yu1.g
        public final void accept(Object obj) {
        }

        public final String toString() {
            return "EmptyConsumer";
        }
    }

    public static final class d implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
        }

        public final String toString() {
            return "EmptyRunnable";
        }
    }

    public static final class e implements h<Object, Object> {
        @Override // yu1.h
        public final Object apply(Object obj) {
            return obj;
        }

        public final String toString() {
            return "IdentityFunction";
        }
    }

    public static final class f<T, U> implements Callable<U>, h<T, U> {
        public final Serializable a;

        public f(Serializable serializable) {
            this.a = serializable;
        }

        @Override // yu1.h
        public final U apply(T t) throws Exception {
            return (U) this.a;
        }

        @Override // java.util.concurrent.Callable
        public final U call() throws Exception {
            return (U) this.a;
        }
    }

    public static final class g implements yu1.g<Throwable> {
        @Override // yu1.g
        public final void accept(Throwable th) throws Exception {
            bv1.a.b(new OnErrorNotImplementedException(th));
        }
    }
}
