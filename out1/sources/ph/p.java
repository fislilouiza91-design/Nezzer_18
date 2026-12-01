package ph;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.core.model.UTMCLogFields;
import com.ut.device.UTDevice;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static HashMap f15337a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f15338b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f15339c = false;

    public static String a() {
        try {
            Field declaredField = Build.class.getDeclaredField("YUNOS_BUILD_VERSION");
            if (declaredField == null) {
                return null;
            }
            declaredField.setAccessible(true);
            return (String) declaredField.get(new String());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static synchronized Map<String, String> b(Context context) {
        HashMap map = f15337a;
        if (map != null) {
            return map;
        }
        if (context == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        try {
            map2.put(LogField.UTDID.toString(), UTDevice.getUtdid(context));
        } catch (Exception unused) {
        }
        try {
            map2.put(LogField.IMEI.toString(), i.a(context));
            map2.put(LogField.IMSI.toString(), i.b(context));
            map2.put(LogField.DEVICE_MODEL.toString(), Build.MODEL);
            map2.put(LogField.BRAND.toString(), Build.BRAND);
            map2.put(LogField.OSVERSION.toString(), Build.VERSION.RELEASE);
            map2.put(LogField.OS.toString(), "a");
            try {
                map2.put(LogField.APPVERSION.toString(), context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName);
            } catch (PackageManager.NameNotFoundException unused2) {
                map2.put(LogField.APPVERSION.toString(), "Unknown");
            }
            if (d()) {
                map2.put(LogField.OS.toString(), "y");
                String strC = c();
                if (!m.e(strC)) {
                    map2.put(UTMCLogFields.DEVICE_ID.toString(), strC);
                }
                String property = System.getProperty("ro.yunos.version");
                if (!m.e(property)) {
                    map2.put(LogField.OSVERSION.toString(), property);
                }
                String strA = a();
                if (!m.e(strA)) {
                    map2.put(LogField.OSVERSION.toString(), strA);
                }
            }
            if ((TextUtils.isEmpty(n.a("ro.yunos.product.chip")) && TextUtils.isEmpty(n.a("ro.yunos.hardware"))) ? false : true) {
                map2.put(LogField.OS.toString(), "a");
            }
            try {
                Configuration configuration = new Configuration();
                Settings.System.getConfiguration(context.getContentResolver(), configuration);
                if (configuration.locale != null) {
                    map2.put(LogField.LANGUAGE.toString(), configuration.locale.toString());
                } else {
                    map2.put(LogField.LANGUAGE.toString(), "Unknown");
                }
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                int i10 = displayMetrics.widthPixels;
                int i11 = displayMetrics.heightPixels;
                if (i11 > i10) {
                    map2.put(LogField.RESOLUTION.toString(), i11 + "*" + i10);
                } else {
                    map2.put(LogField.RESOLUTION.toString(), i10 + "*" + i11);
                }
            } catch (Exception unused3) {
                map2.put(LogField.RESOLUTION.toString(), "Unknown");
            }
            e(context, map2);
            f15337a = map2;
            return map2;
        } catch (Exception unused4) {
            return null;
        }
    }

    public static String c() {
        String strA = n.a("ro.aliyun.clouduuid");
        if (m.e(strA)) {
            strA = n.a("ro.sys.aliyun.clouduuid");
        }
        if (m.e(strA)) {
            strA = null;
            try {
                return (String) Class.forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", new Class[0]).invoke(null, new Object[0]);
            } catch (Exception unused) {
            }
        }
        return strA;
    }

    public static boolean d() {
        return ((System.getProperty("java.vm.name") == null || !System.getProperty("java.vm.name").toLowerCase().contains("lemur")) && TextUtils.isEmpty(System.getProperty("ro.yunos.version")) && TextUtils.isEmpty(n.a("ro.yunos.build.version")) && TextUtils.isEmpty(n.a("ro.yunos.product.chip")) && TextUtils.isEmpty(n.a("ro.yunos.hardware"))) ? false : true;
    }

    public static void e(Context context, HashMap map) {
        String str;
        if (context == null || map == null) {
            return;
        }
        e.f("UTMCDevice", "updateDeviceNetworkStatus");
        try {
            kh.e.c(context);
            String[] strArr = kh.e.f14457a;
            map.put(LogField.ACCESS.toString(), strArr[0]);
            if (strArr[0].equals("2G/3G")) {
                map.put(LogField.ACCESS_SUBTYPE.toString(), strArr[1]);
            } else if (strArr[1].equals("5G")) {
                map.put(LogField.ACCESS_SUBTYPE.toString(), "5G");
            } else {
                map.put(LogField.ACCESS_SUBTYPE.toString(), "Unknown");
            }
        } catch (Exception unused) {
            map.put(LogField.ACCESS.toString(), "Unknown");
            map.put(LogField.ACCESS_SUBTYPE.toString(), "Unknown");
        }
        String string = LogField.CARRIER.toString();
        synchronized (kh.c.class) {
            str = kh.c.f14453a;
        }
        map.put(string, str);
    }
}
