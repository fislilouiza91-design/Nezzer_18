package ck0;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static int a(Context context, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1660319488") ? ((Integer) iSurgeon.surgeon$dispatch("1660319488", new Object[]{context, Float.valueOf(f12)})).intValue() : (int) ((f12 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
