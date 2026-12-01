package com.taobao.accs.antibrush;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import anet.channel.session.h;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.client.GlobalConfig;
import com.taobao.accs.utl.ALog;
import com.taobao.analysis.StageType;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CookieMgr {
    public static final String KEY_SEC = "sec";
    public static final String TAG = "CookieMgr";
    private static volatile boolean isSetup = false;
    public static CookieManager webkitCookMgr;

    private static boolean checkSetup() {
        Context context;
        if (!isSetup && (context = GlobalClientInfo.mContext) != null) {
            setup(context);
        }
        return isSetup;
    }

    public static synchronized String getCookieSec(String str) {
        String str2 = null;
        if (!checkSetup()) {
            ALog.e(TAG, "cookieMgr not setup", new Object[0]);
            return null;
        }
        try {
            str2 = parse(webkitCookMgr.getCookie(str));
        } catch (Throwable th) {
            ALog.e(TAG, "get cookie failed. url=" + str, th, new Object[0]);
        }
        return str2;
    }

    public static String parse(String str) {
        String strStripOffSurroundingQuote = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, ";");
        do {
            try {
                String strNextToken = stringTokenizer.nextToken();
                int iIndexOf = strNextToken.indexOf(61);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Invalid cookie name-value pair");
                }
                String strTrim = strNextToken.substring(0, iIndexOf).trim();
                String strTrim2 = strNextToken.substring(iIndexOf + 1).trim();
                if (KEY_SEC.equals(strTrim)) {
                    strStripOffSurroundingQuote = stripOffSurroundingQuote(strTrim2);
                }
            } catch (Throwable th) {
                ALog.e(TAG, StageType.PARSE, th, new Object[0]);
                return strStripOffSurroundingQuote;
            }
        } while (stringTokenizer.hasMoreTokens());
        return strStripOffSurroundingQuote;
    }

    public static synchronized void setup(Context context) {
        try {
            if (!GlobalConfig.enableCookie) {
                ALog.i(TAG, "disable cookie", new Object[0]);
            } else {
                if (isSetup) {
                    return;
                }
                CookieManager cookieManager = CookieManager.getInstance();
                webkitCookMgr = cookieManager;
                cookieManager.setAcceptCookie(true);
                isSetup = true;
            }
        } catch (Throwable th) {
            ALog.e(TAG, "setup", th, new Object[0]);
        }
    }

    private static String stripOffSurroundingQuote(String str) {
        if (str == null || str.length() <= 2 || str.charAt(0) != '\"' || str.charAt(str.length() - 1) != '\"') {
            return (str == null || str.length() <= 2 || str.charAt(0) != '\'' || str.charAt(str.length() - 1) != '\'') ? str : h.b(1, 1, str);
        }
        return h.b(1, 1, str);
    }
}
