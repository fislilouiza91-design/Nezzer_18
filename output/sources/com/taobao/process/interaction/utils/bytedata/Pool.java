package com.taobao.process.interaction.utils.bytedata;

import java.util.ArrayDeque;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class Pool<T> {
    protected final ArrayDeque<T> freeObjects;
    public final int max;
    public int peak;

    public interface Poolable {
        void reset();
    }

    public Pool() {
        this(16, Integer.MAX_VALUE);
    }

    public void clear() {
        this.freeObjects.clear();
    }

    public void free(T t7) {
        if (t7 == null) {
            throw new IllegalArgumentException("object cannot be null.");
        }
        if (this.freeObjects.size() < this.max) {
            this.freeObjects.add(t7);
            this.peak = Math.max(this.peak, this.freeObjects.size());
        }
        if (t7 instanceof Poolable) {
            ((Poolable) t7).reset();
        }
    }

    public void freeAll(List<T> list) {
        if (list == null) {
            throw new IllegalArgumentException("object cannot be null.");
        }
        ArrayDeque<T> arrayDeque = this.freeObjects;
        int i12 = this.max;
        for (int i13 = 0; i13 < list.size(); i13++) {
            T t7 = list.get(i13);
            if (t7 != null) {
                if (arrayDeque.size() < i12) {
                    arrayDeque.add(t7);
                }
                if (t7 instanceof Poolable) {
                    ((Poolable) t7).reset();
                }
            }
        }
        this.peak = Math.max(this.peak, arrayDeque.size());
    }

    public int getFree() {
        return this.freeObjects.size();
    }

    public abstract T newObject();

    public T obtain() {
        return this.freeObjects.size() == 0 ? newObject() : this.freeObjects.pop();
    }

    public Pool(int i12) {
        this(i12, Integer.MAX_VALUE);
    }

    public Pool(int i12, int i13) {
        this.freeObjects = new ArrayDeque<>(i12);
        this.max = i13;
    }
}
