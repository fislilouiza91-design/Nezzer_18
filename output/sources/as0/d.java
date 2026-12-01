package as0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.mall.ahe.expression.AHEChoiceGetCouponEventHandler;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f5162a = new d();

    @JvmStatic
    public static final void b(@NotNull Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "504109502")) {
            iSurgeon.surgeon$dispatch("504109502", new Object[]{AHEChoiceGetCouponEventHandler.TAG, th2});
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1108035362")) {
            iSurgeon.surgeon$dispatch("-1108035362", new Object[]{this, null});
        }
    }
}
