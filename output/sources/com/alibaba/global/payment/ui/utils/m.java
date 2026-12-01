package com.alibaba.global.payment.ui.utils;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.feedback.service.R;
import com.taobao.analysis.v3.Constants;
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

    public static String a(Context context, long j12) {
        String strC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-209101830")) {
            return (String) iSurgeon.surgeon$dispatch("-209101830", new Object[]{context, Long.valueOf(j12)});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1637424390")) {
            Long lValueOf = Long.valueOf(j12);
            Boolean bool = Boolean.TRUE;
            return (String) iSurgeon2.surgeon$dispatch("-1637424390", new Object[]{context, lValueOf, bool, bool});
        }
        long j13 = j12 / 86400000;
        long j14 = (j12 % 86400000) / 3600000;
        long j15 = (j12 % 3600000) / 60000;
        long j16 = (j12 % 60000) / 1000;
        if (j13 > 1) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(j13);
            strC = android.taobao.windvane.jsbridge.api.d.c(" ", context.getString(R.string.str_days), " ", sb2);
        } else if (j13 == 1) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(j13);
            strC = android.taobao.windvane.jsbridge.api.d.c(" ", context.getString(R.string.str_day), " ", sb3);
        } else {
            strC = "";
        }
        return strC + (j14 >= 10 ? String.valueOf(j14) : androidx.credentials.e.b(j14, "0")) + Constants.Symbol.COLON + (j15 >= 10 ? String.valueOf(j15) : androidx.credentials.e.b(j15, "0")) + Constants.Symbol.COLON + (j16 >= 10 ? String.valueOf(j16) : androidx.credentials.e.b(j16, "0"));
    }
}
