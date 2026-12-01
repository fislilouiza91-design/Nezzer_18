package sh1;

import android.content.Context;
import com.etao.feimagesearch.result.n;
import com.google.android.play.core.splitinstall.internal.v;
import com.google.android.play.core.splitinstall.internal.x;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements com.google.android.datatransport.runtime.dagger.internal.b<f> {
    public final com.google.android.datatransport.runtime.dagger.internal.c a;
    public final ev1.a<oh1.d> b;
    public final ev1.a<th1.d> c;
    public final n d;
    public final ev1.a<Executor> e;
    public final ev1.a<uh1.a> f;
    public final ev1.a<th1.c> g;

    public g(com.google.android.datatransport.runtime.dagger.internal.c cVar, ev1.a aVar, ev1.a aVar2, n nVar, ev1.a aVar3, ev1.a aVar4, ev1.a aVar5) {
        this.a = cVar;
        this.b = aVar;
        this.c = aVar2;
        this.d = nVar;
        this.e = aVar3;
        this.f = aVar4;
        this.g = aVar5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object get() {
        return new f((Context) this.a.a, (oh1.d) this.b.get(), (th1.d) this.c.get(), (k) this.d.get(), (Executor) this.e.get(), (uh1.a) this.f.get(), new x(), new v(), (th1.c) this.g.get());
    }
}
