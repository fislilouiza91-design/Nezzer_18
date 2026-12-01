package dx1;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[lib.android.paypal.com.magnessdk.c.h.b.values().length];
            a = iArr;
            try {
                iArr[lib.android.paypal.com.magnessdk.c.h.b.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[lib.android.paypal.com.magnessdk.c.h.b.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static dx1.a a(lib.android.paypal.com.magnessdk.c.h.b bVar) throws Exception {
        int i = a.a[bVar.ordinal()];
        if (i != 1) {
            return i != 2 ? new d() : new d();
        }
        c cVar = new c();
        new h();
        cVar.c = new HashMap();
        return cVar;
    }
}
