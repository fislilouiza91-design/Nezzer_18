package com.alibaba.taffy.core.cache;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class RotationBlockingMap<K, V> implements Serializable {
    private static final int DEFAULT_NUM_BUCKETS = 3;
    private static final long serialVersionUID = -8837572949829754803L;
    private LinkedList<Map<K, V>> buckets;
    private int capacity;
    private a<K, V> listener;
    private final ReentrantReadWriteLock lock;
    private final Condition notEmpty;
    private final Condition notFull;

    public RotationBlockingMap(int i, int i2, a<K, V> aVar) {
        if (i2 < 2) {
            throw new IllegalArgumentException("buckets must be >= 2");
        }
        this.capacity = i;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.lock = reentrantReadWriteLock;
        this.notFull = reentrantReadWriteLock.writeLock().newCondition();
        this.notEmpty = reentrantReadWriteLock.writeLock().newCondition();
        this.buckets = new LinkedList<>();
        for (int i3 = 0; i3 < i2; i3++) {
            this.buckets.add(new HashMap());
        }
    }

    private static void checkNotNull(Object obj) {
        obj.getClass();
    }

    private Map<K, V> extract() {
        Map<K, V> mapRemoveLast = this.buckets.removeLast();
        this.buckets.addFirst(new HashMap());
        if (!mapRemoveLast.isEmpty()) {
            this.notFull.signal();
        }
        return mapRemoveLast;
    }

    private void insert(K k, V v) {
        Iterator<Map<K, V>> it = this.buckets.iterator();
        it.next().put(k, v);
        while (it.hasNext()) {
            it.next().remove(k);
        }
    }

    private void insertReverse(K k, V v) {
        Iterator<Map<K, V>> itDescendingIterator = this.buckets.descendingIterator();
        Map<K, V> next = null;
        while (itDescendingIterator.hasNext()) {
            next = itDescendingIterator.next();
            if (next.containsKey(k)) {
                next.put(k, v);
                return;
            }
        }
        if (next != null) {
            next.put(k, v);
        }
    }

    public boolean containsKey(K k) {
        ReentrantReadWriteLock reentrantReadWriteLock;
        ReentrantReadWriteLock.ReadLock lock;
        this.lock.readLock().lock();
        try {
            Iterator<Map<K, V>> it = this.buckets.iterator();
            while (it.hasNext()) {
                if (it.next().containsKey(k)) {
                    return true;
                }
            }
            return false;
        } finally {
            this.lock.readLock().unlock();
        }
    }

    public V get(K k) {
        this.lock.readLock().lock();
        try {
            for (Map<K, V> map : this.buckets) {
                if (map.containsKey(k)) {
                    return map.get(k);
                }
            }
            return null;
        } finally {
            this.lock.readLock().unlock();
        }
    }

    public boolean isEmpty() {
        ReentrantReadWriteLock reentrantReadWriteLock;
        ReentrantReadWriteLock.ReadLock lock;
        this.lock.readLock().lock();
        try {
            Iterator<Map<K, V>> it = this.buckets.iterator();
            while (it.hasNext()) {
                if (!it.next().isEmpty()) {
                    return false;
                }
            }
            return true;
        } finally {
            this.lock.readLock().unlock();
        }
    }

    public void offer(K k, V v) throws InterruptedException {
        checkNotNull(k);
        this.lock.writeLock().lockInterruptibly();
        try {
            if (containsKey(k)) {
                insertReverse(k, v);
            } else {
                while (this.capacity > 0 && size() == this.capacity) {
                    this.notFull.await();
                }
                insertReverse(k, v);
                this.notEmpty.signal();
            }
        } finally {
            this.lock.writeLock().unlock();
        }
    }

    public void put(K k, V v) throws InterruptedException {
        checkNotNull(k);
        this.lock.writeLock().lockInterruptibly();
        try {
            if (containsKey(k)) {
                insert(k, v);
            } else {
                while (this.capacity > 0 && size() == this.capacity) {
                    this.notFull.await();
                }
                insert(k, v);
                this.notEmpty.signal();
            }
        } finally {
            this.lock.writeLock().unlock();
        }
    }

    public Object remove(K k) {
        this.lock.writeLock().lock();
        try {
            for (Map<K, V> map : this.buckets) {
                if (map.containsKey(k)) {
                    return map.remove(k);
                }
            }
            return null;
        } finally {
            this.lock.writeLock().unlock();
        }
    }

    public Map<K, V> rotate() throws InterruptedException {
        this.lock.writeLock().lockInterruptibly();
        while (isEmpty()) {
            try {
                this.notEmpty.await();
            } catch (Throwable th) {
                this.lock.writeLock().unlock();
                throw th;
            }
        }
        Map<K, V> mapExtract = extract();
        this.lock.writeLock().unlock();
        return mapExtract;
    }

    public int rotateTo(Map<? super K, ? super V> map) throws InterruptedException {
        checkNotNull(map);
        if (map == this) {
            throw new IllegalArgumentException();
        }
        this.lock.writeLock().lockInterruptibly();
        while (isEmpty()) {
            try {
                this.notEmpty.await();
            } catch (Throwable th) {
                this.lock.writeLock().unlock();
                throw th;
            }
        }
        Map<K, V> mapExtract = extract();
        this.lock.writeLock().unlock();
        map.putAll(mapExtract);
        return mapExtract.size();
    }

    public void setListener(a<K, V> aVar) {
    }

    public int size() {
        this.lock.readLock().lock();
        try {
            Iterator<Map<K, V>> it = this.buckets.iterator();
            int size = 0;
            while (it.hasNext()) {
                size += it.next().size();
            }
            this.lock.readLock().unlock();
            return size;
        } catch (Throwable th) {
            this.lock.readLock().unlock();
            throw th;
        }
    }

    public RotationBlockingMap(a<K, V> aVar) {
        this(-1, 3, aVar);
    }

    public RotationBlockingMap(int i) {
        this(-1, i, null);
    }
}
