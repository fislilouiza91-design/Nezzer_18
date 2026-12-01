package t1;

import androidx.core.util.Consumer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements Consumer<k.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f68691a;

    public h(c cVar) {
        this.f68691a = cVar;
    }

    @Override // androidx.core.util.Consumer
    public final void accept(k.a aVar) {
        k.a aVar2 = aVar;
        if (aVar2 == null) {
            aVar2 = new k.a(-3);
        }
        this.f68691a.a(aVar2);
    }
}
