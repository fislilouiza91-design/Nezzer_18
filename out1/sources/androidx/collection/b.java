package androidx.collection;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends g<Object, Object> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f799d;

    public b(c cVar) {
        this.f799d = cVar;
    }

    @Override // androidx.collection.g
    public final void a() {
        this.f799d.clear();
    }

    @Override // androidx.collection.g
    public final Object b(int i10, int i11) {
        return this.f799d.f807b[i10];
    }

    @Override // androidx.collection.g
    public final Map<Object, Object> c() {
        throw new UnsupportedOperationException("not a map");
    }

    @Override // androidx.collection.g
    public final int d() {
        return this.f799d.f808c;
    }

    @Override // androidx.collection.g
    public final int e(Object obj) {
        c cVar = this.f799d;
        return obj == null ? cVar.d() : cVar.c(obj, obj.hashCode());
    }

    @Override // androidx.collection.g
    public final int f(Object obj) {
        c cVar = this.f799d;
        return obj == null ? cVar.d() : cVar.c(obj, obj.hashCode());
    }

    @Override // androidx.collection.g
    public final void g(Object obj, Object obj2) {
        this.f799d.add(obj);
    }

    @Override // androidx.collection.g
    public final void h(int i10) {
        this.f799d.e(i10);
    }

    @Override // androidx.collection.g
    public final Object i(int i10, Object obj) {
        throw new UnsupportedOperationException("not a map");
    }
}
