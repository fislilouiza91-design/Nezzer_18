package uf1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b<K, V> extends androidx.collection.a<K, V> {
    public int a;

    public final void clear() {
        this.a = 0;
        super/*androidx.collection.h*/.clear();
    }

    public final int hashCode() {
        if (this.a == 0) {
            this.a = super/*androidx.collection.h*/.hashCode();
        }
        return this.a;
    }

    public final V put(K k, V v) {
        this.a = 0;
        return (V) super/*androidx.collection.h*/.put(k, v);
    }

    public final void putAll(androidx.collection.h<? extends K, ? extends V> hVar) {
        this.a = 0;
        super/*androidx.collection.h*/.putAll(hVar);
    }

    public final V removeAt(int i) {
        this.a = 0;
        return (V) super/*androidx.collection.h*/.removeAt(i);
    }

    public final V setValueAt(int i, V v) {
        this.a = 0;
        return (V) super/*androidx.collection.h*/.setValueAt(i, v);
    }
}
