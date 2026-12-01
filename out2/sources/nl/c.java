package nl;

import android.content.Context;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.ut.device.UTDevice;
import java.util.Random;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements Runnable {
    public final /* synthetic */ Context a;

    public c(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            String str = (String) UTDevice.class.getMethod("getUtdid", Context.class).invoke(null, this.a);
            d.a = str;
            if (iu1.b.d(str)) {
                d.a = UUID.randomUUID().toString().replaceAll("-", InitSecurityBridge.BLANK_STRING);
            }
            d.b = new Random();
            d.c = System.currentTimeMillis();
        } catch (Throwable unused) {
        }
    }
}
