package com.taobao.android.tcrash.utils;

import android.content.Context;
import com.ahe.jscore.sdk.render.common.Constants;
import com.taobao.android.tcrash.log.Logger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Utils {
    public static long getContextFirstInstallTime(Context context) {
        if (context == null) {
            return -1L;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
        } catch (Exception unused) {
            Logger.d("get context first install time failure", new Object[0]);
            return -1L;
        }
    }

    public static long getContextLastUpdateTime(Context context) {
        if (context == null) {
            return -1L;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
        } catch (Exception unused) {
            Logger.d("get context last update time failure", new Object[0]);
            return -1L;
        }
    }

    public static String getMTLString(Context context, String str) {
        int identifier;
        if (context == null) {
            return null;
        }
        try {
            identifier = context.getResources().getIdentifier(str, Constants.DefType.DEF_TYPE_STRING, context.getPackageName());
        } catch (Exception unused) {
            identifier = 0;
        }
        if (identifier != 0) {
            return context.getString(identifier);
        }
        return null;
    }
}
