package ch0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972758517")) {
            return (String) iSurgeon.surgeon$dispatch("-1972758517", new Object[0]);
        }
        return k.d(za0.b.class) != null ? ((za0.b) k.d(za0.b.class)).o() : "";
    }
}
