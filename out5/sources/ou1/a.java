package ou1;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a implements nu1.d {
    public final nu1.a a;
    public volatile WeakReference<nu1.b> b;
    public final int c = hashCode();

    public a(nu1.a aVar) {
        this.a = aVar;
    }

    @Override // nu1.d
    public final nu1.a a() {
        return this.a;
    }

    public final nu1.b e() {
        WeakReference<nu1.b> weakReference = this.b;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // nu1.d
    public final void a(nu1.b bVar) {
        this.b = new WeakReference<>(bVar);
    }
}
