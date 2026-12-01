package kg;

import android.text.TextUtils;
import android.view.WindowManager;
import androidx.core.app.z;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.utils.u;
import eu0.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1409635826")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1409635826", new Object[0])).booleanValue();
        }
        String strC = u.c(com.aidc.immortal.a.f6247a);
        return !TextUtils.isEmpty(strC) && strC.endsWith(":channel");
    }

    public static boolean b(AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "762751392")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("762751392", new Object[]{aEApp})).booleanValue();
        }
        try {
            int rotation = ((WindowManager) aEApp.getSystemService("window")).getDefaultDisplay().getRotation();
            return rotation == 1 || rotation == 3;
        } catch (Throwable th2) {
            i.b("MsgMiddlewareUtils_isDeviceInHorizontalScreenMode", th2);
            th2.printStackTrace();
            return false;
        }
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1738000848") ? ((Boolean) iSurgeon.surgeon$dispatch("1738000848", new Object[0])).booleanValue() : new z(com.aidc.immortal.a.f6247a).a();
    }
}
