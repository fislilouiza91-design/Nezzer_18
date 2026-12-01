package iv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.error.ErrorLevel;
import com.aliexpress.android.aeflash.safemode.exception.FrequentlyCrashException;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements jv.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: iv.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0145a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ErrorLevel.values().length];
            iArr[ErrorLevel.P2.ordinal()] = 1;
            iArr[ErrorLevel.P1.ordinal()] = 2;
            a = iArr;
        }
    }

    @Override // jv.a
    public final void a(@NotNull cv.b bVar, @NotNull ErrorLevel errorLevel) throws FrequentlyCrashException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709159784")) {
            iSurgeon.surgeon$dispatch("1709159784", new Object[]{this, bVar, errorLevel});
            return;
        }
        i.f(errorLevel, "errorLevel");
        int i = C0145a.a[errorLevel.ordinal()];
        if (i == 1) {
            b();
        } else if (i == 2) {
            throw new FrequentlyCrashException("P1 Error");
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1951387015")) {
            iSurgeon.surgeon$dispatch("1951387015", new Object[]{this});
        }
    }

    public final void c(@Nullable com.aliexpress.android.aeflash.monitor.c cVar) throws FrequentlyCrashException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "1689892875")) {
            throw new FrequentlyCrashException("StartupCrash > Threshold");
        }
        iSurgeon.surgeon$dispatch("1689892875", new Object[]{this, cVar});
    }
}
