package u9;

import com.alibaba.aliexpress.android.search.recommend.RcmdController;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface c<T extends w9.b> extends b<T> {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static <T extends w9.b> void a(@NotNull c<T> cVar, @Nullable JSONObject jSONObject, boolean z10, @Nullable String str, boolean z11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1004576883")) {
                iSurgeon.surgeon$dispatch("-1004576883", new Object[]{cVar, jSONObject, Boolean.valueOf(z10), str, Boolean.valueOf(z11)});
            } else {
                b.a.a(cVar, jSONObject, z10, str, z11);
            }
        }

        public static <T extends w9.b> void b(@NotNull c<T> cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-274011892")) {
                iSurgeon.surgeon$dispatch("-274011892", new Object[]{cVar});
            } else {
                b.a.b(cVar);
            }
        }

        public static void c(@NotNull RcmdController.d dVar, boolean z10, @Nullable List list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "171913283")) {
                iSurgeon.surgeon$dispatch("171913283", new Object[]{dVar, Boolean.valueOf(z10), list});
            }
        }

        public static <T extends w9.b> void d(@NotNull c<T> cVar, @Nullable T t7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1763335022")) {
                iSurgeon.surgeon$dispatch("1763335022", new Object[]{cVar, t7});
            } else {
                b.a.c(cVar, t7);
            }
        }
    }

    void a(@Nullable List list, boolean z10);
}
