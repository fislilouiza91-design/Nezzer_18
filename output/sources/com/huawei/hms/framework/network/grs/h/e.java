package com.huawei.hms.framework.network.grs.h;

import com.huawei.hms.framework.common.Logger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f47171a = "e";

    public static boolean a(Long l12) {
        if (l12 == null) {
            Logger.v(f47171a, "Method isTimeExpire input param expireTime is null.");
            return true;
        }
        try {
            if (l12.longValue() - System.currentTimeMillis() >= 0) {
                Logger.i(f47171a, "isSpExpire false.");
                return false;
            }
            Logger.i(f47171a, "isSpExpire true.");
            return true;
        } catch (NumberFormatException unused) {
            Logger.v(f47171a, "isSpExpire spValue NumberFormatException.");
        }
    }

    public static boolean a(Long l12, long j12) {
        if (l12 == null) {
            Logger.v(f47171a, "Method isTimeWillExpire input param expireTime is null.");
            return true;
        }
        try {
            if (l12.longValue() - (System.currentTimeMillis() + j12) >= 0) {
                Logger.v(f47171a, "isSpExpire false.");
                return false;
            }
        } catch (NumberFormatException unused) {
            Logger.v(f47171a, "isSpExpire spValue NumberFormatException.");
        }
        return true;
    }
}
