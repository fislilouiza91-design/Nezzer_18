package ur;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface d {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(@NotNull d dVar, int i12, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1576931740")) {
                iSurgeon.surgeon$dispatch("-1576931740", new Object[]{dVar, Integer.valueOf(i12), str});
            }
        }
    }

    void a(int i12, @NotNull String str);

    boolean b(int i12, @Nullable byte[] bArr);

    void c(@NotNull com.aliexpress.adc.ssr.chunk.e eVar, @NotNull f fVar);

    void onError(int i12, @NotNull String str);

    void onResponse(int i12, @Nullable Map<String, ? extends List<String>> map);
}
