package androidx.core.app;

import android.os.HandlerThread;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.track.TrackHelper;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a0 implements zg0.c, xi1.c {
    public static HandlerThread b(String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        return handlerThread;
    }

    public static boolean c(String str, String str2, String str3, boolean z10) {
        String lowerCase = str.toLowerCase();
        kotlin.jvm.internal.i.e(lowerCase, str2);
        return kotlin.text.w.u(lowerCase, str3, z10);
    }

    public void a(xi1.g gVar) {
        if (!gVar.o()) {
            HashMap map = new HashMap();
            map.put("c_id", CodeInputView.EMPTY_TEXT);
            TrackHelper.t("c_id", map, false);
        } else {
            String str = (String) gVar.k();
            new HashMap();
            if (TrackHelper.b()) {
                TrackHelper.c().setUserProperty("c_id", str);
            }
        }
    }

    public void onConfigUpdate(String str, Map map) {
        com.aliexpress.component.webview.whitescreen.e.a(str, map);
    }
}
