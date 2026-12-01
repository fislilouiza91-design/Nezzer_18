package a40;

import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                g.d((g) this.b, (String) this.c);
                break;
            default:
                h.a((com.aliexpress.android.aesearch.srp.module.appbar.smartnav.c) this.b, (h) this.c);
                break;
        }
    }
}
