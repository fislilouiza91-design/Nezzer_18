package ka;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f57624a = {"myae_new", "12392834", "0"};

    public static boolean a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1727268746")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1727268746", new Object[]{str})).booleanValue();
        }
        String[] strArr = f57624a;
        for (int i12 = 0; i12 < 3; i12++) {
            if (strArr[i12].equals(str)) {
                return true;
            }
        }
        return false;
    }
}
