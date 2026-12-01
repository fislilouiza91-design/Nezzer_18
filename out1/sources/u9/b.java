package u9;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface b<T extends w9.b> {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static <T extends w9.b> void a(@NotNull b<T> bVar, @Nullable JSONObject jSONObject, boolean z10, @Nullable String str, boolean z11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-618432435")) {
                iSurgeon.surgeon$dispatch("-618432435", new Object[]{bVar, jSONObject, Boolean.valueOf(z10), str, Boolean.valueOf(z11)});
            }
        }

        public static <T extends w9.b> void b(@NotNull b<T> bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-546176756")) {
                iSurgeon.surgeon$dispatch("-546176756", new Object[]{bVar});
            }
        }

        public static <T extends w9.b> void c(@NotNull b<T> bVar, @Nullable T t7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1417584942")) {
                iSurgeon.surgeon$dispatch("1417584942", new Object[]{bVar, t7});
            }
        }
    }

    void b(@Nullable JSONObject jSONObject, boolean z10, @Nullable String str, boolean z11);

    void c(@Nullable T t7);

    void onFinish();
}
