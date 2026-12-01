package com.taobao.android.tcrash.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.taobao.android.tcrash.log.Logger;
import com.taobao.aranger.constant.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class RuntimeUtils {

    /* JADX INFO: renamed from: kv, reason: collision with root package name */
    private static final Map<String, String> f48931kv = new HashMap();

    public interface Computer {
        String apply();
    }

    public static String appVersion(final Context context) {
        return computeIfNotExist("appVersion", new Computer() { // from class: com.taobao.android.tcrash.utils.b
            @Override // com.taobao.android.tcrash.utils.RuntimeUtils.Computer
            public final String apply() {
                return RuntimeUtils.lambda$appVersion$0(context);
            }
        });
    }

    private static String computeIfNotExist(String str, Computer computer) {
        Map<String, String> map = f48931kv;
        String str2 = map.get(str);
        if (str2 != null) {
            return str2;
        }
        String strApply = computer.apply();
        map.put(str, strApply);
        return strApply;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$appVersion$0(Context context) {
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            return !TextUtils.isEmpty(str) ? str : "0.0.1";
        } catch (Exception e12) {
            Logger.printThrowable(e12);
            return "0.0.1";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$processName$1(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        try {
            int iMyPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                return "unknown";
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return "unknown";
        } catch (Exception e12) {
            Logger.printThrowable(e12);
            return "unknown";
        }
    }

    public static String processName(final Context context) {
        return computeIfNotExist(Constants.PARAM_PROCESS_NAME, new Computer() { // from class: com.taobao.android.tcrash.utils.a
            @Override // com.taobao.android.tcrash.utils.RuntimeUtils.Computer
            public final String apply() {
                return RuntimeUtils.lambda$processName$1(context);
            }
        });
    }
}
