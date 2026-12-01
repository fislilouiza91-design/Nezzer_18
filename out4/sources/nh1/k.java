package nh1;

import android.content.Context;
import com.braintreepayments.api.j1;
import com.braintreepayments.api.n2;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k extends w {
    public ev1.a<Executor> a;
    public com.google.android.datatransport.runtime.dagger.internal.c b;
    public ev1.a c;
    public n2 d;
    public ev1.a<th1.n> e;
    public ev1.a<v> f;

    public static final class a {
        public Context a;

        public final k a() {
            Context context = this.a;
            if (context == null) {
                throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
            }
            k kVar = new k();
            kVar.a = com.google.android.datatransport.runtime.dagger.internal.a.a(o.a.a);
            com.google.android.datatransport.runtime.dagger.internal.c cVar = new com.google.android.datatransport.runtime.dagger.internal.c(context);
            kVar.b = cVar;
            kVar.c = com.google.android.datatransport.runtime.dagger.internal.a.a(new io.reactivex.internal.operators.completable.a(cVar, new oh1.i(cVar)));
            com.google.android.datatransport.runtime.dagger.internal.c cVar2 = kVar.b;
            kVar.d = new n2(cVar2);
            ev1.a<th1.n> aVarA = com.google.android.datatransport.runtime.dagger.internal.a.a(new th1.o(kVar.d, com.google.android.datatransport.runtime.dagger.internal.a.a(new j1(cVar2))));
            kVar.e = aVarA;
            rh1.f fVar = new rh1.f();
            com.google.android.datatransport.runtime.dagger.internal.c cVar3 = kVar.b;
            com.etao.feimagesearch.result.n nVar = new com.etao.feimagesearch.result.n(cVar3, aVarA, fVar);
            ev1.a<Executor> aVar = kVar.a;
            ev1.a aVar2 = kVar.c;
            kVar.f = com.google.android.datatransport.runtime.dagger.internal.a.a(new x(new rh1.c(aVar, aVar2, nVar, aVarA, aVarA), new sh1.g(cVar3, aVar2, aVarA, nVar, aVar, aVarA, aVarA), new sh1.j(aVar, aVarA, nVar, aVarA)));
            return kVar;
        }
    }
}
