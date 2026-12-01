package mtopsdk.network.impl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i implements Runnable {
    public final /* synthetic */ byte[] a;
    public final /* synthetic */ g b;

    public i(g gVar, byte[] bArr) {
        this.b = gVar;
        this.a = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g.b(this.b, this.a);
    }
}
