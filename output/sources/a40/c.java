package a40;

import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f68b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f69c;

    public /* synthetic */ c(Object obj, Object obj2, int i12) {
        this.f67a = i12;
        this.f68b = obj;
        this.f69c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f67a) {
            case 0:
                g.d((g) this.f68b, (String) this.f69c);
                break;
            default:
                h.a((com.aliexpress.android.aesearch.srp.module.appbar.smartnav.c) this.f68b, (h) this.f69c);
                break;
        }
    }
}
