package mtopsdk.mtop.intf;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements Runnable {
    public final /* synthetic */ gx1.c a;

    public d(gx1.c cVar) {
        this.a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gx1.c cVar = this.a;
        Context context = e.a(null).e;
        if (context != null) {
            cVar.a(context);
        }
    }
}
