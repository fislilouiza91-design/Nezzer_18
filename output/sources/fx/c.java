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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f53139a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final b f53140b = new b();

        public static void a(List it) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1732698420")) {
                iSurgeon.surgeon$dispatch("1732698420", new Object[]{it});
            } else {
                i.f(it, "it");
            }
        }

        @NotNull
        public final c b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1601440079") ? (c) iSurgeon.surgeon$dispatch("1601440079", new Object[]{this}) : f53140b;
        }
    }

    void a(@NotNull List<fx.a.C0547a> list);
}
