package pl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s0 implements Runnable {
    public final /* synthetic */ a0 a;
    public final /* synthetic */ c0 b;

    public s0(a0 a0Var, c0 c0Var) {
        this.a = a0Var;
        this.b = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0 a0Var = this.a;
        try {
            a0Var.b(this.b.call());
        } catch (Exception e) {
            a0Var.a(e);
        }
    }
}
