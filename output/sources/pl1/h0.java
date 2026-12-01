package pl1;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h0<TResult> implements w<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f65811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f65812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f65813c = new Object();

    public h0(Executor executor, e eVar) {
        this.f65812b = eVar;
        this.f65811a = executor;
    }

    @Override // pl1.w
    public final void a(d dVar) {
        this.f65811a.execute(new f0(this, dVar));
    }
}
