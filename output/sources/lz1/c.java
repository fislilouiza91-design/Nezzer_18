package lz1;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c<K, T> implements a<K, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<K, Reference<T>> f61595a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReentrantLock f61596b = new ReentrantLock();

    @Override // lz1.a
    public final void a(K k12, T t7) {
        this.f61595a.put(k12, new WeakReference(t7));
    }

    @Override // lz1.a
    public final T b(K k12) {
        Reference<T> reference = this.f61595a.get(k12);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // lz1.a
    public final void clear() {
        ReentrantLock reentrantLock = this.f61596b;
        reentrantLock.lock();
        try {
            this.f61595a.clear();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // lz1.a
    public final boolean d(K k12, T t7) {
        ReentrantLock reentrantLock = this.f61596b;
        reentrantLock.lock();
        try {
            if (get(k12) != t7 || t7 == null) {
                return false;
            }
            remove(k12);
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // lz1.a
    public final void e(ArrayList arrayList) {
        ReentrantLock reentrantLock = this.f61596b;
        reentrantLock.lock();
        try {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                this.f61595a.remove(it.next());
            }
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // lz1.a
    public final T get(K k12) {
        ReentrantLock reentrantLock = this.f61596b;
        reentrantLock.lock();
        try {
            Reference<T> reference = this.f61595a.get(k12);
            reentrantLock.unlock();
            if (reference != null) {
                return reference.get();
            }
            return null;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // lz1.a
    public final void lock() {
        this.f61596b.lock();
    }

    @Override // lz1.a
    public final void put(K k12, T t7) {
        ReentrantLock reentrantLock = this.f61596b;
        reentrantLock.lock();
        try {
            this.f61595a.put(k12, new WeakReference(t7));
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // lz1.a
    public final void remove(K k12) {
        ReentrantLock reentrantLock = this.f61596b;
        reentrantLock.lock();
        try {
            this.f61595a.remove(k12);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // lz1.a
    public final void unlock() {
        this.f61596b.unlock();
    }

    @Override // lz1.a
    public final void c(int i12) {
    }
}
