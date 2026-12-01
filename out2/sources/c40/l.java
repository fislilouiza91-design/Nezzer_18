package c40;

import androidx.core.app.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-481107102")) {
            iSurgeon.surgeon$dispatch("-481107102", new Object[]{str, exc});
            return;
        }
        HashMap mapB = androidx.appcompat.widget.k.b("popTrackTag", "true");
        q.d(exc, new StringBuilder(), InitSecurityBridge.BLANK_STRING, mapB, "errorMsg");
        aj1.j.g(str, mapB);
    }

    public static void b(String str, Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "22800593")) {
            iSurgeon.surgeon$dispatch("22800593", new Object[]{str, th});
            return;
        }
        HashMap mapB = androidx.appcompat.widget.k.b("popTrackTag", "true");
        if (th != null) {
            androidx.appcompat.view.menu.c.c(th, new StringBuilder(), InitSecurityBridge.BLANK_STRING, mapB, "errorMsg");
        }
        aj1.j.g(str, mapB);
    }
}
