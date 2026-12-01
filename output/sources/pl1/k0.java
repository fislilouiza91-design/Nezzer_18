package pl1;

import com.google.android.gms.measurement.internal.e4;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k0<TResult> implements w<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f65824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p0 f65825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f65826c = new Object();

    public k0(Executor executor, p0 p0Var) {
        this.f65825b = p0Var;
        this.f65824a = executor;
    }

    @Override // pl1.w
    public final void a(d dVar) {
        if (dVar.f()) {
            return;
        }
        dVar.e();
        this.f65824a.execute(new e4(this, dVar));
    }
}
