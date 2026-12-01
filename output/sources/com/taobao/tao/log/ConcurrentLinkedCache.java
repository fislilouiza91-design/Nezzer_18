package com.taobao.tao.log;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ConcurrentLinkedCache<E> extends ConcurrentLinkedQueue<E> {
    @NonNull
    public Iterator<E> getIteratorAndClear() {
        synchronized (this) {
            try {
                try {
                    if (!isEmpty()) {
                        ArrayList arrayList = new ArrayList(this);
                        clear();
                        return arrayList.iterator();
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
                return new Iterator<E>() { // from class: com.taobao.tao.log.ConcurrentLinkedCache.1
                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return false;
                    }

                    @Override // java.util.Iterator
                    public E next() {
                        return null;
                    }
                };
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
