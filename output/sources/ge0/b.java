package ge0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import java.util.HashMap;
import java.util.Map;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-691964379")) {
            iSurgeon.surgeon$dispatch("-691964379", new Object[]{str, str2, str3, null});
        } else {
            if (str == null || str3 == null) {
                return;
            }
            i.e(str, str2, str3, c(str, null));
        }
    }

    public static void b(String str, String str2, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-533552209")) {
            iSurgeon.surgeon$dispatch("-533552209", new Object[]{str, str2, map});
        } else if (str != null) {
            i.f(str, str2, c(str, map));
        }
    }

    public static Map c(String str, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "225820036")) {
            return (Map) iSurgeon.surgeon$dispatch("225820036", new Object[]{str, map});
        }
        if ("CameraScan".equals(str)) {
            if (map == null) {
                map = new HashMap();
            }
            map.put("scene", "image_search");
            map.put(DictionaryKeys.V2_PAGENAME, "CameraScan");
        }
        return map;
    }

    public static void d(String str, String str2, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1945054551")) {
            iSurgeon.surgeon$dispatch("1945054551", new Object[]{str, str2, map});
        } else if (str != null) {
            i.u(str2, c(str, map));
        }
    }

    public static void e(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-624611673")) {
            iSurgeon.surgeon$dispatch("-624611673", new Object[]{str, str2, str3, null});
        } else {
            if (str == null || str3 == null) {
                return;
            }
            i.E(str, str2, str3, c(str, null));
        }
    }

    public static void f(String str, String str2, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "455399601")) {
            iSurgeon.surgeon$dispatch("455399601", new Object[]{str, str2, map});
        } else if (str != null) {
            i.F(str, str2, c(str, map));
        }
    }
}
