package sh1;

import com.etao.feimagesearch.result.n;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements com.google.android.datatransport.runtime.dagger.internal.b<i> {
    public final ev1.a<Executor> a;
    public final ev1.a<th1.d> b;
    public final n c;
    public final ev1.a<uh1.a> d;

    public j(ev1.a aVar, ev1.a aVar2, n nVar, ev1.a aVar3) {
        this.a = aVar;
        this.b = aVar2;
        this.c = nVar;
        this.d = aVar3;
    }

    public final Object get() {
        return new i((Executor) this.a.get(), (th1.d) this.b.get(), (k) this.c.get(), (uh1.a) this.d.get());
    }
}
