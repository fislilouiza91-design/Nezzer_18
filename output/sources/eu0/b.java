package eu0;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(String str, String str2) {
        double dDoubleValue;
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-61050931")) {
            return (String) iSurgeon.surgeon$dispatch("-61050931", new Object[]{str, str2});
        }
        if (str2 != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1903142215")) {
                iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("-1903142215", new Object[]{str2})).intValue();
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-368261722")) {
                    dDoubleValue = ((Double) iSurgeon3.surgeon$dispatch("-368261722", new Object[]{str2})).doubleValue();
                } else {
                    dDoubleValue = 0.0d;
                    try {
                        if (!TextUtils.isEmpty(str2)) {
                            dDoubleValue = Double.parseDouble(str2);
                        }
                    } catch (Exception e12) {
                        i.a("ChannelFactory_parseDouble_error", e12);
                    }
                }
                iIntValue = (int) dDoubleValue;
            }
            if (iIntValue >= 3) {
                if (TextUtils.isEmpty(str)) {
                    return "https://m.aliexpress.com/app/bricks.html";
                }
                if (str.contains("LP_Deals2")) {
                    return "https://m.aliexpress.com/app/deals_bricks.html";
                }
                if (str.contains("timeline_main")) {
                    return "https://m.aliexpress.com/app/time_line_bricks.html";
                }
                if (str.contains("AppLP_CoinCenter")) {
                    return "https://m.aliexpress.com/app/coin_bricks.html";
                }
                if (str.contains("spanish_tmall") || str.contains("tmall_fashion") || str.contains("tmall_electrolics")) {
                    return "https://m.aliexpress.com/app/spanish.html";
                }
                if (str.contains("fanzone_home_new")) {
                    return "https://m.aliexpress.com/app/ugc_fan_zone_bricks.html";
                }
                return (str.contains("UGC_FanZone_Poplar_Collection") || str.contains("ugc_inspiration_usersharing_lp") || str.toUpperCase().contains("UGC_")) ? "https://m.aliexpress.com/app/base_ugc_bricks.html" : "https://m.aliexpress.com/app/bricks.html";
            }
        }
        if (TextUtils.isEmpty(str)) {
            return "https://m.aliexpress.com/app/channel_shell.html";
        }
        if (str.contains("LP_Deals2")) {
            return "https://m.aliexpress.com/app/deals_channel.html";
        }
        if (str.contains("timeline")) {
            return "https://m.aliexpress.com/app/time_line.html";
        }
        return str.contains("AppLP_CoinCenter") ? "https://m.aliexpress.com/app/coin_channel.html" : "https://m.aliexpress.com/app/channel_shell.html";
    }
}
