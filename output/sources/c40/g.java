package c40;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2118697996")) {
            return (String) iSurgeon.surgeon$dispatch("2118697996", new Object[]{str});
        }
        return (!x.c(str) && str.startsWith("https://www.aliexpress.com/p/poplayer-app-upr/index.html")) ? "htmlFiles/nativePopHtmlUpr.html" : "";
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1337435567")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1337435567", new Object[0])).booleanValue();
        }
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs("ae_android_pop_orange_config");
        if (configs == null || !configs.containsKey("popxLocalFile")) {
            return true;
        }
        boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(configs.get("popxLocalFile"));
        HashMap mapB = androidx.appcompat.widget.k.b("popTrackTag", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        mapB.put("popxLocalFile", String.valueOf(zEquals));
        aj1.j.d("WebPop", "AEPLOrangeConfig", mapB);
        return zEquals;
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1390364010")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1390364010", new Object[0])).booleanValue();
        }
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs("ae_android_pop_orange_config");
        if (configs == null || !configs.containsKey("isSsrOpen")) {
            return false;
        }
        boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(configs.get("isSsrOpen"));
        HashMap mapB = androidx.appcompat.widget.k.b("popTrackTag", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        mapB.put("isSsrOpen", String.valueOf(zEquals));
        aj1.j.d("WebPop", "AEPLOrangeConfig", mapB);
        return zEquals;
    }

    public static boolean d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "691216745")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("691216745", new Object[]{str})).booleanValue();
        }
        return !x.c(str) && str.startsWith("https://www.aliexpress.com/p/poplayer-app-upr/index.html");
    }
}
