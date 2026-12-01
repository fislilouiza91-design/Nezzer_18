package fg1;

import android.app.Activity;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f52792a;

    public b(c cVar) {
        this.f52792a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.etao.feimagesearch.ui.b bVar;
        c cVar = this.f52792a;
        try {
            Activity activity = cVar.f52793a;
            if (activity == null || activity.isFinishing() || (bVar = cVar.f52799g) == null) {
                return;
            }
            bVar.f42248b.dismiss();
            Bitmap bitmap = bVar.f42251d;
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            bVar.f42251d.recycle();
            bVar.f42251d = null;
        } catch (Exception unused) {
        }
    }
}
