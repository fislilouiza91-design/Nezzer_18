package gv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class y {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f54003a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f54004b = -1;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final long a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1012041464") ? ((Long) iSurgeon.surgeon$dispatch("1012041464", new Object[]{this})).longValue() : y.f54004b;
        }

        public final void b(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "697621684")) {
                iSurgeon.surgeon$dispatch("697621684", new Object[]{this, Long.valueOf(j12)});
            } else {
                y.f54004b = j12;
            }
        }
    }
}
