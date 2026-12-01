package com.taobao.android.ultron.common.utils;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.embed.a;
import android.text.TextUtils;
import android.widget.Toast;
import com.alipay.android.phone.mobilesdk.socketcraft.api.DefaultWebSocketClient;
import com.taobao.android.AliLogInterface;
import com.taobao.android.AliLogServiceFetcher;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UnifyLog {
    public static final String KEY_USE_ANDROID_LOG = "useAndroidLog";
    public static String sDefaultBizName = "[new_ultron]";
    public static String sLogBizName = "[new_ultron]";
    private static AliLogInterface logInterface = AliLogServiceFetcher.getLogService();
    public static boolean sUseAndroidLogForTest = false;

    public interface OutputLogRunnable {
        void run(String str);
    }

    public static void d(String str, String... strArr) {
        if (sUseAndroidLogForTest) {
            getLog(str, strArr);
        }
        AliLogInterface aliLogInterface = logInterface;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logd(sLogBizName, getLog(str, strArr));
    }

    public static void e(String str, String... strArr) {
        if (sUseAndroidLogForTest) {
            printLog(getLog(str, strArr), new OutputLogRunnable() { // from class: com.taobao.android.ultron.common.utils.UnifyLog.1
                @Override // com.taobao.android.ultron.common.utils.UnifyLog.OutputLogRunnable
                public void run(String str2) {
                    String str3 = UnifyLog.sDefaultBizName;
                }
            });
        }
        if (logInterface == null) {
            return;
        }
        printLog(getLog(str, strArr), new OutputLogRunnable() { // from class: com.taobao.android.ultron.common.utils.UnifyLog.2
            @Override // com.taobao.android.ultron.common.utils.UnifyLog.OutputLogRunnable
            public void run(String str2) {
                UnifyLog.logInterface.loge(UnifyLog.sLogBizName, str2);
            }
        });
    }

    private static String getLog(String str, String... strArr) {
        if (strArr == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strArr.length; i++) {
            if (i == 0) {
                sb.append(str);
                sb.append(".");
                sb.append(strArr[i]);
                if (strArr.length > 1) {
                    sb.append(" |");
                }
            } else {
                sb.append(" ");
                sb.append(strArr[i]);
            }
        }
        return sb.toString();
    }

    public static void i(String str, String... strArr) {
        if (sUseAndroidLogForTest) {
            getLog(str, strArr);
        }
        AliLogInterface aliLogInterface = logInterface;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logi(sLogBizName, getLog(str, strArr));
    }

    private static void printLog(String str, OutputLogRunnable outputLogRunnable) {
        if (str == null) {
            return;
        }
        int i = 0;
        while (i < str.length()) {
            int length = str.length();
            int i2 = i + DefaultWebSocketClient.MIN_CONNECTION_TIMEOUT;
            String strSubstring = length <= i2 ? str.substring(i) : str.substring(i, i2);
            if (i != 0) {
                strSubstring = a.c("----- log split -----\n", strSubstring);
            }
            outputLogRunnable.run(strSubstring);
            i = i2;
        }
    }

    public static String processSwitch(Context context, Uri uri) {
        String queryParameter;
        if (context == null || uri == null || (queryParameter = uri.getQueryParameter(KEY_USE_ANDROID_LOG)) == null) {
            return null;
        }
        sUseAndroidLogForTest = Boolean.TRUE.toString().equals(queryParameter);
        String str = "开关状态: useAndroidLog is " + sUseAndroidLogForTest;
        Toast.makeText(context.getApplicationContext(), str, 0).show();
        return str;
    }

    public static void setBizName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.startsWith("[")) {
            str = str.replace("[", "");
        }
        if (str.endsWith("]")) {
            str = str.replace("]", "");
        }
        sLogBizName = android.taobao.windvane.jsbridge.a.a(new StringBuilder(), sDefaultBizName, "[", str, "]");
    }

    public static void w(String str, String... strArr) {
        if (sUseAndroidLogForTest) {
            getLog(str, strArr);
        }
        AliLogInterface aliLogInterface = logInterface;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logw(sLogBizName, getLog(str, strArr));
    }
}
