package com.taobao.analysis.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Process;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.status.b;
import com.taobao.ju.track.param.BaseParamBuilder;
import u3.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class NetAnalyUtils {
    public static final int NET_TYPE_2G = 2;
    public static final int NET_TYPE_3G = 3;
    public static final int NET_TYPE_4G = 4;
    public static final int NET_TYPE_5G = 5;
    public static final int NET_TYPE_UNKNOWN = 0;
    public static final int NET_TYPE_WIFI = 1;
    public static volatile Context context = null;
    public static int curNetType = 0;
    public static boolean isLogger = false;

    @TargetApi(3)
    public static void checkNetworkStatus() {
        if (context == null) {
            return;
        }
        try {
            curNetType = parseNetworkStatus();
        } catch (Exception unused) {
        }
    }

    public static String convertUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.startsWith(WVUtils.URL_SEPARATOR)) {
            str = "http:".concat(str);
        }
        try {
            int iIndexOf = str.indexOf(WVUtils.URL_DATA_CHAR);
            if (iIndexOf != -1) {
                return str.substring(0, iIndexOf);
            }
            int iIndexOf2 = str.indexOf("#");
            return iIndexOf2 != -1 ? str.substring(0, iIndexOf2) : str;
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean isMainProcess() {
        try {
            String strC = s.c(context);
            String strE = s.e(context, Process.myPid());
            if (TextUtils.isEmpty(strC) || TextUtils.isEmpty(strE)) {
                return true;
            }
            return strE.equalsIgnoreCase(strC);
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    private static int parseNetworkStatus() {
        byte b12 = 1;
        boolean z12 = NetworkStatusHelper.f4507a;
        NetworkStatusHelper.NetworkStatus networkStatus = b.f4513c;
        if (networkStatus.isWifi()) {
            return 1;
        }
        if (networkStatus.isMobile()) {
            String type = networkStatus.getType();
            type.getClass();
            switch (type.hashCode()) {
                case 1621:
                    if (!type.equals("2G")) {
                        b12 = -1;
                    } else {
                        b12 = 0;
                    }
                    break;
                case 1652:
                    if (!type.equals("3G")) {
                        b12 = -1;
                    }
                    break;
                case 1683:
                    if (!type.equals("4G")) {
                        b12 = -1;
                    } else {
                        b12 = 2;
                    }
                    break;
                case 1714:
                    if (!type.equals("5G")) {
                        b12 = -1;
                    } else {
                        b12 = 3;
                    }
                    break;
                default:
                    b12 = -1;
                    break;
            }
            switch (b12) {
                case 0:
                    return 2;
                case 1:
                    return 3;
                case 2:
                    return 4;
                case 3:
                    return 5;
            }
        }
        return 0;
    }

    public static String[] splitRefer(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.split(BaseParamBuilder.DIVIDER);
    }
}
