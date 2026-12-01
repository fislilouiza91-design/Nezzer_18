package androidx.databinding;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends c<k.a, k, b> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.core.util.f<b> f2777f = new androidx.core.util.f<>(10);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f2778g = new a();

    public class a extends c.a<k.a, k, b> {
        @Override // androidx.databinding.c.a
        public final void a(Object obj, Object obj2, int i12, b bVar) {
            k.a aVar = (k.a) obj;
            k kVar = (k) obj2;
            if (i12 == 1) {
                aVar.onItemRangeChanged(kVar, bVar.f2779a, bVar.f2780b);
                return;
            }
            if (i12 == 2) {
                aVar.onItemRangeInserted(kVar, bVar.f2779a, bVar.f2780b);
                return;
            }
            if (i12 == 3) {
                aVar.onItemRangeMoved(kVar, bVar.f2779a, 0, bVar.f2780b);
            } else if (i12 != 4) {
                aVar.onChanged(kVar);
            } else {
                aVar.onItemRangeRemoved(kVar, bVar.f2779a, bVar.f2780b);
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2780b;
    }

    public i() {
        super(f2778g);
    }

    public static b j(int i12, int i13) {
        b bVarAcquire = f2777f.acquire();
        if (bVarAcquire == null) {
            bVarAcquire = new b();
        }
        bVarAcquire.f2779a = i12;
        bVarAcquire.f2780b = i13;
        return bVarAcquire;
    }

    @Override // androidx.databinding.c
    public final /* bridge */ /* synthetic */ void c(int i12, @NonNull Object obj, Object obj2) {
        throw null;
    }

    public final synchronized void k(@NonNull k kVar, int i12, b bVar) {
        super.c(i12, kVar, bVar);
        f2777f.a(bVar);
    }
}
