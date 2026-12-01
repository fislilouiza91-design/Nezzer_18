package aa0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.app.AEApp;
import com.taobao.accs.utl.ALog;
import org.android.agoo.gcm.AgooFirebaseInstanceIDService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AEApp a;

    public a(AEApp aEApp) {
        this.a = aEApp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1303117522")) {
            iSurgeon.surgeon$dispatch("1303117522", new Object[]{this});
            return;
        }
        try {
            if (b.a) {
                ALog.w("AEGcmPush", "registered already", new Object[0]);
                return;
            }
            b.a = true;
            l71.a.c().e(this.a);
            String strD = l71.a.c().d();
            ALog.i("AEGcmPush", "register", new Object[]{INoCaptchaComponent.token, strD});
            AgooFirebaseInstanceIDService.reportGcmToken(this.a, strD);
        } catch (Throwable th) {
            ALog.e("AEGcmPush", "register", th, new Object[0]);
        }
    }
}
