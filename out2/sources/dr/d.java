package dr;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface d extends er.c {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(@NotNull b bVar, @NotNull String str, @NotNull String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1183100915")) {
                iSurgeon.surgeon$dispatch("-1183100915", new Object[]{bVar, str, str2});
            } else {
                i.f(str2, "msg");
                er.c.a.a(bVar, str, str2);
            }
        }

        public static void b(@NotNull b bVar, @NotNull String str, @NotNull String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "769317636")) {
                iSurgeon.surgeon$dispatch("769317636", new Object[]{bVar, str, str2});
            } else {
                i.f(str2, "msg");
                er.c.a.c(bVar, str, str2);
            }
        }
    }

    @NotNull
    String getRenderType();
}
