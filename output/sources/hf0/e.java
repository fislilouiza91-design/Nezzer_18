package hf0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final String[] f54952a = {"product_autoGetCoupon", "mtop.aliexpress.ump.coupon.common.assignNew", "1.0", "POST"};

    @NotNull
    public static final String[] a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-427643401") ? (String[]) iSurgeon.surgeon$dispatch("-427643401", new Object[0]) : f54952a;
    }
}
