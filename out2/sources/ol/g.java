package ol;

import android.util.Log;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.google.android.play.core.splitinstall.internal.d0;
import kotlin.jvm.internal.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    public static boolean a = false;

    public static void a(String str) {
        try {
            com.aliexpress.service.utils.l.a("CoinAccount", str, new Object[0]);
        } catch (Throwable unused) {
        }
    }

    public static void b(Throwable th) {
        if (a) {
            th.printStackTrace();
        }
    }

    public boolean c() {
        boolean zIsLoggable;
        String strA;
        boolean z = false;
        if (d0.e()) {
            try {
                zIsLoggable = Log.isLoggable("CoinAccountDebug", 3);
            } catch (Throwable unused) {
                zIsLoggable = false;
            }
            if (zIsLoggable) {
                z = true;
            }
        }
        if (z) {
            return true;
        }
        Boolean bool = o.a;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            strA = AEGlobalExperimentSDK.a.A("app_coins_update26");
        } catch (Throwable th) {
            a("experiment read failed: " + th);
            strA = null;
        }
        return "1".equals(strA);
    }
}
