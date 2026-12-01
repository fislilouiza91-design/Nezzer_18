package uf1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b<K, V> extends androidx.collection.a<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f70600a;

    @Override // androidx.collection.h, java.util.Map
    public final void clear() {
        this.f70600a = 0;
        super.clear();
    }

    @Override // androidx.collection.h, java.util.Map
    public final int hashCode() {
        if (this.f70600a == 0) {
            this.f70600a = super.hashCode();
        }
        return this.f70600a;
    }

    @Override // androidx.collection.h, java.util.Map
    public final V put(K k12, V v12) {
        this.f70600a = 0;
        return (V) super.put(k12, v12);
    }

    @Override // androidx.collection.h
    public final void putAll(androidx.collection.h<? extends K, ? extends V> hVar) {
        this.f70600a = 0;
        super.putAll(hVar);
    }

    @Override // androidx.collection.h
    public final V removeAt(int i12) {
        this.f70600a = 0;
        return (V) super.removeAt(i12);
    }

    @Override // androidx.collection.h
    public final V setValueAt(int i12, V v12) {
        this.f70600a = 0;
        return (V) super.setValueAt(i12, v12);
    }
}
