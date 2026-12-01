package lz1;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface a<K, T> {
    void a(K k, T t);

    T b(K k);

    void c(int i);

    void clear();

    boolean d(K k, T t);

    void e(ArrayList arrayList);

    T get(K k);

    void lock();

    void put(K k, T t);

    void remove(K k);

    void unlock();
}
