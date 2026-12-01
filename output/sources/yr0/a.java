package yr0;

import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f74868a = -1;

    public static int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "161066474")) {
            return ((Integer) iSurgeon.surgeon$dispatch("161066474", new Object[0])).intValue();
        }
        if (f74868a == -1) {
            synchronized (a.class) {
                try {
                    if (f74868a == -1) {
                        f74868a = Runtime.getRuntime().availableProcessors();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f74868a;
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "334801907")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("334801907", new Object[0])).booleanValue();
        }
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            String str = strArr[0];
            if ("x86".equalsIgnoreCase(str) || "x86_64".equalsIgnoreCase(str) || "mips".equalsIgnoreCase(str) || "mips64".equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
