package zj;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.global.payment.front.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface b {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(@NotNull f fVar, @Nullable String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1180162708")) {
                iSurgeon.surgeon$dispatch("-1180162708", new Object[]{fVar, str, str2});
            } else {
                fVar.a(str);
            }
        }
    }

    void a(@Nullable String str);

    void b(@NotNull String str);

    void c(@Nullable String str, @Nullable String str2);
}
