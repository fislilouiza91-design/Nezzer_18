package com.alibaba.wireless.security.open.middletier;

import com.alibaba.wireless.security.framework.IRouterComponent;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class MidBridge {
    private static IRouterComponent a;
    private static volatile int b;
    private static volatile int c;
    private static volatile int d;

    private static Object a(int i, String str, int i2, Object obj) {
        try {
            return a.doCommand(13204, Integer.valueOf(i), str, Integer.valueOf(i2), obj);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static HashMap<String, Object> adf0mn(HashMap<String, Object> map) {
        try {
            return (HashMap) a.doCommand(71801, map);
        } catch (Exception e) {
            HashMap<String, Object> map2 = new HashMap<>();
            map2.put("e", 1);
            if (e instanceof SecException) {
                map2.put("ec", Integer.valueOf(((SecException) e).getErrorCode()));
            }
            return map2;
        }
    }

    public static int getAndroid14Switch() {
        return c;
    }

    public static int getFcdfcSwitch() {
        return d;
    }

    public static int getWvmlfcdmSwitch() {
        return b;
    }

    public static void init(ISecurityGuardPlugin iSecurityGuardPlugin) {
        Object objA;
        Object objA2;
        a = iSecurityGuardPlugin.getRouter();
        Object objA3 = null;
        try {
            objA = a(0, "wvmlfcdm", 0, 1);
            try {
                objA2 = a(0, "atsk14", 0, 1);
                try {
                    objA3 = a(0, "fcdfc", 0, 1);
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                }
            } catch (Exception e2) {
                e = e2;
                objA2 = null;
            }
        } catch (Exception e3) {
            e = e3;
            objA = null;
            objA2 = null;
        }
        if (objA instanceof Integer) {
            b = ((Integer) objA).intValue();
        }
        if (objA2 instanceof Integer) {
            c = ((Integer) objA2).intValue();
        }
        if (objA3 instanceof Integer) {
            d = ((Integer) objA3).intValue();
        }
    }

    public static int kwdaol(String str, long j, boolean z, String str2) {
        try {
            return ((Integer) a.doCommand(71803, str, Long.valueOf(j), Boolean.valueOf(z), str2)).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}
