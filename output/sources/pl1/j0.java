package pl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f65820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f65821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f65822c;

    public j0(a aVar, int i12, String str) {
        this.f65820a = aVar;
        this.f65821b = i12;
        this.f65822c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f65820a;
        if (aVar != null) {
            aVar.onFailure(this.f65821b, this.f65822c);
        }
    }
}
