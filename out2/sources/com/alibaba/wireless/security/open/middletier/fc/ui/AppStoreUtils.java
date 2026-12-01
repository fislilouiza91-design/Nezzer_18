package com.alibaba.wireless.security.open.middletier.fc.ui;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.aliexpress.android.aeflash.safemode.SafemodeActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AppStoreUtils {
    /* JADX WARN: Multi-variable type inference failed */
    public static HashMap<String, String> getInstalledMarketPackageName(Context context) {
        CharSequence charSequenceLoadLabel;
        CharSequence charSequence;
        HashMap<String, String> map = new HashMap<>();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setData(Uri.parse(SafemodeActivity.APP_STORE_PREFIX));
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities != null && listQueryIntentActivities.size() != 0) {
            int size = listQueryIntentActivities.size();
            for (int i = 0; i < size; i++) {
                try {
                    ActivityInfo activityInfo = listQueryIntentActivities.get(i).activityInfo;
                    String str = activityInfo.packageName;
                    try {
                        charSequenceLoadLabel = activityInfo.loadLabel(context.getPackageManager());
                        try {
                            context.getResources().getString(context.getPackageManager().getPackageInfo(str, 0).applicationInfo.labelRes);
                            charSequence = str;
                        } catch (Exception unused) {
                            charSequence = str;
                        }
                    } catch (Exception unused2) {
                        charSequenceLoadLabel = InitSecurityBridge.BLANK_STRING;
                        charSequence = str;
                    }
                } catch (Exception unused3) {
                    charSequenceLoadLabel = InitSecurityBridge.BLANK_STRING;
                    charSequence = charSequenceLoadLabel;
                }
                if (!TextUtils.isEmpty(charSequence)) {
                    map.put(charSequenceLoadLabel.toString(), charSequence);
                }
            }
        }
        return map;
    }

    public static boolean toMarket(Context context, String str, String str2) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(SafemodeActivity.APP_STORE_PREFIX + str));
        intent.addFlags(268435456);
        if (str2 != null) {
            intent.setPackage(str2);
        }
        try {
            context.startActivity(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
