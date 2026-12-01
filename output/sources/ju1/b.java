package ju1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hu1.b f57224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hu1.g f57225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f57226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f57227d;

    public b(int i12, hu1.g gVar, hu1.b bVar, Object obj) {
        this.f57227d = i12;
        this.f57225b = gVar;
        this.f57224a = bVar;
        this.f57226c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i12 = this.f57227d;
        Object obj = this.f57226c;
        hu1.g gVar = this.f57225b;
        hu1.b bVar = this.f57224a;
        switch (i12) {
            case 0:
                bVar.onSuccess(gVar, (hu1.c) obj);
                break;
            case 1:
                bVar.onCancel(gVar);
                break;
            case 2:
                bVar.onFailure(gVar, (hu1.h) obj);
                break;
            case 3:
                bVar.onProgress(gVar, ((Integer) obj).intValue());
                break;
            case 4:
                bVar.onPause(gVar);
                break;
            case 5:
                bVar.onStart(gVar);
                break;
            case 6:
                bVar.onResume(gVar);
                break;
            case 7:
                bVar.onWait(gVar);
                break;
        }
    }
}
