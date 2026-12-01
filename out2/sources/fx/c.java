package fx;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface c {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final /* synthetic */ a a = new a();

        @NotNull
        public static final b b = new b();

        public static void a(List list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1732698420")) {
                iSurgeon.surgeon$dispatch("1732698420", new Object[]{list});
            } else {
                i.f(list, "it");
            }
        }

        @NotNull
        public final c b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1601440079") ? (c) iSurgeon.surgeon$dispatch("1601440079", new Object[]{this}) : b;
        }
    }

    void a(@NotNull List<fx.a.C0118a> list);
}
