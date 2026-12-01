package ms;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0775a f62146a = new C0775a();

    /* JADX INFO: renamed from: ms.a$a, reason: collision with other inner class name */
    public static final class C0775a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final double a(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-645231168") ? ((Double) iSurgeon.surgeon$dispatch("-645231168", new Object[]{this, Long.valueOf(j12)})).doubleValue() : (j12 / 1024.0d) / 1024.0d;
        }

        public final long b(double d12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-213274105")) {
                return ((Long) iSurgeon.surgeon$dispatch("-213274105", new Object[]{this, Double.valueOf(d12)})).longValue();
            }
            double d13 = 1024;
            return (long) (d12 * d13 * d13);
        }
    }
}
