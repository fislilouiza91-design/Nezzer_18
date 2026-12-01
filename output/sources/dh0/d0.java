package dh0;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-760389137")) {
            iSurgeon.surgeon$dispatch("-760389137", new Object[]{Boolean.valueOf(z12)});
        } else if (!z12) {
            throw new IllegalStateException();
        }
    }

    public static void b(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2053993525")) {
            iSurgeon.surgeon$dispatch("-2053993525", new Object[]{activity});
        } else {
            activity.getClass();
        }
    }
}
