package o6;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static int a(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "783554600")) {
            return ((Integer) iSurgeon.surgeon$dispatch("783554600", new Object[]{Integer.valueOf(i12)})).intValue();
        }
        if (i12 == 0) {
            return 51;
        }
        if (i12 == 1) {
            return 19;
        }
        if (i12 == 2) {
            return 83;
        }
        if (i12 == 3) {
            return 49;
        }
        if (i12 == 4) {
            return 17;
        }
        if (i12 == 5) {
            return 81;
        }
        if (i12 == 6) {
            return 53;
        }
        if (i12 == 7) {
            return 21;
        }
        return i12 == 8 ? 85 : 51;
    }
}
