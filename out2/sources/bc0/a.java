package bc0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Properties;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();
    public static boolean b;
    public static boolean c;

    public final void a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "939529556")) {
            iSurgeon.surgeon$dispatch("939529556", new Object[]{this, str});
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-800641569")) {
            iSurgeon.surgeon$dispatch("-800641569", new Object[]{this});
        } else {
            b = false;
            c = false;
        }
    }

    public final void c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1020919661")) {
            iSurgeon.surgeon$dispatch("1020919661", new Object[]{this, str});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-464975881")) {
            iSurgeon2.surgeon$dispatch("-464975881", new Object[]{this, str, InitSecurityBridge.BLANK_STRING});
            return;
        }
        ph.e.f("diamond_monitor_flow", new Object[]{((Object) str) + " "});
        try {
            ke.i.d(str, new Properties());
        } catch (Throwable unused) {
        }
    }

    public final void d(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1997720935")) {
            iSurgeon.surgeon$dispatch("1997720935", new Object[]{this, num});
        } else {
            if (c) {
                return;
            }
            c(kotlin.jvm.internal.i.l(num, "diamond_monitor_flow_floor_list_size: "));
            c = true;
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1938630580")) {
            iSurgeon.surgeon$dispatch("-1938630580", new Object[]{this});
        } else {
            if (b) {
                return;
            }
            c("diamond_monitor_flow_home_api");
            b = true;
        }
    }
}
