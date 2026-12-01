package uf1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements g<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f70608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f70609b;

    public f(g gVar) {
        this.f70609b = gVar;
    }

    @Override // uf1.g
    public final Object get() {
        if (this.f70608a == null) {
            synchronized (this) {
                try {
                    if (this.f70608a == null) {
                        Object obj = this.f70609b.get();
                        l.c(obj, "Argument must not be null");
                        this.f70608a = obj;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f70608a;
    }
}
