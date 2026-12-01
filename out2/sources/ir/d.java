package ir;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile String a;
    public static volatile String b;

    public static String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2128812482") ? (String) iSurgeon.surgeon$dispatch("2128812482", new Object[]{str}) : n.a(str);
    }

    public static void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "35731134")) {
            iSurgeon.surgeon$dispatch("35731134", new Object[0]);
            return;
        }
        if (TextUtils.isEmpty(a)) {
            a = a("adc-bridge.js");
        }
        if (TextUtils.isEmpty(b)) {
            b = a("adc-bridge_v1.js");
        }
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-44900061")) {
            return (String) iSurgeon.surgeon$dispatch("-44900061", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!(InstrumentAPI.support(iSurgeon2, "267722810") ? (Boolean) iSurgeon2.surgeon$dispatch("267722810", new Object[0]) : Boolean.valueOf(AdcConfigManager.a.e("enable_use_adc_fms_v1", true))).booleanValue()) {
            if (a != null && !TextUtils.isEmpty(a)) {
                return a;
            }
            String strA = a("adc-bridge.js");
            a = strA;
            return strA;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1171266110")) {
            return (String) iSurgeon3.surgeon$dispatch("1171266110", new Object[]{this});
        }
        if (b != null && !TextUtils.isEmpty(b)) {
            return b;
        }
        String strA2 = a("adc-bridge_v1.js");
        b = strA2;
        return strA2;
    }
}
