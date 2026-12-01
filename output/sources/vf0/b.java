package vf0;

import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.Variation;
import com.aliexpress.android.abtest.VariationSet;
import com.aliexpress.app.AEApp;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f71460a;

    public static boolean a() {
        SharedPreferences sharedPreferences;
        VariationSet variationSetB;
        Variation variation;
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zEquals = false;
        if (InstrumentAPI.support(iSurgeon, "-497648060")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-497648060", new Object[0])).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-133999570")) {
            sharedPreferences = (SharedPreferences) iSurgeon2.surgeon$dispatch("-133999570", new Object[0]);
        } else {
            try {
                AEApp aEApp = com.aidc.immortal.a.f8351a;
                sharedPreferences = aEApp != null ? aEApp.getSharedPreferences("currency_linkage_experiment", 0) : null;
            } catch (Throwable unused) {
            }
        }
        if (sharedPreferences == null) {
            return false;
        }
        if (f71460a == null) {
            f71460a = Boolean.valueOf(sharedPreferences.getBoolean("experiment_enabled", false));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1845685880")) {
            zEquals = ((Boolean) iSurgeon3.surgeon$dispatch("-1845685880", new Object[0])).booleanValue();
        } else {
            try {
                c cVarD = c.d();
                if (cVarD != null && (variationSetB = cVarD.b("address", "currency_enable")) != null && (variation = variationSetB.getVariation("enable")) != null) {
                    zEquals = "1".equals(variation.getValueAsString("0"));
                }
            } catch (Throwable unused2) {
            }
        }
        if (zEquals != f71460a.booleanValue()) {
            sharedPreferences.edit().putBoolean("experiment_enabled", zEquals).apply();
        }
        return f71460a.booleanValue();
    }
}
