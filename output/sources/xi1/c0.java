package xi1;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f73064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Callable f73065b;

    public c0(b0 b0Var, Callable callable) {
        this.f73064a = b0Var;
        this.f73065b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0 b0Var = this.f73064a;
        try {
            b0Var.s(this.f73065b.call());
        } catch (Exception e12) {
            b0Var.r(e12);
        } catch (Throwable th2) {
            b0Var.r(new RuntimeException(th2));
        }
    }
}
