package pl1;

import com.braintreepayments.api.b1;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n0<TResult> implements w<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f65835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p0 f65836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f65837c = new Object();

    public n0(Executor executor, p0 p0Var) {
        this.f65836b = p0Var;
        this.f65835a = executor;
    }

    @Override // pl1.w
    public final void a(d dVar) {
        if (dVar.f()) {
            dVar.e();
            this.f65835a.execute(new b1(this, dVar));
        }
    }
}
