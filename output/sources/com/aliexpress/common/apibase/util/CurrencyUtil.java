package com.aliexpress.common.apibase.util;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.huawei.hms.framework.common.ContainerUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CurrencyUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static CurrencyInterface mCurrencyManager;

    public interface CurrencyInterface {
        String getAppCurrencyCode();
    }

    public static String getAppCurrencyCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "552405645")) {
            return (String) iSurgeon.surgeon$dispatch("552405645", new Object[0]);
        }
        CurrencyInterface currencyInterface = mCurrencyManager;
        return currencyInterface != null ? currencyInterface.getAppCurrencyCode() : "USD";
    }

    public static String getHtmlUrlForCurrency(String str) {
        String strSubstring;
        String host;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-955019372")) {
            return (String) iSurgeon.surgeon$dispatch("-955019372", new Object[]{str});
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (!x.e(str)) {
            Uri uri = Uri.parse(str);
            if (uri != null && (host = uri.getHost()) != null && ("gw.api.alibaba.com".equals(host) || "intl.alipay.com".equals(host) || "iopen.alipay.com".equals(host) || "ilogin.alipay.com".equals(host) || "global-qk.alipay.com".equals(host))) {
                return str;
            }
            int iIndexOf = str.indexOf("#");
            if (iIndexOf > 0) {
                strSubstring = str.substring(iIndexOf);
                str = str.substring(0, iIndexOf);
            } else {
                strSubstring = "";
            }
            stringBuffer.append(str);
            if (stringBuffer.indexOf("_currency=") == -1 || stringBuffer.indexOf("_lang=") == -1 || stringBuffer.indexOf("fromApp") == -1) {
                if (str.indexOf(WVUtils.URL_DATA_CHAR) == -1) {
                    stringBuffer.append(WVUtils.URL_DATA_CHAR);
                } else if (!stringBuffer.toString().endsWith(ContainerUtils.FIELD_DELIMITER)) {
                    stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
                }
                if (stringBuffer.indexOf("_currency=") == -1) {
                    stringBuffer.append("_currency=");
                    stringBuffer.append(getAppCurrencyCode());
                }
                if (stringBuffer.indexOf("_lang=") == -1) {
                    if (!stringBuffer.toString().endsWith(ContainerUtils.FIELD_DELIMITER)) {
                        stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
                    }
                    stringBuffer.append("_lang=");
                    stringBuffer.append(LanguageUtil.getAppLanguage());
                }
                if (stringBuffer.indexOf("fromApp=true") == -1) {
                    if (!stringBuffer.toString().endsWith(ContainerUtils.FIELD_DELIMITER)) {
                        stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
                    }
                    stringBuffer.append("fromApp=true");
                }
            }
            stringBuffer.append(strSubstring);
        }
        l.e("HtmlUrl", stringBuffer.toString(), new Object[0]);
        return stringBuffer.toString();
    }

    public static void setAppCurrencyManager(CurrencyInterface currencyInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1115768037")) {
            iSurgeon.surgeon$dispatch("1115768037", new Object[]{currencyInterface});
        } else {
            mCurrencyManager = currencyInterface;
        }
    }

    public static String getAppCurrencyCode(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "834400395") ? (String) iSurgeon.surgeon$dispatch("834400395", new Object[]{context}) : getAppCurrencyCode();
    }
}
