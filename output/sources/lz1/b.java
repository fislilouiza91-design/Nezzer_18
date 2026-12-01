package lz1;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b<T> implements a<Long, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mz1.c<Reference<T>> f61593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReentrantLock f61594b;

    public b() {
        mz1.c<Reference<T>> cVar = new mz1.c<>();
        cVar.f62569b = 16;
        cVar.f62570c = 21;
        cVar.f62568a = new mz1.c.a[16];
        this.f61593a = cVar;
        this.f61594b = new ReentrantLock();
    }

    @Override // lz1.a
    public final void a(Long l12, Object obj) {
        this.f61593a.b(l12.longValue(), new WeakReference(obj));
    }

    @Override // lz1.a
    public final Object b(Long l12) {
        Reference<T> referenceA = this.f61593a.a(l12.longValue());
        if (referenceA != null) {
            return referenceA.get();
        }
        return null;
    }

    @Override // lz1.a
    public final void c(int i12) {
        this.f61593a.d((i12 * 5) / 3);
    }

    @Override // lz1.a
    public final void clear() {
        ReentrantLock reentrantLock = this.f61594b;
        reentrantLock.lock();
        try {
            mz1.c<Reference<T>> cVar = this.f61593a;
            cVar.f62571d = 0;
            Arrays.fill(cVar.f62568a, (Object) null);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // lz1.a
    public final boolean d(Long l12, Object obj) {
        Long l13 = l12;
        ReentrantLock reentrantLock = this.f61594b;
        reentrantLock.lock();
        try {
            if (f(l13.longValue()) != obj || obj == null) {
                reentrantLock.unlock();
                return false;
            }
            reentrantLock.lock();
            try {
                this.f61593a.c(l13.longValue());
                reentrantLock.unlock();
                return true;
            } finally {
                reentrantLock.unlock();
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // lz1.a
    public final void e(ArrayList arrayList) {
        ReentrantLock reentrantLock = this.f61594b;
        reentrantLock.lock();
        try {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                this.f61593a.c(((Long) it.next()).longValue());
            }
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final T f(long j12) {
        ReentrantLock reentrantLock = this.f61594b;
        reentrantLock.lock();
        try {
            Reference<T> referenceA = this.f61593a.a(j12);
            reentrantLock.unlock();
            if (referenceA != null) {
                return referenceA.get();
            }
            return null;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void g(long j12, T t7) {
        ReentrantLock reentrantLock = this.f61594b;
        reentrantLock.lock();
        try {
            this.f61593a.b(j12, new WeakReference(t7));
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // lz1.a
    public final Object get(Long l12) {
        return f(l12.longValue());
    }

    @Override // lz1.a
    public final void lock() {
        this.f61594b.lock();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lz1.a
    public final void put(Long l12, Object obj) {
        g(l12.longValue(), obj);
    }

    @Override // lz1.a
    public final void remove(Long l12) {
        Long l13 = l12;
        ReentrantLock reentrantLock = this.f61594b;
        reentrantLock.lock();
        try {
            this.f61593a.c(l13.longValue());
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // lz1.a
    public final void unlock() {
        this.f61594b.unlock();
    }
}
