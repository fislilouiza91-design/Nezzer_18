package pi;

import android.content.Context;
import android.taobao.windvane.jsbridge.api.d;
import androidx.credentials.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.feedback.service.R;
import com.taobao.analysis.v3.Constants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:26:0x008f  */
    public static String a(Context context, long j12, boolean z12) {
        String strC;
        StringBuilder sb2;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "711590539")) {
            return (String) iSurgeon.surgeon$dispatch("711590539", new Object[]{context, Long.valueOf(j12), Boolean.valueOf(z12), Boolean.TRUE});
        }
        long jC = c(j12);
        long j13 = z12 ? jC / 86400000 : 0L;
        long j14 = z12 ? (jC % 86400000) / 3600000 : jC / 3600000;
        long j15 = (jC % 3600000) / 60000;
        long j16 = (jC % 60000) / 1000;
        if (z12) {
            if (j13 > 1) {
                sb2 = new StringBuilder();
                sb2.append(j13);
                string = context.getString(R.string.str_days);
            } else if (j13 == 1) {
                sb2 = new StringBuilder();
                sb2.append(j13);
                string = context.getString(R.string.str_day);
            } else if (j13 == 0) {
                sb2 = new StringBuilder();
                sb2.append(j13);
                string = context.getString(R.string.str_day);
            } else {
                strC = "";
            }
            strC = d.c(" ", string, " ", sb2);
        } else {
            strC = "";
        }
        return strC + (j14 >= 10 ? String.valueOf(j14) : e.b(j14, "0")) + Constants.Symbol.COLON + (j15 >= 10 ? String.valueOf(j15) : e.b(j15, "0")) + Constants.Symbol.COLON + (j16 >= 10 ? String.valueOf(j16) : e.b(j16, "0"));
    }

    public static String b(Context context, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1705750587")) {
            Long lValueOf = Long.valueOf(j12);
            Boolean bool = Boolean.TRUE;
            return (String) iSurgeon.surgeon$dispatch("-1705750587", new Object[]{context, lValueOf, bool, bool});
        }
        long jC = c(j12);
        long j13 = jC / 86400000;
        long j14 = (jC % 86400000) / 3600000;
        long j15 = (jC % 3600000) / 60000;
        long j16 = (jC % 60000) / 1000;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(j13);
        String strC = d.c(" ", context.getString(R.string.time_d), " ", sb2);
        String strValueOf = j14 >= 10 ? String.valueOf(j14) : e.b(j14, "0");
        String strValueOf2 = j15 >= 10 ? String.valueOf(j15) : e.b(j15, "0");
        String strValueOf3 = j16 >= 10 ? String.valueOf(j16) : e.b(j16, "0");
        if (j13 <= 0) {
            return strValueOf + Constants.Symbol.COLON + strValueOf2 + Constants.Symbol.COLON + strValueOf3;
        }
        return strC + strValueOf + Constants.Symbol.COLON + strValueOf2 + Constants.Symbol.COLON + strValueOf3;
    }

    public static long c(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1200328491") ? ((Long) iSurgeon.surgeon$dispatch("1200328491", new Object[]{Long.valueOf(j12)})).longValue() : Math.round(j12 / 1000.0d) * 1000;
    }
}
