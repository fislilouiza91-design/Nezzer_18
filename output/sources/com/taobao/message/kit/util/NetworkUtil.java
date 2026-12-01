package com.taobao.message.kit.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class NetworkUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int CHINA_MOBILE = 1;
    public static final int CHINA_TELECOM = 3;
    public static final int CHINA_UNICOM = 2;
    public static final String CONN_TYPE_GPRS = "gprs";
    public static final String CONN_TYPE_NONE = "none";
    public static final String CONN_TYPE_WIFI = "wifi";
    public static final int SIM_NO = -1;
    public static final int SIM_OK = 0;
    public static final int SIM_UNKNOW = -2;
    private static final String TAG = "Network";
    private static BroadcastReceiver connChangerRvr = null;
    public static boolean proxy = false;

    public static String getNetConnType(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "452237785")) {
            return (String) iSurgeon.surgeon$dispatch("452237785", new Object[]{context});
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                MessageLog.w("Network", "can not get Context.CONNECTIVITY_SERVICE");
                return "none";
            }
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
            if (networkInfo == null) {
                MessageLog.w("Network", "can not get ConnectivityManager.TYPE_WIFI");
            } else if (NetworkInfo.State.CONNECTED == networkInfo.getState()) {
                return "wifi";
            }
            NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(0);
            if (networkInfo2 == null) {
                MessageLog.w("Network", "can not get ConnectivityManager.TYPE_MOBILE");
            } else if (NetworkInfo.State.CONNECTED == networkInfo2.getState()) {
                return CONN_TYPE_GPRS;
            }
            return "none";
        } catch (Exception unused) {
        }
    }

    public static String getNetworkType(Context context) {
        NetworkInfo[] allNetworkInfo;
        NetworkInfo.State state;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "68168884")) {
            return (String) iSurgeon.surgeon$dispatch("68168884", new Object[]{context});
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return null;
        }
        try {
            allNetworkInfo = connectivityManager.getAllNetworkInfo();
        } catch (Exception e12) {
            MessageLog.e("Network", e12.getMessage());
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
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2012075101")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2012075101", new Object[]{context})).booleanValue();
        }
        return getNetworkType(context) != null;
    }
}
