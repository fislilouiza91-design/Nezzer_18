package lg0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f60732b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f60731a = new LinkedHashMap();

    @NotNull
    public final Map<String, Object> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-259964357") ? (Map) iSurgeon.surgeon$dispatch("-259964357", new Object[]{this}) : f60731a;
    }

    public final void b(@NotNull String str, @NotNull String value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "869882882")) {
            iSurgeon.surgeon$dispatch("869882882", new Object[]{this, str, value});
            return;
        }
        i.f(value, "value");
        try {
            f60731a.put(str, value);
        } catch (Throwable unused) {
        }
    }
}
