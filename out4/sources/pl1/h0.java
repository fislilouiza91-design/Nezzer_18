package pl1;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h0<TResult> implements w<TResult> {
    public final Executor a;
    public final e b;
    public final Object c = new Object();

    public h0(Executor executor, e eVar) {
        this.b = eVar;
        this.a = executor;
    }

    @Override // pl1.w
    public final void a(d dVar) {
        this.a.execute(new f0(this, dVar));
    }
}
