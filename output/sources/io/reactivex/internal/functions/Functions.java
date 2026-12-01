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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f56070a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f56071b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f56072c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f56073d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f56074e = new g();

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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final yu1.c<? super T1, ? super T2, ? extends R> f56075a;

        public a(yu1.c<? super T1, ? super T2, ? extends R> cVar) {
            this.f56075a = cVar;
        }

        @Override // yu1.h
        public final Object apply(Object[] objArr) throws Exception {
            Object[] objArr2 = objArr;
            if (objArr2.length == 2) {
                return this.f56075a.apply(objArr2[0], objArr2[1]);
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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Serializable f56076a;

        public f(Serializable serializable) {
            this.f56076a = serializable;
        }

        @Override // yu1.h
        public final U apply(T t7) throws Exception {
            return (U) this.f56076a;
        }

        @Override // java.util.concurrent.Callable
        public final U call() throws Exception {
            return (U) this.f56076a;
        }
    }

    public static final class g implements yu1.g<Throwable> {
        @Override // yu1.g
        public final void accept(Throwable th2) throws Exception {
            bv1.a.b(new OnErrorNotImplementedException(th2));
        }
    }
}
