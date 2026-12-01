package hs0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.memory.monitor.RuntimeMemLevel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f55274a;

        static {
            int[] iArr = new int[RuntimeMemLevel.values().length];
            iArr[RuntimeMemLevel.NORMAL.ordinal()] = 1;
            iArr[RuntimeMemLevel.MODERATE.ordinal()] = 2;
            iArr[RuntimeMemLevel.LOW.ordinal()] = 3;
            iArr[RuntimeMemLevel.CRITICAL.ordinal()] = 4;
            f55274a = iArr;
        }
    }

    @NotNull
    public static final String a(@NotNull RuntimeMemLevel runtimeMemLevel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1137750226")) {
            return (String) iSurgeon.surgeon$dispatch("-1137750226", new Object[]{runtimeMemLevel});
        }
        i.f(runtimeMemLevel, "<this>");
        int i12 = a.f55274a[runtimeMemLevel.ordinal()];
        if (i12 == 1) {
            return "normal";
        }
        if (i12 == 2) {
            return "moderate";
        }
        if (i12 == 3) {
            return "low";
        }
        if (i12 == 4) {
            return "critical";
        }
        throw new NoWhenBranchMatchedException();
    }
}
