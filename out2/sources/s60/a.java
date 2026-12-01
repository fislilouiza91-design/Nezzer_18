package s60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final HashMap<String, String> b = new HashMap<>();

    @NotNull
    public final String a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2006001855")) {
            return (String) iSurgeon.surgeon$dispatch("-2006001855", new Object[]{this, str});
        }
        i.f(str, "key");
        String str2 = b.get(str);
        return str2 == null ? InitSecurityBridge.BLANK_STRING : str2;
    }

    public final void b(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1500298736")) {
            iSurgeon.surgeon$dispatch("1500298736", new Object[]{this, str, str2});
            return;
        }
        i.f(str, "key");
        HashMap<String, String> map = b;
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        map.put(str, str2);
    }
}
