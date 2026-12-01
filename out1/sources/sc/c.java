package sc;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import dc.l;
import dc.n;
import java.util.HashMap;
import tg0.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static n f15797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static l f15798b;

    static {
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("en", "0000", "ru", "0004");
        mapA.put("pt", "0006");
        mapA.put("es", "0005");
        mapA.put("id", "0014");
        mapA.put("tr", "0011");
        mapA.put("fr", "0002");
        mapA.put("de", "0003");
        mapA.put("it", "0001");
        mapA.put("th", "0013");
        mapA.put("he", "0015");
    }

    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-795066213")) {
            return (String) iSurgeon.surgeon$dispatch("-795066213", new Object[0]);
        }
        l lVar = f15798b;
        if (lVar != null) {
            return lVar.a();
        }
        String appLanguage = i.e().getAppLanguage();
        return !TextUtils.isEmpty(appLanguage) ? appLanguage : "en_US";
    }

    @Nullable
    public static String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-908236136")) {
            return (String) iSurgeon.surgeon$dispatch("-908236136", new Object[0]);
        }
        n nVar = f15797a;
        if (nVar != null) {
            return nVar.a();
        }
        String strG = tg0.e.q().g();
        if (TextUtils.isEmpty(strG)) {
            return null;
        }
        return strG;
    }

    public static void c(l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "303524114")) {
            iSurgeon.surgeon$dispatch("303524114", new Object[]{lVar});
        } else {
            f15798b = lVar;
        }
    }

    public static void d(n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-877719267")) {
            iSurgeon.surgeon$dispatch("-877719267", new Object[]{nVar});
        } else {
            f15797a = nVar;
        }
    }
}
