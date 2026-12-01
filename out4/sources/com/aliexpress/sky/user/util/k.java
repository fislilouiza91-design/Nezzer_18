package com.aliexpress.sky.user.util;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final HashMap a;

    static {
        HashMap map = new HashMap(19);
        a = map;
        HashMap map2 = new HashMap(18);
        map.put("en", "en_US");
        map.put("ru", "ru_RU");
        map.put("pt", "pt_BR");
        map.put("fr", "fr_FR");
        map.put("es", "es_ES");
        map.put("in", "in_ID");
        map.put("it", "it_IT");
        map.put("ar", "ar_MA");
        map.put("de", "de_DE");
        map.put("nl", "nl_NL");
        map.put("ja", "ja_JP");
        map.put("ko", "ko_KR");
        map.put("th", "th_TH");
        map.put("vi", "vi_VN");
        map.put("iw", "iw_IL");
        map.put("tr", "tr_TR");
        map.put("pl", "pl_PL");
        map.put("he", "iw_IL");
        map.put("uk", "uk_UA");
        map2.put("en", "en_US");
        map2.put("ru", "ru_RU");
        map2.put("pt", "pt_PT");
        map2.put("es", "es_ES");
        map2.put(ProtocolConst.KEY_ID, "in_ID");
        map2.put("tr", "tr_TR");
        map2.put("fr", "fr_FR");
        map2.put("de", "de_DE");
        map2.put("it", "it_IT");
        map2.put("th", "th_TH");
        map2.put("he", "he_IL");
        map2.put("ja", "ja_JP");
        map2.put("ko", "ko_KR");
        map2.put("pl", "pl_PL");
        map2.put("nl", "nl_NL");
        map2.put("ar", "ar_SA");
        map2.put("vi", "vi_VN");
        map2.put("uk", "uk_UA");
    }

    @NonNull
    public static String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "558257281")) {
            return (String) iSurgeon.surgeon$dispatch("558257281", new Object[]{str});
        }
        if (str == null) {
            return "en_US";
        }
        HashMap map = a;
        return !map.containsKey(str) ? "en_US" : (String) map.get(str);
    }
}
