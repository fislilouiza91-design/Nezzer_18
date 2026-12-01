package com.iap.ac.android.common.utils;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.taobao.windvane.extra.uc.m;
import androidx.annotation.NonNull;
import androidx.appcompat.app.p;
import androidx.appcompat.view.menu.c;
import com.iap.ac.android.common.log.ACLog;
import com.taobao.ju.track.impl.TrackImpl;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class NetworkUtils {
    public static final int NETWORK_TYPE_2G = 1;
    public static final String NETWORK_TYPE_2G_STR = "2g";
    public static final int NETWORK_TYPE_3G = 2;
    public static final String NETWORK_TYPE_3G_STR = "3g";
    public static final int NETWORK_TYPE_4G = 4;
    public static final String NETWORK_TYPE_4G_STR = "4g";
    public static final int NETWORK_TYPE_EHRPD = 14;
    public static final int NETWORK_TYPE_HSPAP = 15;
    public static final int NETWORK_TYPE_INVALID = 0;
    public static final int NETWORK_TYPE_LTE = 13;
    public static final int NETWORK_TYPE_OFFLINE = 0;
    public static final String NETWORK_TYPE_OFFLINE_STR = "offline";
    public static final int NETWORK_TYPE_UNKOWN = -1;
    public static final String NETWORK_TYPE_UNKOWN_PREFIX_STR = "android-";
    public static final String NETWORK_TYPE_UNKOWN_STR = "unknown";
    public static final int NETWORK_TYPE_WIFI = 3;
    public static final String NETWORK_TYPE_WIFI_STR = "wifi";
    private static final String TAG = "NetworkUtils";
    private static final Set<NetworkStateListener> mNetworkStateListeners = new LinkedHashSet();
    private static int mCurrentNetworkType = 0;
    private static final BroadcastReceiver mNetworkBroadcastReceiver = new BroadcastReceiver() { // from class: com.iap.ac.android.common.utils.NetworkUtils.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int i12 = NetworkUtils.mCurrentNetworkType;
            int unused = NetworkUtils.mCurrentNetworkType = NetworkUtils.getNetworkType(context);
            ACLog.i(NetworkUtils.TAG, m.a("NetworkUtils onReceive! network changed: ", NetworkUtils.getNetworkTypeDesc(i12), " -> ", NetworkUtils.getNetworkTypeDesc(NetworkUtils.mCurrentNetworkType), TrackImpl.PARAM_INTERNAL_SPM_SPLIT));
            if (i12 == NetworkUtils.mCurrentNetworkType) {
                ACLog.i(NetworkUtils.TAG, "Network type not changed, will not notify listeners");
                return;
            }
            synchronized (NetworkUtils.mNetworkStateListeners) {
                try {
                    for (NetworkStateListener networkStateListener : NetworkUtils.mNetworkStateListeners) {
                        if (networkStateListener != null) {
                            networkStateListener.onNetworkChanged(i12, NetworkUtils.mCurrentNetworkType);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    };

    public interface NetworkStateListener {
        void onNetworkChanged(int i12, int i13);
    }

    public static abstract class NetworkSwitchListener implements NetworkStateListener {
        public abstract void onInvalid2Mobile();

        public abstract void onInvalid2Wifi();

        public abstract void onMobile2Invalid();

        public abstract void onMobile2Wifi();

        @Override // com.iap.ac.android.common.utils.NetworkUtils.NetworkStateListener
        public final void onNetworkChanged(int i12, int i13) {
            if (i12 == 0) {
                if (NetworkUtils.isMobileNetwork(i13)) {
                    onInvalid2Mobile();
                    return;
                } else {
                    if (NetworkUtils.isWiFiMobileNetwork(i13)) {
                        onInvalid2Wifi();
                        return;
                    }
                    return;
                }
            }
            if (NetworkUtils.isMobileNetwork(i12)) {
                if (i13 == 0) {
                    onMobile2Invalid();
                    return;
                } else {
                    if (NetworkUtils.isWiFiMobileNetwork(i13)) {
                        onMobile2Wifi();
                        return;
                    }
                    return;
                }
            }
            if (NetworkUtils.isWiFiMobileNetwork(i12)) {
                if (i13 == 0) {
                    onWifi2Invalid();
                } else if (NetworkUtils.isMobileNetwork(i13)) {
                    onWifi2Mobile();
                }
            }
        }

        public abstract void onWifi2Invalid();

        public abstract void onWifi2Mobile();
    }

    private NetworkUtils() {
    }

    public static void addNetworkStateListener(@NonNull Context context, @NonNull NetworkStateListener networkStateListener) {
        Set<NetworkStateListener> set = mNetworkStateListeners;
        synchronized (set) {
            try {
                if (set.isEmpty()) {
                    initializeNetworkStateListener(context);
                }
                set.add(networkStateListener);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static NetworkInfo getActiveNetworkInfo(Context context) {
        return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
    }

    public static int getMobileNetworkClass(int i12) {
        switch (i12) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return 1;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return 2;
            case 13:
                return 4;
            default:
                return 0;
        }
    }

    public static int getMobileNetworkClassWithUnknown(int i12) {
        int mobileNetworkClass = getMobileNetworkClass(i12);
        return mobileNetworkClass == 0 ? i12 : mobileNetworkClass;
    }

    public static int getNetType(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return -1;
        }
        return activeNetworkInfo.getType();
    }

    public static int getNetworkType(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return 0;
        }
        int type = activeNetworkInfo.getType();
        if (type == 1) {
            return 3;
        }
        if (type == 0) {
            return getMobileNetworkClass(activeNetworkInfo);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public static String getNetworkTypeDesc(int i12) {
        if (isMobileNetwork(i12)) {
            return "Mobile (2G/3G/4G/...)";
        }
        return isWiFiMobileNetwork(i12) ? "WiFi" : "Invalid";
    }

    public static int getNetworkTypeInt(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return -1;
        }
        if (!activeNetworkInfo.isConnected()) {
            return 0;
        }
        int type = activeNetworkInfo.getType();
        if (type == 1) {
            return 3;
        }
        if (type == 0) {
            return getMobileNetworkClassWithUnknown(activeNetworkInfo.getSubtype());
        }
        return -1;
    }

    public static String getNetworkTypeString(Context context) {
        int networkTypeInt = getNetworkTypeInt(context);
        if (networkTypeInt == -1) {
            return "unknown";
        }
        if (networkTypeInt == 0) {
            return NETWORK_TYPE_OFFLINE_STR;
        }
        if (networkTypeInt == 1) {
            return "2g";
        }
        if (networkTypeInt == 2) {
            return "3g";
        }
        if (networkTypeInt != 3) {
            return networkTypeInt != 4 ? c.a(networkTypeInt, NETWORK_TYPE_UNKOWN_PREFIX_STR) : "4g";
        }
        return "wifi";
    }

    private static void initializeNetworkStateListener(@NonNull Context context) {
        mCurrentNetworkType = getNetworkType(context);
        context.registerReceiver(mNetworkBroadcastReceiver, p.a("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    public static boolean is2GMobileNetwork(Context context) {
        return context != null && getNetworkType(context) == 1;
    }

    public static boolean is3GMobileNetwork(Context context) {
        return context != null && getNetworkType(context) == 2;
    }

    public static boolean is4GMobileNetwork(NetworkInfo networkInfo) {
        return networkInfo != null && getMobileNetworkClass(networkInfo) == 4;
    }

    public static boolean isMobileNetwork(int i12) {
        return i12 == 1 || i12 == 2 || i12 == 4;
    }

    public static boolean isNetworkAvailable(Context context) {
        try {
            NetworkInfo[] allNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getAllNetworkInfo();
            if (allNetworkInfo == null) {
                ACLog.d(TAG, "can not get network info");
                return false;
            }
            for (NetworkInfo networkInfo : allNetworkInfo) {
                if (networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnectedOrConnecting()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e12) {
            ACLog.e(TAG, "", e12);
            return false;
        }
    }

    public static boolean isWiFiMobileNetwork(int i12) {
        return i12 == 3;
    }

    public static void removeNetworkStateListener(@NonNull Context context, @NonNull NetworkStateListener networkStateListener) {
        Set<NetworkStateListener> set = mNetworkStateListeners;
        synchronized (set) {
            try {
                if (set.isEmpty()) {
                    return;
                }
                set.remove(networkStateListener);
                if (set.isEmpty()) {
                    ACLog.d(TAG, "Network listeners is empty. will unregister receiver!");
                    try {
                        context.unregisterReceiver(mNetworkBroadcastReceiver);
                    } catch (Throwable th2) {
                        ACLog.e(TAG, "removeNetworkStateListener error: " + th2.getMessage());
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @TargetApi(3)
    public static int getMobileNetworkClass(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return 0;
        }
        return getMobileNetworkClass(networkInfo.getSubtype());
    }

    public static boolean is3GMobileNetwork(NetworkInfo networkInfo) {
        return networkInfo != null && getMobileNetworkClass(networkInfo) == 2;
    }

    public static boolean is4GMobileNetwork(Context context) {
        return context != null && getNetworkType(context) == 4;
    }

    public static boolean isWiFiMobileNetwork(Context context) {
        return context != null && getNetworkType(context) == 3;
    }
}
