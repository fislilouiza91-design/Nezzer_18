package com.ahe.jscore.sdk.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AppUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String getAppName(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "117427826")) {
            return (String) iSurgeon.surgeon$dispatch("117427826", new Object[]{context});
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            String string = packageManager.getPackageInfo(context.getPackageName(), 0).applicationInfo.loadLabel(packageManager).toString();
            return !TextUtils.isEmpty(string) ? string : CodeInputView.EMPTY_TEXT;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public static int getAppVersionCode(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1394224293")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1394224293", new Object[]{context})).intValue();
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            if (packageInfo == null) {
                return -1;
            }
            return packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return -1;
        }
    }

    public static String getAppVersionName(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1857583706")) {
            return (String) iSurgeon.surgeon$dispatch("1857583706", new Object[]{context});
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return !TextUtils.isEmpty(packageInfo.versionName) ? packageInfo.versionName : CodeInputView.EMPTY_TEXT;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return CodeInputView.EMPTY_TEXT;
        }
    }
}
