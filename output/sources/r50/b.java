package r50;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final String[] f67066a = {"product_autoGetCoupon", "mtop.aliexpress.ump.coupon.common.assignNew", "1.0", "POST"};

    @NotNull
    public static final String[] a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "851521224") ? (String[]) iSurgeon.surgeon$dispatch("851521224", new Object[0]) : f67066a;
    }
}
