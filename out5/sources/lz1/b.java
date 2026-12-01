package lz1;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b<T> implements a<Long, T> {
    public final mz1.c<Reference<T>> a;
    public final ReentrantLock b;

    public b() {
        mz1.c<Reference<T>> cVar = new mz1.c<>();
        cVar.b = 16;
        cVar.c = 21;
        cVar.a = new mz1.c.a[16];
        this.a = cVar;
        this.b = new ReentrantLock();
    }

    @Override // lz1.a
    public final void a(Long l, Object obj) {
        this.a.b(l.longValue(), new WeakReference(obj));
    }

    @Override // lz1.a
    public final Object b(Long l) {
        Reference<T> referenceA = this.a.a(l.longValue());
        if (referenceA != null) {
            return referenceA.get();
        }
        return null;
    }

    @Override // lz1.a
    public final void c(int i) {
        this.a.d((i * 5) / 3);
    }

    @Override // lz1.a
    public final void clear() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            mz1.c<Reference<T>> cVar = this.a;
            cVar.d = 0;
            Arrays.fill(cVar.a, (Object) null);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // lz1.a
    public final boolean d(Long l, Object obj) {
        Long l2 = l;
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            if (f(l2.longValue()) != obj || obj == null) {
                reentrantLock.unlock();
                return false;
            }
            reentrantLock.lock();
            try {
                this.a.c(l2.longValue());
                reentrantLock.unlock();
                return true;
            } finally {
                reentrantLock.unlock();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // lz1.a
    public final void e(ArrayList arrayList) {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                this.a.c(((Long) it.next()).longValue());
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final T f(long j) {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            Reference<T> referenceA = this.a.a(j);
            reentrantLock.unlock();
            if (referenceA != null) {
                return referenceA.get();
            }
            return null;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void g(long j, T t) {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.a.b(j, new WeakReference(t));
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // lz1.a
    public final Object get(Long l) {
        return f(l.longValue());
    }

    @Override // lz1.a
    public final void lock() {
        this.b.lock();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lz1.a
    public final void put(Long l, Object obj) {
        g(l.longValue(), obj);
    }

    @Override // lz1.a
    public final void remove(Long l) {
        Long l2 = l;
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.a.c(l2.longValue());
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // lz1.a
    public final void unlock() {
        this.b.unlock();
    }
}
