package dx1;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51780a;

        static {
            int[] iArr = new int[lib.android.paypal.com.magnessdk.c.h.b.values().length];
            f51780a = iArr;
            try {
                iArr[lib.android.paypal.com.magnessdk.c.h.b.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f51780a[lib.android.paypal.com.magnessdk.c.h.b.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static dx1.a a(lib.android.paypal.com.magnessdk.c.h.b bVar) throws Exception {
        int i12 = a.f51780a[bVar.ordinal()];
        if (i12 != 1) {
            return i12 != 2 ? new d() : new d();
        }
        c cVar = new c();
        new h();
        cVar.f51783c = new HashMap();
        return cVar;
    }
}
