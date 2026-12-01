package ha0;

import android.net.Uri;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.nav.UgcAabNavProcessor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Comparable d;

    public /* synthetic */ i(Object obj, Object obj2, Comparable comparable, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = comparable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                b bVar = (b) this.b;
                bVar.a().a((String) this.c, (String) this.d, Integer.valueOf(bVar.e().a.get()), bVar.c());
                break;
            default:
                r90.a.a((UgcAabNavProcessor) this.b, (AEApp) this.c, (Uri) this.d);
                break;
        }
    }
}
