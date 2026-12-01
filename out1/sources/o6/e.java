package o6;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static int a(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "783554600")) {
            return ((Integer) iSurgeon.surgeon$dispatch("783554600", new Object[]{Integer.valueOf(i10)})).intValue();
        }
        if (i10 == 0) {
            return 51;
        }
        if (i10 == 1) {
            return 19;
        }
        if (i10 == 2) {
            return 83;
        }
        if (i10 == 3) {
            return 49;
        }
        if (i10 == 4) {
            return 17;
        }
        if (i10 == 5) {
            return 81;
        }
        if (i10 == 6) {
            return 53;
        }
        if (i10 == 7) {
            return 21;
        }
        return i10 == 8 ? 85 : 51;
    }
}
