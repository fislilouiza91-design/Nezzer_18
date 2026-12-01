package com.aliexpress.common.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.t;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final HashMap<String, String> a;

    static {
        HashMap<String, String> map = new HashMap<>();
        a = map;
        map.put("AZ", "AER");
        map.put("AM", "AER");
        map.put("BY", "AER");
        map.put("GE", "AER");
        map.put("KZ", "AER");
        map.put("KG", "AER");
        map.put("MD", "AER");
        map.put("RU", "AER");
        map.put("TJ", "AER");
        map.put("TM", "AER");
        map.put("UZ", "AER");
    }

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2036437834")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2036437834", new Object[0])).booleanValue();
        }
        if (t.a) {
            return true;
        }
        String strN = ib0.a.c().n("show_jv_country", "true");
        com.aliexpress.service.utils.l.e("CountryManager", android.taobao.windvane.embed.a.c("get hide JV switch:", strN), new Object[0]);
        return !"true".equals(strN);
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1951457945")) {
            iSurgeon.surgeon$dispatch("1951457945", new Object[0]);
        } else {
            if (t.a) {
                return;
            }
            OrangeConfig.getInstance().registerListener(new String[]{"JVCountryOfShipto"}, new h(), true);
        }
    }
}
