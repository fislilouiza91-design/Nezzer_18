package aa0;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.webview.service.IWebviewService;
import com.aliexpress.service.app.BaseApplication;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k implements BaseApplication.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ BaseApplication a;

    public k(BaseApplication baseApplication) {
        this.a = baseApplication;
    }

    public final void onApplicationEnterBackground(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "176549575")) {
            iSurgeon.surgeon$dispatch("176549575", new Object[]{this, application});
        }
    }

    public final void onApplicationEnterForeground(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "161333596")) {
            iSurgeon.surgeon$dispatch("161333596", new Object[]{this, application});
            return;
        }
        this.a.unregisterApplicationCallbacks(this);
        m.d("tryDownloadUcSoWhenEnterForeground");
        IWebviewService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IWebviewService.class);
        if (serviceInstance != null) {
            try {
                serviceInstance.initUCLib();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
