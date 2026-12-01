package tv;

import android.content.res.Resources;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final int a = (int) (Resources.getSystem().getDisplayMetrics().density * 40.0f);

    static {
        float f = Resources.getSystem().getDisplayMetrics().density;
    }

    public static final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1083510768") ? ((Integer) iSurgeon.surgeon$dispatch("-1083510768", new Object[0])).intValue() : a;
    }
}
