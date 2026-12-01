package pi;

import android.content.Context;
import android.taobao.windvane.jsbridge.api.d;
import androidx.credentials.e;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:26:0x008f  */
    public static String a(Context context, long j10, boolean z10) {
        String strC;
        StringBuilder sb2;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "711590539")) {
            return (String) iSurgeon.surgeon$dispatch("711590539", new Object[]{context, Long.valueOf(j10), Boolean.valueOf(z10), Boolean.TRUE});
        }
        long jC = c(j10);
        long j11 = z10 ? jC / 86400000 : 0L;
        long j12 = z10 ? (jC % 86400000) / FelinCountDownView.HOURS_MILL : jC / FelinCountDownView.HOURS_MILL;
        long j13 = (jC % FelinCountDownView.HOURS_MILL) / FelinCountDownView.MIN_MILL;
        long j14 = (jC % FelinCountDownView.MIN_MILL) / 1000;
        if (z10) {
            if (j11 > 1) {
                sb2 = new StringBuilder();
                sb2.append(j11);
                string = context.getString(2131891186);
            } else if (j11 == 1) {
                sb2 = new StringBuilder();
                sb2.append(j11);
                string = context.getString(2131891185);
            } else if (j11 == 0) {
                sb2 = new StringBuilder();
                sb2.append(j11);
                string = context.getString(2131891185);
            } else {
                strC = CodeInputView.EMPTY_TEXT;
            }
            strC = d.c(" ", string, " ", sb2);
        } else {
            strC = CodeInputView.EMPTY_TEXT;
        }
        return strC + (j12 >= 10 ? String.valueOf(j12) : e.b(j12, SplashScreen.track.spmD)) + ":" + (j13 >= 10 ? String.valueOf(j13) : e.b(j13, SplashScreen.track.spmD)) + ":" + (j14 >= 10 ? String.valueOf(j14) : e.b(j14, SplashScreen.track.spmD));
    }

    public static String b(Context context, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1705750587")) {
            Long lValueOf = Long.valueOf(j10);
            Boolean bool = Boolean.TRUE;
            return (String) iSurgeon.surgeon$dispatch("-1705750587", new Object[]{context, lValueOf, bool, bool});
        }
        long jC = c(j10);
        long j11 = jC / 86400000;
        long j12 = (jC % 86400000) / FelinCountDownView.HOURS_MILL;
        long j13 = (jC % FelinCountDownView.HOURS_MILL) / FelinCountDownView.MIN_MILL;
        long j14 = (jC % FelinCountDownView.MIN_MILL) / 1000;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(j11);
        String strC = d.c(" ", context.getString(2131891274), " ", sb2);
        String strValueOf = j12 >= 10 ? String.valueOf(j12) : e.b(j12, SplashScreen.track.spmD);
        String strValueOf2 = j13 >= 10 ? String.valueOf(j13) : e.b(j13, SplashScreen.track.spmD);
        String strValueOf3 = j14 >= 10 ? String.valueOf(j14) : e.b(j14, SplashScreen.track.spmD);
        if (j11 <= 0) {
            return strValueOf + ":" + strValueOf2 + ":" + strValueOf3;
        }
        return strC + strValueOf + ":" + strValueOf2 + ":" + strValueOf3;
    }

    public static long c(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1200328491") ? ((Long) iSurgeon.surgeon$dispatch("1200328491", new Object[]{Long.valueOf(j10)})).longValue() : Math.round(j10 / 1000.0d) * 1000;
    }
}
