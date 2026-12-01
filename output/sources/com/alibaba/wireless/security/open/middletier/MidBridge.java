package com.alibaba.wireless.security.open.middletier;

import com.alibaba.wireless.security.framework.IRouterComponent;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class MidBridge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static IRouterComponent f15165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile int f15166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile int f15167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile int f15168d;

    private static Object a(int i12, String str, int i13, Object obj) {
        try {
            return f15165a.doCommand(13204, Integer.valueOf(i12), str, Integer.valueOf(i13), obj);
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    public static HashMap<String, Object> adf0mn(HashMap<String, Object> map) {
        try {
            return (HashMap) f15165a.doCommand(71801, map);
        } catch (Exception e12) {
            HashMap<String, Object> map2 = new HashMap<>();
            map2.put("e", 1);
            if (e12 instanceof SecException) {
                map2.put("ec", Integer.valueOf(((SecException) e12).getErrorCode()));
            }
            return map2;
        }
    }

    public static int getAndroid14Switch() {
        return f15167c;
    }

    public static int getFcdfcSwitch() {
        return f15168d;
    }

    public static int getWvmlfcdmSwitch() {
        return f15166b;
    }

    public static void init(ISecurityGuardPlugin iSecurityGuardPlugin) {
        Object objA;
        Object objA2;
        f15165a = iSecurityGuardPlugin.getRouter();
        Object objA3 = null;
        try {
            objA = a(0, "wvmlfcdm", 0, 1);
            try {
                objA2 = a(0, "atsk14", 0, 1);
                try {
                    objA3 = a(0, "fcdfc", 0, 1);
                } catch (Exception e12) {
                    e = e12;
                    e.printStackTrace();
                }
            } catch (Exception e13) {
                e = e13;
                objA2 = null;
            }
        } catch (Exception e14) {
            e = e14;
            objA = null;
            objA2 = null;
        }
        if (objA instanceof Integer) {
            f15166b = ((Integer) objA).intValue();
        }
        if (objA2 instanceof Integer) {
            f15167c = ((Integer) objA2).intValue();
        }
        if (objA3 instanceof Integer) {
            f15168d = ((Integer) objA3).intValue();
        }
    }

    public static int kwdaol(String str, long j12, boolean z12, String str2) {
        try {
            return ((Integer) f15165a.doCommand(71803, str, Long.valueOf(j12), Boolean.valueOf(z12), str2)).intValue();
        } catch (Exception e12) {
            e12.printStackTrace();
            return 0;
        }
    }
}
