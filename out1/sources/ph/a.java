package ph;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f15309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f15310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HashMap f15311c;

    public static String a(Context context) {
        String str = f15310b;
        if (str != null) {
            return str;
        }
        if (context == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        int iMyPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == iMyPid) {
                String str2 = runningAppProcessInfo.processName;
                f15310b = str2;
                return str2;
            }
        }
        return CodeInputView.EMPTY_TEXT;
    }

    public static Map<String, String> b(Context context) {
        HashMap map = f15311c;
        if (map != null) {
            e.f("AppInfoUtil", "getInfoForPreApk preInfoMap", map);
            return f15311c;
        }
        if (context == null) {
            e.i("AppInfoUtil", "getInfoForPreApk context is null");
            return null;
        }
        f15311c = new HashMap();
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("manufacture_config", 0);
            boolean z10 = sharedPreferences.getBoolean("preLoad", false);
            String string = sharedPreferences.getString("preLoad_VersionName", CodeInputView.EMPTY_TEXT);
            String string2 = sharedPreferences.getString("preLoad_Channel1", CodeInputView.EMPTY_TEXT);
            String string3 = sharedPreferences.getString("preLoad_Channel2", CodeInputView.EMPTY_TEXT);
            if (z10) {
                f15311c.put("preLoad", "true");
                f15311c.put("preLoad_VersionName", string);
                f15311c.put("preLoad_Channel1", string2);
                f15311c.put("preLoad_Channel2", string3);
            }
        } catch (Exception e10) {
            e.h("AppInfoUtil", e10, new Object[0]);
        }
        e.f("AppInfoUtil", "getInfoForPreApk preInfoMap", f15311c);
        return f15311c;
    }

    public static String c(Context context, String str) {
        int identifier;
        if (context == null) {
            return null;
        }
        try {
            Resources resources = context.getResources();
            if (resources == null || (identifier = resources.getIdentifier(str, Constants.DefType.DEF_TYPE_STRING, context.getPackageName())) == 0) {
                return null;
            }
            return context.getString(identifier);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Deprecated
    public static boolean d(Context context) {
        if (context == null) {
            return false;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            String packageName = context.getPackageName();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                e.f("AppInfoUtil", "appProcess.processName", runningAppProcessInfo.processName, "appProcess.importance", Integer.valueOf(runningAppProcessInfo.importance));
                if (runningAppProcessInfo.processName.equals(packageName)) {
                    int i10 = runningAppProcessInfo.importance;
                    return (i10 == 400 || i10 == 125 || !powerManager.isScreenOn()) ? false : true;
                }
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    public static boolean e(Context context) {
        Boolean bool = f15309a;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return true;
        }
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.processName;
            String strA = a(context);
            Boolean boolValueOf = Boolean.valueOf((TextUtils.isEmpty(str) || TextUtils.isEmpty(strA)) ? true : strA.equalsIgnoreCase(str));
            f15309a = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (Throwable unused) {
            return true;
        }
    }
}
