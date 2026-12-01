package ds;

import as.f;
import as.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface e {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(@NotNull e eVar, @NotNull g view, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "592963973")) {
                iSurgeon.surgeon$dispatch("592963973", new Object[]{eVar, view, str});
            } else {
                i.f(view, "view");
            }
        }
    }

    void a(@NotNull g gVar, @NotNull String str);

    @Nullable
    f b(@NotNull g gVar, @NotNull String str, @NotNull as.e eVar);
}
