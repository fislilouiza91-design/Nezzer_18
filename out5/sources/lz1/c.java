package lz1;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c<K, T> implements a<K, T> {
    public final HashMap<K, Reference<T>> a = new HashMap<>();
    public final ReentrantLock b = new ReentrantLock();

    @Override // lz1.a
    public final void a(K k, T t) {
        this.a.put(k, new WeakReference(t));
    }

    @Override // lz1.a
    public final T b(K k) {
        Reference<T> reference = this.a.get(k);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // lz1.a
    public final void clear() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.a.clear();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // lz1.a
    public final boolean d(K k, T t) {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            if (get(k) != t || t == null) {
                return false;
            }
            remove(k);
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // lz1.a
    public final void e(ArrayList arrayList) {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                this.a.remove(it.next());
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // lz1.a
    public final T get(K k) {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            Reference<T> reference = this.a.get(k);
            reentrantLock.unlock();
            if (reference != null) {
                return reference.get();
            }
            return null;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // lz1.a
    public final void lock() {
        this.b.lock();
    }

    @Override // lz1.a
    public final void put(K k, T t) {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.a.put(k, new WeakReference(t));
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // lz1.a
    public final void remove(K k) {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.a.remove(k);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // lz1.a
    public final void unlock() {
        this.b.unlock();
    }

    @Override // lz1.a
    public final void c(int i) {
    }
}
