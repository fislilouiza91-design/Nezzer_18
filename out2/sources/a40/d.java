package a40;

import android.net.Uri;
import com.aliexpress.adc.adapter.prerender.s;
import java.io.Serializable;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d(int i, Serializable serializable, Object obj) {
        this.a = i;
        this.c = obj;
        this.b = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                g.c((g) this.c, (String) this.b);
                break;
            case 1:
                s.b((Uri) this.c, (String) this.b);
                break;
            default:
                g0.k((m61.f) this.c, (Exception) this.b);
                break;
        }
    }

    public /* synthetic */ d(Uri uri, String str) {
        this.a = 1;
        this.b = str;
        this.c = uri;
    }
}
