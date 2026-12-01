package com.aliexpress.framework.pojo;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.ju.track.param.BaseParamBuilder;
import com.taobao.tao.messagekit.core.Contants.Constant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Locale {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String DEFAULT_Locale = "en_US";
    private static Map<String, String> localeMap = new HashMap(19);
    private static Map<String, String> standardLocaleMap = new HashMap(18);

    static {
        localeMap.put("en", "en_US");
        localeMap.put("ru", MailingAddress.TARGET_LANG_RU);
        localeMap.put("pt", "pt_BR");
        localeMap.put("fr", "fr_FR");
        localeMap.put("es", "es_ES");
        localeMap.put("id", "in_ID");
        localeMap.put("it", "it_IT");
        localeMap.put("ar", "ar_MA");
        localeMap.put("de", "de_DE");
        localeMap.put("nl", "nl_NL");
        localeMap.put("ja", "ja_JP");
        localeMap.put("ko", "ko_KR");
        localeMap.put("th", "th_TH");
        localeMap.put("vi", "vi_VN");
        localeMap.put("iw", "iw_IL");
        localeMap.put("tr", "tr_TR");
        localeMap.put("pl", "pl_PL");
        localeMap.put("he", "iw_IL");
        localeMap.put("uk", "uk_UA");
        localeMap.put("sv", "sv_SE");
        localeMap.put("fi", "fi_FI");
        localeMap.put(Constant.Monitor.C_CONSUME_SUCCESS, "cs_CZ");
        localeMap.put("da", "da_DK");
        localeMap.put("hu", "hu_HU");
        localeMap.put("no", "no_NO");
        localeMap.put("zh", "zh_CN");
        localeMap.put("zh_TW", "zh_TW");
        localeMap.put("zh_HK", "zh_HK");
        localeMap.put("sr", "sr_RS");
        localeMap.put("sw", "sw_TZ");
        localeMap.put("si", "si_LK");
        localeMap.put("ur", "ur_PK");
        localeMap.put("bn", "bn_BD");
        localeMap.put("ne", "ne_NP");
        standardLocaleMap.put("en", "en_US");
        standardLocaleMap.put("ru", MailingAddress.TARGET_LANG_RU);
        standardLocaleMap.put("pt", "pt_PT");
        standardLocaleMap.put("es", "es_ES");
        standardLocaleMap.put("id", "in_ID");
        standardLocaleMap.put("tr", "tr_TR");
        standardLocaleMap.put("fr", "fr_FR");
        standardLocaleMap.put("de", "de_DE");
        standardLocaleMap.put("it", "it_IT");
        standardLocaleMap.put("th", "th_TH");
        standardLocaleMap.put("he", "he_IL");
        standardLocaleMap.put("ja", "ja_JP");
        standardLocaleMap.put("ko", "ko_KR");
        standardLocaleMap.put("pl", "pl_PL");
        standardLocaleMap.put("nl", "nl_NL");
        standardLocaleMap.put("ar", "ar_SA");
        standardLocaleMap.put("vi", "vi_VN");
        standardLocaleMap.put("uk", "uk_UA");
        standardLocaleMap.put("sv", "sv_SE");
        standardLocaleMap.put("fi", "fi_FI");
        standardLocaleMap.put(Constant.Monitor.C_CONSUME_SUCCESS, "cs_CZ");
        standardLocaleMap.put("da", "da_DK");
        standardLocaleMap.put("hu", "hu_HU");
        standardLocaleMap.put("no", "no_NO");
        standardLocaleMap.put("zh", "zh_CN");
        standardLocaleMap.put("zh_TW", "zh_TW");
        standardLocaleMap.put("zh_HK", "zh_HK");
        standardLocaleMap.put("sr", "sr_RS");
        standardLocaleMap.put("sw", "sw_TZ");
        standardLocaleMap.put("si", "si_LK");
        standardLocaleMap.put("ur", "ur_PK");
        standardLocaleMap.put("bn", "bn_BD");
        standardLocaleMap.put("ne", "ne_NP");
    }

    @NonNull
    public static String getLocale(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1199848325")) {
            return (String) iSurgeon.surgeon$dispatch("-1199848325", new Object[]{str});
        }
        if (str == null) {
            return "en_US";
        }
        String str2 = localeMap.get(str);
        if (str2 != null) {
            return str2;
        }
        if (str.contains(BaseParamBuilder.DIVIDER)) {
            str = str.split(BaseParamBuilder.DIVIDER)[0];
        }
        String str3 = localeMap.get(str);
        return str3 != null ? str3 : "en_US";
    }

    @NonNull
    public static String getStandardLocale(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-50647080")) {
            return (String) iSurgeon.surgeon$dispatch("-50647080", new Object[]{str});
        }
        if (str == null) {
            return "en_US";
        }
        String str2 = standardLocaleMap.get(str);
        if (str2 != null) {
            return str2;
        }
        if (str.contains(BaseParamBuilder.DIVIDER)) {
            str = str.split(BaseParamBuilder.DIVIDER)[0];
        }
        String str3 = standardLocaleMap.get(str);
        return str3 != null ? str3 : "en_US";
    }
}
