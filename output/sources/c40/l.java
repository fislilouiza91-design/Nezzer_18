package c40;

import androidx.core.app.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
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
        HashMap mapB = androidx.appcompat.widget.k.b("popTrackTag", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        q.d(exc, new StringBuilder(), "", mapB, "errorMsg");
        aj1.j.g(str, mapB);
    }

    public static void b(String str, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "22800593")) {
            iSurgeon.surgeon$dispatch("22800593", new Object[]{str, th2});
            return;
        }
        HashMap mapB = androidx.appcompat.widget.k.b("popTrackTag", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        if (th2 != null) {
            androidx.appcompat.view.menu.c.c(th2, new StringBuilder(), "", mapB, "errorMsg");
        }
        aj1.j.g(str, mapB);
    }
}
