package u5;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f70365a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f70366b = Log.isLoggable("AHELocalLog", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f70367c = Log.isLoggable("AHEOptimize", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f70368d = Log.isLoggable("AHEBindingXLog", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f70369e = Log.isLoggable("AHEBatchHotLoad", 2);

    public final void a(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1844795660")) {
            iSurgeon.surgeon$dispatch("1844795660", new Object[]{this, "AHEBatchHotLoad", msg});
        } else {
            kotlin.jvm.internal.i.f(msg, "msg");
        }
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1134946627") ? ((Boolean) iSurgeon.surgeon$dispatch("-1134946627", new Object[]{this})).booleanValue() : f70369e;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2004208375") ? ((Boolean) iSurgeon.surgeon$dispatch("2004208375", new Object[]{this})).booleanValue() : f70368d;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1717887411") ? ((Boolean) iSurgeon.surgeon$dispatch("-1717887411", new Object[]{this})).booleanValue() : f70366b;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-584678431") ? ((Boolean) iSurgeon.surgeon$dispatch("-584678431", new Object[]{this})).booleanValue() : f70367c;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1369178787") ? ((Boolean) iSurgeon.surgeon$dispatch("-1369178787", new Object[]{this})).booleanValue() : Log.isLoggable("AHEPreview", 2);
    }

    public final void g(@NotNull String str, @NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "607681314")) {
            iSurgeon.surgeon$dispatch("607681314", new Object[]{this, str, msg});
            return;
        }
        kotlin.jvm.internal.i.f(msg, "msg");
        if (d()) {
            System.out.println((Object) com.aliexpress.framework.base.a.a(str, ": ", msg));
        }
    }
}
