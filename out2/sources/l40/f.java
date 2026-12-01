package l40;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements zg0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1617070254")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1617070254", new Object[]{this})).booleanValue();
        }
        boolean zA = ib0.a.c().a("first_launch_key", true);
        if (zA) {
            ib0.a.c().u("first_launch_key", false);
        }
        return zA;
    }

    public final boolean b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-721598188")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-721598188", new Object[]{this, str})).booleanValue();
        }
        Map mapC = zg0.a.c("lawful_config", this);
        return mapC != null ? x.a((CharSequence) mapC.get(str), "true") : ib0.a.c().a(i.l(str, "key_lawful_dialog"), false);
    }

    public final void onConfigUpdate(@Nullable String str, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1644218038")) {
            iSurgeon.surgeon$dispatch("-1644218038", new Object[]{this, str, map});
            return;
        }
        String strG = tg0.e.q().g();
        if (strG == null) {
            strG = "US";
        }
        if (map != null && map.containsKey(strG)) {
            ib0.a.c().u(i.l(strG, "key_lawful_dialog"), x.a(map.get(strG), "true"));
        }
        zg0.a.f().g(new String[]{"lawful_config"});
    }
}
