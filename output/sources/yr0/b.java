package yr0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f74869a = new b();

    public final void a(@NotNull String str, @NotNull String message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "50242519")) {
            iSurgeon.surgeon$dispatch("50242519", new Object[]{this, str, message});
        } else {
            i.f(message, "message");
            l.a(i.l(str, "Launcher:"), message, new Object[0]);
        }
    }

    public final void b(@NotNull String str, @NotNull String message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1511822518")) {
            iSurgeon.surgeon$dispatch("1511822518", new Object[]{this, str, message});
        } else {
            i.f(message, "message");
            l.c(i.l(str, "Launcher:"), message, new Object[0]);
        }
    }

    public final void c(@NotNull String message, @NotNull Throwable th2, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "172787666")) {
            iSurgeon.surgeon$dispatch("172787666", new Object[]{this, "AELauncherTask", message, th2, objArr});
        } else {
            i.f(message, "message");
            l.b(i.l("AELauncherTask", "Launcher:"), message, th2, objArr);
        }
    }

    public final void d(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1231792078")) {
            iSurgeon.surgeon$dispatch("-1231792078", new Object[]{this, str, str2});
        } else {
            l.e(i.l(str, "Launcher:"), str2, new Object[0]);
        }
    }
}
