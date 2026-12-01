package s60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f67961a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final HashMap<String, String> f67962b = new HashMap<>();

    @NotNull
    public final String a(@NotNull String key) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2006001855")) {
            return (String) iSurgeon.surgeon$dispatch("-2006001855", new Object[]{this, key});
        }
        i.f(key, "key");
        String str = f67962b.get(key);
        return str == null ? "" : str;
    }

    public final void b(@NotNull String key, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1500298736")) {
            iSurgeon.surgeon$dispatch("1500298736", new Object[]{this, key, str});
            return;
        }
        i.f(key, "key");
        HashMap<String, String> map = f67962b;
        if (str == null) {
            str = "";
        }
        map.put(key, str);
    }
}
