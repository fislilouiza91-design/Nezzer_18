package com.alibaba.aliexpress.featuremanager;

import android.content.res.AssetManager;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class x {
    public static String a(AssetManager assetManager, String str) {
        StringBuilder sb2 = new StringBuilder();
        for (Object obj : (Object[]) u.d(assetManager).c("getApkAssets", new Object[0]).f9806a) {
            if (obj != null) {
                String str2 = (String) u.d(obj).c("getAssetPath", new Object[0]).f9806a;
                if (!TextUtils.isEmpty(str2) && str2.contains(str)) {
                    System.out.println("ReflectAssetsUtil, getAssetPaths, path: ".concat(str2));
                    sb2.append(str2);
                    sb2.append(" ");
                }
            }
        }
        return sb2.toString();
    }

    public static String b(AssetManager assetManager, String str) {
        StringBuilder sb2 = new StringBuilder();
        u uVarD = u.d(assetManager);
        int iIntValue = ((Integer) uVarD.c("getStringBlockCount", new Object[0]).f9806a).intValue();
        int i12 = 0;
        while (i12 < iIntValue) {
            i12++;
            String str2 = (String) uVarD.c("getCookieName", Integer.valueOf(i12)).f9806a;
            if (!TextUtils.isEmpty(str2) && str2.contains(str)) {
                System.out.println("ReflectAssetsUtil, getCookieNames, path: ".concat(str2));
                sb2.append(str2);
                sb2.append(" ");
            }
        }
        return sb2.toString();
    }
}
