package t3;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends ThreadPoolExecutor {
    @Override // java.util.concurrent.AbstractExecutorService
    public final <T> RunnableFuture<T> newTaskFor(Runnable runnable, T t7) {
        return new C0944a(runnable, t7);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final <T> RunnableFuture<T> newTaskFor(Callable<T> callable) {
        return new C0944a(callable);
    }

    /* JADX INFO: renamed from: t3.a$a, reason: collision with other inner class name */
    public class C0944a<V> extends FutureTask<V> implements Comparable<C0944a<V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f68825a;

        public C0944a(Callable<V> callable) {
            super(callable);
            this.f68825a = callable;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            Object obj2;
            C0944a<V> c0944a = (C0944a) obj;
            if (this == c0944a) {
                return 0;
            }
            if (c0944a == null) {
                return -1;
            }
            Object obj3 = this.f68825a;
            if (obj3 == null || (obj2 = c0944a.f68825a) == null || !obj3.getClass().equals(obj2.getClass()) || !(obj3 instanceof Comparable)) {
                return 0;
            }
            return ((Comparable) obj3).compareTo(obj2);
        }

        public C0944a(Runnable runnable, V v12) {
            super(runnable, v12);
            this.f68825a = runnable;
        }
    }
}
