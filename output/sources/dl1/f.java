package dl1;

import android.content.Context;
import com.google.firebase.components.j;
import com.google.firebase.components.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {

    public interface a<T> {
        String a(Context context);
    }

    public static com.google.firebase.components.a<?> a(String str, String str2) {
        dl1.a aVar = new dl1.a(str, str2);
        com.google.firebase.components.a.C0383a c0383aA = com.google.firebase.components.a.a(d.class);
        c0383aA.f46367e = 1;
        c0383aA.f46368f = new com.alibaba.aliexpress.android.search.activate.nav.activate.f(aVar, 4);
        return c0383aA.b();
    }

    public static com.google.firebase.components.a<?> b(final String str, final a<Context> aVar) {
        com.google.firebase.components.a.C0383a c0383aA = com.google.firebase.components.a.a(d.class);
        c0383aA.f46367e = 1;
        c0383aA.a(j.a(Context.class));
        c0383aA.f46368f = new com.google.firebase.components.d() { // from class: dl1.e
            @Override // com.google.firebase.components.d
            public final Object create(com.google.firebase.components.b bVar) {
                return new a(str, aVar.a((Context) ((q) bVar).a(Context.class)));
            }
        };
        return c0383aA.b();
    }
}
