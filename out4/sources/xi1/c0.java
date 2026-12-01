package xi1;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c0 implements Runnable {
    public final /* synthetic */ b0 a;
    public final /* synthetic */ Callable b;

    public c0(b0 b0Var, Callable callable) {
        this.a = b0Var;
        this.b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0 b0Var = this.a;
        try {
            b0Var.s(this.b.call());
        } catch (Exception e) {
            b0Var.r(e);
        } catch (Throwable th) {
            b0Var.r(new RuntimeException(th));
        }
    }
}
