package b.a.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f4454a;

    public b(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f4454a;
    }

    public b(Throwable th2) {
        super(th2.getMessage());
        this.f4454a = th2;
    }
}
