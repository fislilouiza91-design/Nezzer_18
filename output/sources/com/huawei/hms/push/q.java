package com.huawei.hms.push;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.huawei.hms.support.log.HMSLog;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class q {
    public static int a(Context context, String str, String str2) {
        try {
            int identifier = context.getResources().getIdentifier(str2, str, context.getPackageName());
            if (identifier != 0) {
                return identifier;
            }
            Field field = Class.forName(context.getPackageName() + ".R$" + str).getField(str2);
            int i12 = Integer.parseInt(field.get(field.getName()).toString());
            if (i12 != 0) {
                return i12;
            }
            HMSLog.i("ResourceLoader", "Error-resourceType=" + str + "--resourceName=" + str2 + "--resourceId =" + i12);
            return i12;
        } catch (ClassNotFoundException e12) {
            HMSLog.e("ResourceLoader", com.facebook.m.c("!!!! ResourceLoader: ClassNotFoundException-resourceType=", str, "--resourceName=", str2), e12);
            return 0;
        } catch (IllegalAccessException e13) {
            HMSLog.e("ResourceLoader", com.facebook.m.c("!!!! ResourceLoader: IllegalAccessException-resourceType=", str, "--resourceName=", str2), e13);
            return 0;
        } catch (NoSuchFieldException e14) {
            HMSLog.e("ResourceLoader", com.facebook.m.c("!!!! ResourceLoader: NoSuchFieldException-resourceType=", str, "--resourceName=", str2), e14);
            return 0;
        } catch (NumberFormatException e15) {
            HMSLog.e("ResourceLoader", com.facebook.m.c("!!!! ResourceLoader: NumberFormatException-resourceType=", str, "--resourceName=", str2), e15);
            return 0;
        } catch (IllegalArgumentException e16) {
            HMSLog.e("ResourceLoader", com.facebook.m.c("!!!! ResourceLoader: IllegalArgumentException-resourceType=", str, "--resourceName=", str2), e16);
            return 0;
        }
    }

    public static int a(Context context, String str) {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                return 0;
            }
            return bundle.getInt(str);
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.w("ResourceLoader", "load meta data resource failed.");
            return 0;
        }
    }
}
