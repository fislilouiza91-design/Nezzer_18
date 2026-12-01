package sc;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import dc.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static m f15795a;

    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721704678")) {
            return (String) iSurgeon.surgeon$dispatch("-1721704678", new Object[0]);
        }
        m mVar = f15795a;
        if (mVar != null) {
            return mVar.a();
        }
        String appCurrencyCode = bb0.b.j().getAppCurrencyCode();
        return !x.e(appCurrencyCode) ? appCurrencyCode : "USD";
    }

    public static void b(m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1960537426")) {
            iSurgeon.surgeon$dispatch("-1960537426", new Object[]{mVar});
        } else {
            f15795a = mVar;
        }
    }
}
