package tg0;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "663120595")) {
            iSurgeon.surgeon$dispatch("663120595", new Object[0]);
            return;
        }
        try {
            ib0.a.c().B("RegisterCountryManager_CountryCode");
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public static String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1991158723")) {
            return (String) iSurgeon.surgeon$dispatch("1991158723", new Object[0]);
        }
        try {
            return ib0.a.c().n("RegisterCountryManager_CountryCode", "");
        } catch (Exception e12) {
            e12.printStackTrace();
            return "";
        }
    }

    public static void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-703572973")) {
            iSurgeon.surgeon$dispatch("-703572973", new Object[]{str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                ib0.a.c().A("RegisterCountryManager_CountryCode", str);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }
}
