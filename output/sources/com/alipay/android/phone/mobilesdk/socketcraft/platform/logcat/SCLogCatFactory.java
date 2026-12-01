package com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat;

import com.alipay.android.phone.mobilesdk.socketcraft.platform.PlatformUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SCLogCatFactory {
    private static SCLogCatInterface SOSCKT_CRAFT_LOG;

    public static SCLogCatInterface getSCLog() {
        SCLogCatInterface sCLogCatInterface = SOSCKT_CRAFT_LOG;
        if (sCLogCatInterface != null) {
            return sCLogCatInterface;
        }
        synchronized (SCLogCatFactory.class) {
            try {
                SCLogCatInterface sCLogCatInterface2 = SOSCKT_CRAFT_LOG;
                if (sCLogCatInterface2 != null) {
                    return sCLogCatInterface2;
                }
                if (!PlatformUtil.isAndroidPlatform()) {
                    SOSCKT_CRAFT_LOG = PlatformUtil.createJavaLogImpl();
                } else if (PlatformUtil.isAndroidMPaaSPlatform()) {
                    SOSCKT_CRAFT_LOG = PlatformUtil.createAndroidMPaaSLogImpl();
                } else {
                    SOSCKT_CRAFT_LOG = PlatformUtil.createAndroidLogImpl();
                }
                return SOSCKT_CRAFT_LOG;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void setLogImpl(SCLogCatInterface sCLogCatInterface) {
        SOSCKT_CRAFT_LOG = sCLogCatInterface;
    }
}
