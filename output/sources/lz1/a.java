package lz1;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface a<K, T> {
    void a(K k12, T t7);

    T b(K k12);

    void c(int i12);

    void clear();

    boolean d(K k12, T t7);

    void e(ArrayList arrayList);

    T get(K k12);

    void lock();

    void put(K k12, T t7);

    void remove(K k12);

    void unlock();
}
