package o71;

import aj1.j;
import android.app.Application;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile Application a;

    public static Context a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-973726622")) {
            return (Context) iSurgeon.surgeon$dispatch("-973726622", new Object[0]);
        }
        try {
            AEApp aEApp = com.aidc.immortal.a.a;
            return aEApp != null ? aEApp : b();
        } catch (Exception e) {
            c.b("AppContextUtil", "getAppContext error:" + e);
            return null;
        }
    }

    public static Application b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-883235185")) {
            return (Application) iSurgeon.surgeon$dispatch("-883235185", new Object[0]);
        }
        if (a == null) {
            synchronized (d.class) {
                if (a == null) {
                    try {
                        a = (Application) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", new Class[0]).invoke(null, new Object[0]);
                    } catch (Exception e) {
                        c.b("AppContextUtil", "getApplicationByReflection error:" + e);
                        HashMap map = new HashMap();
                        map.put("errorMsg", e.getMessage());
                        j.g("AppContextUtil_getApplicationByReflection", map);
                    }
                }
            }
        }
        return a;
    }
}
