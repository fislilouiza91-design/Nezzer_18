package ys0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f74872a = new b();

    static {
        zg0.a.c("myae_config", new com.alibaba.sky.auth.user.pojo.a());
    }

    public static void a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1218488311")) {
            iSurgeon.surgeon$dispatch("1218488311", new Object[]{str, map});
            return;
        }
        if (map != null) {
            String str2 = (String) map.get("myaeOptimize");
            if (str2 != null && str2.length() > 0) {
                c cVar = c.f74873d;
                String str3 = (String) map.get("myaeOptimize");
                cVar.j("myaeOptimize", str3 != null ? Boolean.parseBoolean(str3) : true);
            }
            try {
                String str4 = (String) map.get("enableKrIdentityVerification");
                if (str4 != null && str4.length() > 0) {
                    c cVar2 = c.f74873d;
                    String str5 = (String) map.get("enableKrIdentityVerification");
                    cVar2.j("enableKrIdentityVerification", str5 != null ? Boolean.parseBoolean(str5) : true);
                }
                Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(g.a(th2));
            }
        }
    }

    public final boolean b(@NotNull String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "400147716") ? ((Boolean) iSurgeon.surgeon$dispatch("400147716", new Object[]{this, str, Boolean.valueOf(z12)})).booleanValue() : c.f74873d.a(str, z12);
    }
}
