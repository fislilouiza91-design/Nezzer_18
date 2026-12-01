package hs0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.memory.monitor.DeviceRamLevel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: hs0.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0612a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f55243a;

        static {
            int[] iArr = new int[DeviceRamLevel.values().length];
            iArr[DeviceRamLevel.LOW.ordinal()] = 1;
            iArr[DeviceRamLevel.MEDIUM.ordinal()] = 2;
            iArr[DeviceRamLevel.HIGH.ordinal()] = 3;
            iArr[DeviceRamLevel.HIGH_HIGH.ordinal()] = 4;
            f55243a = iArr;
        }
    }

    @NotNull
    public static final String a(@NotNull DeviceRamLevel deviceRamLevel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1934734666")) {
            return (String) iSurgeon.surgeon$dispatch("-1934734666", new Object[]{deviceRamLevel});
        }
        i.f(deviceRamLevel, "<this>");
        int i12 = C0612a.f55243a[deviceRamLevel.ordinal()];
        if (i12 == 1) {
            return kg0.a.PARA_FROM_PACKAGEINFO_LENGTH;
        }
        if (i12 == 2) {
            return "m";
        }
        if (i12 == 3) {
            return "h";
        }
        if (i12 == 4) {
            return "higher";
        }
        throw new NoWhenBranchMatchedException();
    }
}
