package dh;

import android.content.IntentFilter;
import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(AEApp aEApp, InitSecurityBridge.subscribeUMIDUpdateEvent.receiver.1 r6, IntentFilter intentFilter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2124312286")) {
            iSurgeon.surgeon$dispatch("2124312286", new Object[]{aEApp, r6, intentFilter, 4});
            return;
        }
        if (aEApp == null) {
            aEApp = com.aidc.immortal.a.f6247a;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            am1.b.c(aEApp, r6, intentFilter);
        } else {
            aEApp.registerReceiver(r6, intentFilter);
        }
    }
}
