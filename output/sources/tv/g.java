package tv;

import android.content.res.Resources;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f69822a = (int) (Resources.getSystem().getDisplayMetrics().density * 40.0f);

    static {
        float f12 = Resources.getSystem().getDisplayMetrics().density;
    }

    public static final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1083510768") ? ((Integer) iSurgeon.surgeon$dispatch("-1083510768", new Object[0])).intValue() : f69822a;
    }
}
