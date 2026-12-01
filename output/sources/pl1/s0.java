package pl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f65863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f65864b;

    public s0(a0 a0Var, c0 c0Var) {
        this.f65863a = a0Var;
        this.f65864b = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0 a0Var = this.f65863a;
        try {
            a0Var.b(this.f65864b.call());
        } catch (Exception e12) {
            a0Var.a(e12);
        }
    }
}
