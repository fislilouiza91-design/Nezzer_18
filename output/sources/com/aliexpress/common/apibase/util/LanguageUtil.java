package com.aliexpress.common.apibase.util;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.MailingAddress;
import com.aliexpress.service.utils.l;
import com.taobao.message.kit.monitor.TraceMonitor;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class LanguageUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    static HashMap<String, String> languageMap;
    private static LanguageInterface mLanguageManager;

    public interface LanguageInterface {
        String getAppLanguage();
    }

    static {
        HashMap<String, String> map = new HashMap<>();
        languageMap = map;
        map.put("en", TraceMonitor.UNKNOW_ERROR_CODE);
        languageMap.put("ru", "0004");
        languageMap.put("pt", "0006");
        languageMap.put("es", "0005");
        languageMap.put("id", "0014");
        languageMap.put("tr", "0011");
        languageMap.put("fr", "0002");
        languageMap.put("de", "0003");
        languageMap.put("it", "0001");
        languageMap.put("th", "0013");
        languageMap.put("he", "0015");
    }

    public static String getAppLanguage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "320216462")) {
            return (String) iSurgeon.surgeon$dispatch("320216462", new Object[0]);
        }
        LanguageInterface languageInterface = mLanguageManager;
        return languageInterface != null ? languageInterface.getAppLanguage() : MailingAddress.TARGET_LANG_EN;
    }

    public static String getP4PPid(String str) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1338218166")) {
            return (String) iSurgeon.surgeon$dispatch("1338218166", new Object[]{str});
        }
        try {
            String strSubstring = getAppLanguage().substring(0, 2);
            if (TextUtils.isEmpty(languageMap.get(strSubstring))) {
                str2 = "809_0000";
            } else {
                str2 = "809_" + languageMap.get(strSubstring);
            }
            if (TextUtils.isEmpty(str)) {
                return str2 + "_0201";
            }
            return str2 + "_0101";
        } catch (Exception e12) {
            l.d("", e12, new Object[0]);
            return "809_";
        }
    }

    public static void setAppLanageManager(LanguageInterface languageInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-803076215")) {
            iSurgeon.surgeon$dispatch("-803076215", new Object[]{languageInterface});
        } else {
            mLanguageManager = languageInterface;
        }
    }

    public static String getAppLanguage(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-222850902") ? (String) iSurgeon.surgeon$dispatch("-222850902", new Object[]{context}) : getAppLanguage();
    }
}
