package com.alibaba.wireless.security.open.middletier.fc.ui;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.support.api.entity.common.CommonConstant;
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
        intent.setAction(CommonConstant.ACTION.HWID_SCHEME_URL);
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setData(Uri.parse("market://details?id="));
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities != null && listQueryIntentActivities.size() != 0) {
            int size = listQueryIntentActivities.size();
            for (int i12 = 0; i12 < size; i12++) {
                try {
                    ActivityInfo activityInfo = listQueryIntentActivities.get(i12).activityInfo;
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
                        charSequenceLoadLabel = "";
                        charSequence = str;
                    }
                } catch (Exception unused3) {
                    charSequenceLoadLabel = "";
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
        Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse("market://details?id=" + str));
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
