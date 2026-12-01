package kg;

import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1936974516")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1936974516", new Object[0])).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "270004268")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("270004268", new Object[]{26})).booleanValue();
        }
        return Build.VERSION.SDK_INT >= 26;
    }
}
