package w90;

import android.view.ViewConfiguration;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f71948a = false;

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "28081033")) {
            iSurgeon.surgeon$dispatch("28081033", new Object[0]);
            return;
        }
        if (f71948a) {
            try {
                Field declaredField = ViewConfiguration.class.getDeclaredField("sConfigurations");
                declaredField.setAccessible(true);
                declaredField.set(null, new b());
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }
}
