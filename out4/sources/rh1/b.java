package rh1;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import javax.inject.Inject;
import nh1.h;
import nh1.j;
import nh1.v;
import sh1.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements d {
    public static final Logger f = Logger.getLogger(v.class.getName());
    public final k a;
    public final Executor b;
    public final oh1.d c;
    public final th1.d d;
    public final uh1.a e;

    @Inject
    public b(Executor executor, oh1.d dVar, k kVar, th1.d dVar2, uh1.a aVar) {
        this.b = executor;
        this.c = dVar;
        this.a = kVar;
        this.d = dVar2;
        this.e = aVar;
    }

    @Override // rh1.d
    public final void a(j jVar, h hVar, jc.a aVar) {
        this.b.execute(new com.taobao.metrickit.a(this, jVar, aVar, hVar));
    }
}
