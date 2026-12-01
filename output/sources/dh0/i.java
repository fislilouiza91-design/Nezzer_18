package dh0;

import android.content.ContextWrapper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(ContextWrapper contextWrapper) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1404724240")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1404724240", new Object[]{contextWrapper})).booleanValue();
        }
        return (contextWrapper == null || (contextWrapper.getApplicationInfo().flags & 2) == 0) ? false : true;
    }
}
