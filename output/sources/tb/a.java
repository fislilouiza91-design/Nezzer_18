package tb;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f69085a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f69086b = Log.isLoggable("SearchFlowLog", 2);

    @JvmStatic
    public static final void b(@NotNull kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1786174285")) {
            iSurgeon.surgeon$dispatch("-1786174285", new Object[]{"SearchFlowLog", aVar});
        } else if (f69085a.a() || Log.isLoggable("SearchFlowLog", 2)) {
        }
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "60000985") ? ((Boolean) iSurgeon.surgeon$dispatch("60000985", new Object[]{this})).booleanValue() : f69086b;
    }
}
