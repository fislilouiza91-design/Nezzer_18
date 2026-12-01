package com.ut.device;

import android.content.Context;
import com.ta.audid.Variables;
import com.ta.utdid2.device.AppUtdid;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTDevice {
    @Deprecated
    public static String getAid(String str, String str2, Context context) {
        return "";
    }

    @Deprecated
    public static void getAidAsync(String str, String str2, Context context, AidCallback aidCallback) {
    }

    public static int getType() {
        return com.ta.utdid2.device.UTDevice.getType();
    }

    public static String getUtdid(Context context) {
        return com.ta.utdid2.device.UTDevice.getUtdid(context);
    }

    @Deprecated
    public static String getUtdidForUpdate(Context context) {
        return getUtdid(context);
    }

    @Deprecated
    public static void setAppChannel(String str) {
    }

    @Deprecated
    public static void setAppKey(String str) {
    }

    public static void setCollectDelayTime(long j12) {
        AppUtdid.setCollectDelayTime(j12);
    }

    @Deprecated
    public static void setDebug(boolean z12) {
        Variables.getInstance().setDebug(z12);
    }

    @Deprecated
    public static void setOldMode(Context context, boolean z12) {
    }
}
