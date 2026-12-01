package ms;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {

    @NotNull
    public static final C0165a a = new C0165a();

    /* JADX INFO: renamed from: ms.a$a, reason: collision with other inner class name */
    public static final class C0165a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final double a(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-645231168") ? ((Double) iSurgeon.surgeon$dispatch("-645231168", new Object[]{this, Long.valueOf(j)})).doubleValue() : (j / 1024.0d) / 1024.0d;
        }

        public final long b(double d) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-213274105")) {
                return ((Long) iSurgeon.surgeon$dispatch("-213274105", new Object[]{this, Double.valueOf(d)})).longValue();
            }
            double d2 = 1024;
            return (long) (d * d2 * d2);
        }
    }
}
