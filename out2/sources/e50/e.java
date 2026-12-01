package e50;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();

    public final boolean a(@Nullable String str, @Nullable String str2, boolean z) {
        Object obj;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1266410830")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1266410830", new Object[]{this, Boolean.valueOf(z), str, str2})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1775467")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1775467", new Object[]{this})).booleanValue();
        } else {
            try {
                obj = Result.constructor-impl(Boolean.valueOf(!"false".equalsIgnoreCase(OrangeConfig.getInstance().getConfig("ae_detail_switches", "priceFieldsSnapshotSkipEnable", "true"))));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Boolean bool = Boolean.TRUE;
            if (Result.isFailure-impl(obj)) {
                obj = bool;
            }
            zBooleanValue = ((Boolean) obj).booleanValue();
        }
        if (zBooleanValue) {
            return z && str != null && str.equals(str2);
        }
        return z;
    }
}
