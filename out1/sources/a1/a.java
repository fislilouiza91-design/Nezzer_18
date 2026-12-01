package a1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8a = true;

    public final synchronized void a() {
        if (this.f8a) {
            this.f8a = false;
            notify();
        }
    }

    public final synchronized void b() {
        while (this.f8a) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }
}
