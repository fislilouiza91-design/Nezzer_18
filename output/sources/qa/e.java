package qa;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;
import tg0.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1336425049")) {
            iSurgeon.surgeon$dispatch("-1336425049", new Object[]{runnable});
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    public static void b(Map map, oa.a aVar) {
        int i12 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "549222422")) {
            iSurgeon.surgeon$dispatch("549222422", new Object[]{map, null, aVar});
            return;
        }
        oa.e eVarD = oa.c.a().d();
        String appLanguage = i.e().getAppLanguage();
        if (eVarD != null && appLanguage.equals(eVarD.a())) {
            a(new com.aliexpress.android.moduleaisku.ui.view.e(aVar, eVarD, i12));
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1940643951")) {
            iSurgeon2.surgeon$dispatch("1940643951", new Object[]{map, aVar});
        } else {
            ra.b.f67134a.a(map, new d(aVar));
        }
    }

    public static void c(Map map, oa.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1312407750")) {
            iSurgeon.surgeon$dispatch("-1312407750", new Object[]{map, null, aVar});
            return;
        }
        if (map == null) {
            map = new HashMap();
        }
        ra.b.f67134a.a(map, new c(map, aVar));
    }
}
