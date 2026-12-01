package com.taobao.av.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class NetWorkUtil {
    public static String GetNetworkType(Context context) {
        NetworkInfo[] allNetworkInfo;
        NetworkInfo.State state;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return null;
        }
        try {
            allNetworkInfo = connectivityManager.getAllNetworkInfo();
        } catch (Exception unused) {
            allNetworkInfo = null;
        }
        if (allNetworkInfo == null) {
            return null;
        }
        for (int i12 = 0; i12 < allNetworkInfo.length; i12++) {
            NetworkInfo networkInfo = allNetworkInfo[i12];
            if (networkInfo != null && ((state = networkInfo.getState()) == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING)) {
                return allNetworkInfo[i12].getTypeName() + " " + allNetworkInfo[i12].getSubtypeName() + allNetworkInfo[i12].getExtraInfo();
            }
        }
        return null;
    }

    public static boolean isNetworkAvailable(Context context) {
        return GetNetworkType(context) != null;
    }

    public static boolean isWiFiActive(Context context) {
        NetworkInfo[] allNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager != null && (allNetworkInfo = connectivityManager.getAllNetworkInfo()) != null) {
            for (int i12 = 0; i12 < allNetworkInfo.length; i12++) {
                if (allNetworkInfo[i12].getTypeName().equals("WIFI") && allNetworkInfo[i12].isConnected()) {
                    return true;
                }
            }
        }
        return false;
    }
}
