package t30;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, String str2, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-303346831")) {
            iSurgeon.surgeon$dispatch("-303346831", new Object[]{str, str2, th2});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap mapB = androidx.appcompat.widget.k.b("popTrackTag", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        if (!TextUtils.isEmpty(str2)) {
            mapB.put("desc", str2);
        }
        androidx.appcompat.view.menu.c.c(th2, new StringBuilder(), "", mapB, "errorMsg");
        aj1.j.g(str, mapB);
    }

    public static void b(String str, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-85104517")) {
            iSurgeon.surgeon$dispatch("-85104517", new Object[]{str, th2});
        } else {
            a(str, null, th2);
        }
    }
}
