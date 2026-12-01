package ug0;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.exception.AeResultException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, String> f70670a = new HashMap<>();

    public static String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "660455493") ? (String) iSurgeon.surgeon$dispatch("660455493", new Object[]{str}) : f70670a.get(str);
    }

    public static boolean b(AeResultException aeResultException, Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "382055860")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("382055860", new Object[]{aeResultException, activity, null, str})).booleanValue();
        }
        if (g.a().b() != null) {
            return g.a().b().a(aeResultException, activity, str);
        }
        return false;
    }

    public static boolean c(Exception exc, Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-762245177")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-762245177", new Object[]{exc, activity})).booleanValue();
        }
        if (g.a().b() != null) {
            return g.a().b().b(exc, activity);
        }
        return false;
    }

    public static void d(HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1713120629")) {
            iSurgeon.surgeon$dispatch("-1713120629", new Object[]{map});
            return;
        }
        HashMap<String, String> map2 = f70670a;
        map2.clear();
        if (map == null || map.isEmpty()) {
            return;
        }
        map2.putAll(map);
    }
}
