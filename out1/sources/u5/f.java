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
    public static final f f16403a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f16404b = Log.isLoggable("AHELocalLog", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f16405c = Log.isLoggable("AHEOptimize", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f16406d = Log.isLoggable("AHEBindingXLog", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f16407e = Log.isLoggable("AHEBatchHotLoad", 2);

    public final void a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1844795660")) {
            iSurgeon.surgeon$dispatch("1844795660", new Object[]{this, "AHEBatchHotLoad", str});
        } else {
            kotlin.jvm.internal.i.f(str, "msg");
        }
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1134946627") ? ((Boolean) iSurgeon.surgeon$dispatch("-1134946627", new Object[]{this})).booleanValue() : f16407e;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2004208375") ? ((Boolean) iSurgeon.surgeon$dispatch("2004208375", new Object[]{this})).booleanValue() : f16406d;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1717887411") ? ((Boolean) iSurgeon.surgeon$dispatch("-1717887411", new Object[]{this})).booleanValue() : f16404b;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-584678431") ? ((Boolean) iSurgeon.surgeon$dispatch("-584678431", new Object[]{this})).booleanValue() : f16405c;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1369178787") ? ((Boolean) iSurgeon.surgeon$dispatch("-1369178787", new Object[]{this})).booleanValue() : Log.isLoggable("AHEPreview", 2);
    }

    public final void g(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "607681314")) {
            iSurgeon.surgeon$dispatch("607681314", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str2, "msg");
        if (d()) {
            System.out.println((Object) com.aliexpress.framework.base.a.a(str, ": ", str2));
        }
    }
}
