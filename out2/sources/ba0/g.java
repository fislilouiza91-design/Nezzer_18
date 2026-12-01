package ba0;

import com.aliexpress.android.aehome.page.preload.HomeFirstScreenRequester;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ int a;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                k.g();
                break;
            default:
                HomeFirstScreenRequester.a();
                break;
        }
    }
}
