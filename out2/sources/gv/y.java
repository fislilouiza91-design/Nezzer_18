package gv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class y {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final a a = new a();
    public static long b = -1;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final long a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1012041464") ? ((Long) iSurgeon.surgeon$dispatch("1012041464", new Object[]{this})).longValue() : y.b;
        }

        public final void b(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "697621684")) {
                iSurgeon.surgeon$dispatch("697621684", new Object[]{this, Long.valueOf(j)});
            } else {
                y.b = j;
            }
        }
    }
}
