package androidx.paging;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class g<Key, Value> extends androidx.paging.c<Key, Value> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3152c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    @GuardedBy("mKeyLock")
    public Integer f3153d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    @GuardedBy("mKeyLock")
    public Integer f3154e = null;

    public static abstract class a<Key, Value> {
    }

    public static class b<Key, Value> extends a<Key, Value> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.paging.e.c<Value> f3155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g<Key, Value> f3156b;

        public b(@NonNull g gVar, int i10, @Nullable f1.a aVar, @NonNull androidx.paging.d.a aVar2) {
            this.f3155a = new androidx.paging.e.c<>(gVar, i10, aVar, aVar2);
            this.f3156b = gVar;
        }
    }

    public static abstract class c<Key, Value> {
    }

    public static class d<Key, Value> extends c<Key, Value> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.paging.e.c<Value> f3157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g<Key, Value> f3158b;

        public d(@NonNull g gVar, @NonNull androidx.paging.d.a aVar) {
            this.f3157a = new androidx.paging.e.c<>(gVar, 0, null, aVar);
            this.f3158b = gVar;
        }
    }

    public static class e<Key> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3159a;

        public e(int i10) {
            this.f3159a = i10;
        }
    }

    public static class f<Key> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Integer f3160a;

        public f(Integer num) {
            this.f3160a = num;
        }
    }

    public static void i(g gVar, Integer num) {
        synchronized (gVar.f3152c) {
            gVar.f3154e = num;
        }
    }

    @Override // androidx.paging.c
    public final void e(int i10, @NonNull f1.a aVar, @NonNull androidx.paging.d.a aVar2) {
        Integer num;
        synchronized (this.f3152c) {
            num = this.f3153d;
        }
        if (num != null) {
            j(new f(num), new b(this, 1, aVar, aVar2));
        } else {
            aVar2.a(1, PageResult.f3102c);
        }
    }

    @Override // androidx.paging.c
    public final void f(int i10, @NonNull f1.a aVar, @NonNull androidx.paging.d.a aVar2) {
        Integer num;
        synchronized (this.f3152c) {
            num = this.f3154e;
        }
        if (num != null) {
            k(new f(num), new b(this, 2, aVar, aVar2));
        } else {
            aVar2.a(2, PageResult.f3102c);
        }
    }

    @Override // androidx.paging.c
    public final void g(@Nullable Object obj, int i10, @NonNull f1.a aVar, @NonNull androidx.paging.d.a aVar2) {
        d dVar = new d(this, aVar2);
        l(new e(i10), dVar);
        androidx.paging.e.c<Value> cVar = dVar.f3157a;
        synchronized (cVar.f3140d) {
            cVar.f3141e = aVar;
        }
    }

    @Override // androidx.paging.c
    @Nullable
    public final Object h(int i10) {
        return null;
    }

    public abstract void j(@NonNull f fVar, @NonNull b bVar);

    public abstract void k(@NonNull f fVar, @NonNull b bVar);

    public abstract void l(@NonNull e eVar, @NonNull d dVar);
}
