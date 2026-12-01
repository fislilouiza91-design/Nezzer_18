package ou1;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a implements nu1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final nu1.a f65120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile WeakReference<nu1.b> f65121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65122c = hashCode();

    public a(nu1.a aVar) {
        this.f65120a = aVar;
    }

    @Override // nu1.d
    public final nu1.a a() {
        return this.f65120a;
    }

    public final nu1.b e() {
        WeakReference<nu1.b> weakReference = this.f65121b;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // nu1.d
    public final void a(nu1.b bVar) {
        this.f65121b = new WeakReference<>(bVar);
    }
}
