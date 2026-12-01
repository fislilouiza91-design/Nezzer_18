package bb0;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1325098526")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1325098526", new Object[0])).booleanValue();
        }
        return b() || Log.isLoggable("AECurrencyCountryOn", 3);
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1008770676") ? ((Boolean) iSurgeon.surgeon$dispatch("1008770676", new Object[0])).booleanValue() : vf0.b.a();
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1757121773")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1757121773", new Object[0])).booleanValue();
        }
        return b() || Log.isLoggable("AEHomeCurrencyOff", 3);
    }

    public static boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1366249094")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1366249094", new Object[0])).booleanValue();
        }
        return b() || Log.isLoggable("AECurrencyRecommendOn", 3);
    }
}
