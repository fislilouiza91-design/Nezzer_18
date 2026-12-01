package com.alibaba.global.payment.ui.utils;

import android.content.Context;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    static {
        Calendar.getInstance();
        new SimpleDateFormat("HH:mm");
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        new SimpleDateFormat("yyyy-MM-dd");
        new HashMap();
    }

    public static String a(Context context, long j10) {
        String strC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-209101830")) {
            return (String) iSurgeon.surgeon$dispatch("-209101830", new Object[]{context, Long.valueOf(j10)});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1637424390")) {
            Long lValueOf = Long.valueOf(j10);
            Boolean bool = Boolean.TRUE;
            return (String) iSurgeon2.surgeon$dispatch("-1637424390", new Object[]{context, lValueOf, bool, bool});
        }
        long j11 = j10 / 86400000;
        long j12 = (j10 % 86400000) / FelinCountDownView.HOURS_MILL;
        long j13 = (j10 % FelinCountDownView.HOURS_MILL) / FelinCountDownView.MIN_MILL;
        long j14 = (j10 % FelinCountDownView.MIN_MILL) / 1000;
        if (j11 > 1) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(j11);
            strC = android.taobao.windvane.jsbridge.api.d.c(" ", context.getString(2131891186), " ", sb2);
        } else if (j11 == 1) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(j11);
            strC = android.taobao.windvane.jsbridge.api.d.c(" ", context.getString(2131891185), " ", sb3);
        } else {
            strC = CodeInputView.EMPTY_TEXT;
        }
        return strC + (j12 >= 10 ? String.valueOf(j12) : androidx.credentials.e.b(j12, SplashScreen.track.spmD)) + ":" + (j13 >= 10 ? String.valueOf(j13) : androidx.credentials.e.b(j13, SplashScreen.track.spmD)) + ":" + (j14 >= 10 ? String.valueOf(j14) : androidx.credentials.e.b(j14, SplashScreen.track.spmD));
    }
}
