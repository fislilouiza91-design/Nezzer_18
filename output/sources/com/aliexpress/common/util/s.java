package com.aliexpress.common.util;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.CurrencyUtil;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.huawei.hms.framework.common.ContainerUtils;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1503981815") ? (String) iSurgeon.surgeon$dispatch("-1503981815", new Object[]{str}) : b(b(b(str, "fromApp", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES), "_currency", CurrencyUtil.getAppCurrencyCode()), "_lang", LanguageUtil.getAppLanguage());
    }

    public static String b(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "793706315") ? (String) iSurgeon.surgeon$dispatch("793706315", new Object[]{str, str2, str3}) : c(str, str2, str3, false);
    }

    public static String c(String str, String str2, String str3, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1573850881")) {
            return (String) iSurgeon.surgeon$dispatch("1573850881", new Object[]{str, str2, str3, Boolean.valueOf(z12)});
        }
        StringBuffer stringBuffer = new StringBuffer(str);
        if (stringBuffer.toString().indexOf(WVUtils.URL_DATA_CHAR) == -1) {
            stringBuffer.append(WVUtils.URL_DATA_CHAR);
        }
        int iIndexOf = stringBuffer.toString().indexOf(str2);
        int iIndexOf2 = stringBuffer.toString().indexOf(WVUtils.URL_DATA_CHAR);
        if (iIndexOf == -1 || iIndexOf < iIndexOf2) {
            if (!stringBuffer.toString().endsWith(WVUtils.URL_DATA_CHAR) && !stringBuffer.toString().endsWith(ContainerUtils.FIELD_DELIMITER)) {
                stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
            }
            stringBuffer.append(str2);
            stringBuffer.append("=");
            stringBuffer.append(str3);
        } else if (z12) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(str2);
            stringBuffer2.append("=");
            stringBuffer2.append(str3);
            String strSubstring = stringBuffer.substring(iIndexOf);
            int iIndexOf3 = strSubstring.indexOf(ContainerUtils.FIELD_DELIMITER);
            stringBuffer.replace(iIndexOf, (iIndexOf3 == -1 ? strSubstring.length() : strSubstring.substring(0, iIndexOf3).length()) + iIndexOf, stringBuffer2.toString());
        }
        return stringBuffer.toString();
    }

    public static String d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "432947187")) {
            return (String) iSurgeon.surgeon$dispatch("432947187", new Object[]{str});
        }
        return str.contains(WVUtils.URL_DATA_CHAR) ? str.substring(0, str.indexOf(WVUtils.URL_DATA_CHAR)) : str;
    }
}
