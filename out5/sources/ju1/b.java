package ju1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements Runnable {
    public final hu1.b a;
    public final hu1.g b;
    public final Object c;
    public final int d;

    public b(int i, hu1.g gVar, hu1.b bVar, Object obj) {
        this.d = i;
        this.b = gVar;
        this.a = bVar;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.d;
        Object obj = this.c;
        hu1.g gVar = this.b;
        hu1.b bVar = this.a;
        switch (i) {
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
