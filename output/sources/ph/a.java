package ph;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import com.ahe.jscore.sdk.render.common.Constants;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f65672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f65673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HashMap f65674c;

    public static String a(Context context) {
        String str = f65673b;
        if (str != null) {
            return str;
        }
        if (context == null) {
            return "";
        }
        int iMyPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == iMyPid) {
                String str2 = runningAppProcessInfo.processName;
                f65673b = str2;
                return str2;
            }
        }
        return "";
    }

    public static Map<String, String> b(Context context) {
        HashMap map = f65674c;
        if (map != null) {
            e.f("AppInfoUtil", "getInfoForPreApk preInfoMap", map);
            return f65674c;
        }
        if (context == null) {
            e.i("AppInfoUtil", "getInfoForPreApk context is null");
            return null;
        }
        f65674c = new HashMap();
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("manufacture_config", 0);
            boolean z12 = sharedPreferences.getBoolean("preLoad", false);
            String string = sharedPreferences.getString("preLoad_VersionName", "");
            String string2 = sharedPreferences.getString("preLoad_Channel1", "");
            String string3 = sharedPreferences.getString("preLoad_Channel2", "");
            if (z12) {
                f65674c.put("preLoad", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                f65674c.put("preLoad_VersionName", string);
                f65674c.put("preLoad_Channel1", string2);
                f65674c.put("preLoad_Channel2", string3);
            }
        } catch (Exception e12) {
            e.h("AppInfoUtil", e12, new Object[0]);
        }
        e.f("AppInfoUtil", "getInfoForPreApk preInfoMap", f65674c);
        return f65674c;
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
                    int i12 = runningAppProcessInfo.importance;
                    return (i12 == 400 || i12 == 125 || !powerManager.isScreenOn()) ? false : true;
                }
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    public static boolean e(Context context) {
        Boolean bool = f65672a;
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
            f65672a = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (Throwable unused) {
            return true;
        }
    }
}
