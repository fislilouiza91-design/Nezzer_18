package z51;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f75183a = 4;

    public static int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1528502498") ? ((Integer) iSurgeon.surgeon$dispatch("-1528502498", new Object[0])).intValue() : f75183a;
    }

    public static void b(int i12) {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "781126316")) {
            iSurgeon.surgeon$dispatch("781126316", new Object[]{Integer.valueOf(i12)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1327354697")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1327354697", new Object[]{Integer.valueOf(i12)})).booleanValue();
        } else if (i12 == 1 || i12 == 2 || i12 == 4) {
            zBooleanValue = true;
        }
        if (zBooleanValue) {
            f75183a = i12;
        }
    }
}
