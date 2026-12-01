package om;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static Context a;

    public static Context a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1093934853") ? (Context) iSurgeon.surgeon$dispatch("-1093934853", new Object[0]) : a;
    }

    public static void b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1985118769")) {
            iSurgeon.surgeon$dispatch("1985118769", new Object[]{context});
        } else if (a == null) {
            a = context;
        }
    }
}
