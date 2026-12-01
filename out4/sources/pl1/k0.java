package pl1;

import com.google.android.gms.measurement.internal.e4;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k0<TResult> implements w<TResult> {
    public final Executor a;
    public final p0 b;
    public final Object c = new Object();

    public k0(Executor executor, p0 p0Var) {
        this.b = p0Var;
        this.a = executor;
    }

    @Override // pl1.w
    public final void a(d dVar) {
        if (dVar.f()) {
            return;
        }
        dVar.e();
        this.a.execute(new e4(this, dVar));
    }
}
