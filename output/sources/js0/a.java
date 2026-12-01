package js0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static float a(Float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "551501566")) {
            return ((Float) iSurgeon.surgeon$dispatch("551501566", new Object[]{f12})).floatValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-83293598")) {
            return ((Float) iSurgeon2.surgeon$dispatch("-83293598", new Object[]{f12, Float.valueOf(0.0f)})).floatValue();
        }
        if (f12 == null) {
            return 0.0f;
        }
        return f12.floatValue();
    }
}
