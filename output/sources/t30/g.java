package t30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap<String, g> f68851b = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Matcher f68852a;

    public static synchronized boolean a(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-763733294")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-763733294", new Object[]{str, str2})).booleanValue();
        }
        try {
            HashMap<String, g> map = f68851b;
            g gVar = map.get(str);
            if (gVar == null) {
                gVar = new g();
                gVar.f68852a = Pattern.compile(str).matcher("");
                map.put(str, gVar);
            }
            return gVar.f68852a.reset(str2).find();
        } catch (Exception e12) {
            f.f("PatternMatcher.match %s --> %s error", str, str2);
            f.h("PatternMatcher.match", e12);
            return false;
        }
    }
}
