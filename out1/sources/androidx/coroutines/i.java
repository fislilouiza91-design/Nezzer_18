package androidx.coroutines;

import androidx.annotation.NonNull;
import androidx.core.util.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends c<k.a, k, b> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f<b> f2249f = new f<>(10);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f2250g = new a();

    public class a extends c.a<k.a, k, b> {
        @Override // androidx.databinding.c.a
        public final void a(Object obj, Object obj2, int i10, b bVar) {
            k.a aVar = (k.a) obj;
            k kVar = (k) obj2;
            if (i10 == 1) {
                aVar.onItemRangeChanged(kVar, bVar.f2251a, bVar.f2252b);
                return;
            }
            if (i10 == 2) {
                aVar.onItemRangeInserted(kVar, bVar.f2251a, bVar.f2252b);
                return;
            }
            if (i10 == 3) {
                aVar.onItemRangeMoved(kVar, bVar.f2251a, 0, bVar.f2252b);
            } else if (i10 != 4) {
                aVar.onChanged(kVar);
            } else {
                aVar.onItemRangeRemoved(kVar, bVar.f2251a, bVar.f2252b);
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2252b;
    }

    public i() {
        super(f2250g);
    }

    public static b j(int i10, int i11) {
        b bVarAcquire = f2249f.acquire();
        if (bVarAcquire == null) {
            bVarAcquire = new b();
        }
        bVarAcquire.f2251a = i10;
        bVarAcquire.f2252b = i11;
        return bVarAcquire;
    }

    @Override // androidx.coroutines.c
    public final /* bridge */ /* synthetic */ void c(int i10, @NonNull Object obj, Object obj2) {
        throw null;
    }

    public final synchronized void k(@NonNull k kVar, int i10, b bVar) {
        super.c(i10, kVar, bVar);
        f2249f.a(bVar);
    }
}
