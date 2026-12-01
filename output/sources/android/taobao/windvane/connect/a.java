package android.taobao.windvane.connect;

import c1.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f768b;

    public a(String str, c cVar) {
        this.f767a = str;
        this.f768b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n.a();
        try {
            new HttpConnector().c(new d(this.f767a), this.f768b);
        } catch (Exception e12) {
            e12.getMessage();
            n.a();
        }
    }
}
