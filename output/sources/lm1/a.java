package lm1;

import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1875350982")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1875350982", new Object[0])).booleanValue();
        }
        return true;
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-898347044")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-898347044", new Object[0])).booleanValue();
        }
        return Build.VERSION.SDK_INT >= 24;
    }
}
