package rh1;

import com.etao.feimagesearch.result.n;
import java.util.concurrent.Executor;
import sh1.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements com.google.android.datatransport.runtime.dagger.internal.b<b> {
    public final ev1.a<Executor> a;
    public final ev1.a<oh1.d> b;
    public final n c;
    public final ev1.a<th1.d> d;
    public final ev1.a<uh1.a> e;

    public c(ev1.a aVar, ev1.a aVar2, n nVar, ev1.a aVar3, ev1.a aVar4) {
        this.a = aVar;
        this.b = aVar2;
        this.c = nVar;
        this.d = aVar3;
        this.e = aVar4;
    }

    public final Object get() {
        return new b((Executor) this.a.get(), (oh1.d) this.b.get(), (k) this.c.get(), (th1.d) this.d.get(), (uh1.a) this.e.get());
    }
}
