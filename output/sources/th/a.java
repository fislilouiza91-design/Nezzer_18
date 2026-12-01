package th;

import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f69247a;

    public a(b bVar) {
        this.f69247a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            File file = new File(this.f69247a.f69256f);
            if (file.exists()) {
                return;
            }
            file.createNewFile();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }
}
