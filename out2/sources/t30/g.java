package t30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final HashMap<String, g> b = new HashMap<>();
    public Matcher a;

    public static synchronized boolean a(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-763733294")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-763733294", new Object[]{str, str2})).booleanValue();
        }
        try {
            HashMap<String, g> map = b;
            g gVar = map.get(str);
            if (gVar == null) {
                gVar = new g();
                gVar.a = Pattern.compile(str).matcher(InitSecurityBridge.BLANK_STRING);
                map.put(str, gVar);
            }
            return gVar.a.reset(str2).find();
        } catch (Exception e) {
            f.f("PatternMatcher.match %s --> %s error", str, str2);
            f.h("PatternMatcher.match", e);
            return false;
        }
    }
}
