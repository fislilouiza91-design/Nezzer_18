package androidx.collection;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends g<Object, Object> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f1327d;

    public b(c cVar) {
        this.f1327d = cVar;
    }

    @Override // androidx.collection.g
    public final void a() {
        this.f1327d.clear();
    }

    @Override // androidx.collection.g
    public final Object b(int i12, int i13) {
        return this.f1327d.f1335b[i12];
    }

    @Override // androidx.collection.g
    public final Map<Object, Object> c() {
        throw new UnsupportedOperationException("not a map");
    }

    @Override // androidx.collection.g
    public final int d() {
        return this.f1327d.f1336c;
    }

    @Override // androidx.collection.g
    public final int e(Object obj) {
        c cVar = this.f1327d;
        return obj == null ? cVar.d() : cVar.c(obj, obj.hashCode());
    }

    @Override // androidx.collection.g
    public final int f(Object obj) {
        c cVar = this.f1327d;
        return obj == null ? cVar.d() : cVar.c(obj, obj.hashCode());
    }

    @Override // androidx.collection.g
    public final void g(Object obj, Object obj2) {
        this.f1327d.add(obj);
    }

    @Override // androidx.collection.g
    public final void h(int i12) {
        this.f1327d.e(i12);
    }

    @Override // androidx.collection.g
    public final Object i(int i12, Object obj) {
        throw new UnsupportedOperationException("not a map");
    }
}
