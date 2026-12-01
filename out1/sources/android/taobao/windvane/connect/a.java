package android.taobao.windvane.connect;

import c1.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f248b;

    public a(String str, c cVar) {
        this.f247a = str;
        this.f248b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n.a();
        try {
            new HttpConnector().c(new d(this.f247a), this.f248b);
        } catch (Exception e10) {
            e10.getMessage();
            n.a();
        }
    }
}
