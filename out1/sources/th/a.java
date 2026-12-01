package th;

import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f16146a;

    public a(b bVar) {
        this.f16146a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            File file = new File(this.f16146a.f16155f);
            if (file.exists()) {
                return;
            }
            file.createNewFile();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
