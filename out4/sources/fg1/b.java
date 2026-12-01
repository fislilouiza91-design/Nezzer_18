package fg1;

import android.app.Activity;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Runnable {
    public final /* synthetic */ c a;

    public b(c cVar) {
        this.a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.etao.feimagesearch.ui.b bVar;
        c cVar = this.a;
        try {
            Activity activity = cVar.a;
            if (activity == null || activity.isFinishing() || (bVar = cVar.g) == null) {
                return;
            }
            bVar.b.dismiss();
            Bitmap bitmap = bVar.d;
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            bVar.d.recycle();
            bVar.d = null;
        } catch (Exception unused) {
        }
    }
}
