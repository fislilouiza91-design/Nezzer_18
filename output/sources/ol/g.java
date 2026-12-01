package ol;

import android.util.Log;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.google.android.play.core.splitinstall.internal.d0;
import kotlin.jvm.internal.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f64872a = false;

    public static void a(String str) {
        try {
            com.aliexpress.service.utils.l.a("CoinAccount", str, new Object[0]);
        } catch (Throwable unused) {
        }
    }

    public static void b(Throwable th2) {
        if (f64872a) {
            th2.printStackTrace();
        }
    }

    public boolean c() {
        boolean zIsLoggable;
        String strA;
        boolean z12 = false;
        if (d0.e()) {
            try {
                zIsLoggable = Log.isLoggable("CoinAccountDebug", 3);
            } catch (Throwable unused) {
                zIsLoggable = false;
            }
            if (zIsLoggable) {
                z12 = true;
            }
        }
        if (z12) {
            return true;
        }
        Boolean bool = o.f58007a;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            strA = AEGlobalExperimentSDK.f20324a.A("app_coins_update26");
        } catch (Throwable th2) {
            a("experiment read failed: " + th2);
            strA = null;
        }
        return "1".equals(strA);
    }
}
