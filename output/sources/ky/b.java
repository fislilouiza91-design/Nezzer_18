package ky;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f60379a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f60380b;

    static {
        boolean zIsLoggable;
        try {
            zIsLoggable = Log.isLoggable("SearchFlowLog", 2);
        } catch (Throwable unused) {
            zIsLoggable = false;
        }
        f60380b = zIsLoggable;
    }

    @JvmStatic
    @NotNull
    public static final String a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1623871983")) {
            return (String) iSurgeon.surgeon$dispatch("1623871983", new Object[]{str});
        }
        return (str == null || str.length() == 0) ? "SearchFlowLog" : android.taobao.windvane.embed.a.c("SearchFlowLog-", str);
    }

    @JvmStatic
    public static final void c(@NotNull kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1045447580")) {
            iSurgeon.surgeon$dispatch("-1045447580", new Object[]{"AEPlayer", aVar});
            return;
        }
        if (f60379a.b()) {
            System.out.println((Object) (a("AEPlayer") + ": " + ((String) aVar.invoke())));
        }
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-751414328") ? ((Boolean) iSurgeon.surgeon$dispatch("-751414328", new Object[]{this})).booleanValue() : f60380b;
    }
}
