package cd0;

import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.monitor.launch.AppLauncherMonitor;
import com.aliexpress.service.utils.l;
import com.aliexpress.turtle.Tshell;
import com.taobao.application.common.Apm;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements Apm.OnPageListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void onPageChanged(@Nullable String str, int i, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "34944020")) {
            iSurgeon.surgeon$dispatch("34944020", new Object[]{this, str, Integer.valueOf(i), Long.valueOf(j)});
            return;
        }
        com.aliexpress.module.launcher.monitor.util.a.e("AEApmPageListener", "onPageChanged, pageName: " + ((Object) str) + ", state: " + i, new Object[0]);
        l.a(kotlin.jvm.internal.i.l(str, "PageListener: pageName: "), "state: " + i + ", p2: " + j + " vs " + SystemClock.elapsedRealtime(), new Object[0]);
        Tshell.getInstance().onPageChanged(str, i, j);
        if (str == null) {
            return;
        }
        h.a.i(i, j, str);
        AppLauncherMonitor.a.f(6, i, str);
    }
}
