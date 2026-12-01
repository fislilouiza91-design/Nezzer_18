package da0;

import com.aliexpress.adc.sdk.network.NetWorkStatus;
import com.aliexpress.app.AEApp;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AEApp b;

    public /* synthetic */ c(AEApp aEApp, int i) {
        this.a = i;
        this.b = aEApp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                d.a(this.b);
                break;
            default:
                NetWorkStatus.a(this.b);
                break;
        }
    }
}
