package com.taobao.accs.utl;

import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.net.NetworkInfo;
import android.os.Binder;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import androidx.appcompat.app.s;
import com.alibaba.aliexpresshd.home.ui.c;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.ta.utdid2.device.UTDevice;
import com.taobao.accs.IDevice;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.aranger.utils.IPCUtils;
import f6.k;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import org.android.agoo.huawei.HuaWeiRegister;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AdapterUtilityImpl {
    public static String BACK_APP_KEY = "";
    private static final String TAG = "AdapterUtilityImpl";
    public static final String channelService = "com.taobao.accs.ChannelService";
    public static IDevice iDevice = null;
    private static Boolean isChannelProcess = null;
    private static Boolean isMainProcess = null;
    private static Boolean isTB = null;
    public static String mAgooAppSecret = null;
    public static final String msgService = "com.taobao.accs.data.MsgDistributeService";

    public static boolean checkFloatPermission(Context context) {
        boolean z = true;
        int i = Build.VERSION.SDK_INT;
        try {
            if (i < 23) {
                Class<?> cls = Class.forName("android.content.Context");
                Field declaredField = cls.getDeclaredField("APP_OPS_SERVICE");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(cls);
                if (obj instanceof String) {
                    Object objInvoke = cls.getMethod("getSystemService", String.class).invoke(context, (String) obj);
                    Class<?> cls2 = Class.forName("android.app.AppOpsManager");
                    Field declaredField2 = cls2.getDeclaredField("MODE_ALLOWED");
                    declaredField2.setAccessible(true);
                    Class<?> cls3 = Integer.TYPE;
                    int iIntValue = ((Integer) cls2.getMethod("checkOp", cls3, cls3, String.class).invoke(objInvoke, 24, Integer.valueOf(Binder.getCallingUid()), context.getPackageName())).intValue();
                    ALog.d(TAG, "LinkUtils === checkFloatPermission === 小于23版本，返回 = " + declaredField2.getInt(cls2), new Object[0]);
                    if (iIntValue == declaredField2.getInt(cls2)) {
                        return true;
                    }
                }
            } else {
                if (i < 26) {
                    boolean zB = k.b(context);
                    ALog.d(TAG, "LinkUtils === checkFloatPermission === 大于23  小于26版本，返回" + zB, new Object[0]);
                    return zB;
                }
                AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
                if (appOpsManager != null) {
                    int iCheckOpNoThrow = appOpsManager.checkOpNoThrow("android:system_alert_window", Process.myUid(), context.getPackageName());
                    if (!k.b(context) && iCheckOpNoThrow != 0) {
                        z = false;
                    }
                    ALog.d(TAG, "LinkUtils === checkFloatPermission === 大于26版本，返回" + z, new Object[0]);
                    return z;
                }
            }
            return false;
        } catch (Throwable th) {
            ALog.e(TAG, "checkFloatPermission", th, new Object[0]);
            return false;
        }
    }

    public static final boolean checkIsWritable(String str, int i) {
        if (str == null) {
            return false;
        }
        StatFs statFs = new StatFs(str);
        int blockSize = statFs.getBlockSize();
        long availableBlocks = statFs.getAvailableBlocks();
        statFs.getAvailableBlocks();
        statFs.getAvailableBlocks();
        return statFs.getAvailableBlocks() > 10 && availableBlocks * ((long) blockSize) > ((long) i);
    }

    public static String getDeviceId(Context context) {
        IDevice iDevice2 = iDevice;
        return iDevice2 == null ? UTDevice.getUtdid(context) : iDevice2.getDeviceId(context);
    }

    public static String getStackMsg(Throwable th) {
        return getStackMsg(th.getStackTrace());
    }

    public static long getUsableSpace() {
        try {
            File dataDirectory = Environment.getDataDirectory();
            if (dataDirectory == null) {
                return -1L;
            }
            return dataDirectory.getUsableSpace();
        } catch (Throwable th) {
            ALog.e(TAG, "getUsableSpace", th, new Object[0]);
            return -1L;
        }
    }

    public static boolean isChannelProcess(Context context) {
        Boolean bool = isChannelProcess;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zEquals = UtilityImpl.getChannelProcessName(context).equals(IPCUtils.getCurrentProcessName());
        isChannelProcess = Boolean.valueOf(zEquals);
        return zEquals;
    }

    public static boolean isForeground(Context context) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String packageName = c.a(GlobalClientInfo.getInstance(context).getActivityManager().getRunningTasks(1).get(0)).getPackageName();
            if (!TextUtils.isEmpty(packageName) && packageName.equals(context.getPackageName())) {
                return true;
            }
            ALog.i(TAG, "isForeground time " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            return false;
        } catch (Throwable th) {
            ALog.e(TAG, "isForeground error ", null, th);
            return true;
        }
    }

    public static boolean isMainProcess(Context context) {
        Boolean bool = isMainProcess;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zEquals = context.getPackageName().equals(IPCUtils.getCurrentProcessName());
        isMainProcess = Boolean.valueOf(zEquals);
        return zEquals;
    }

    public static boolean isNetworkConnected(Context context) {
        if (context == null) {
            return false;
        }
        try {
            NetworkInfo activeNetworkInfo = GlobalClientInfo.getInstance(context).getConnectivityManager().getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static String isNotificationEnabled(Context context) {
        boolean z = true;
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                return String.valueOf(s.a((NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION)));
            } catch (Throwable th) {
                ALog.e(TAG, "Android above 7.0 isNotificationEnabled", th, new Object[0]);
                return "unknown";
            }
        }
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            String packageName = context.getApplicationContext().getPackageName();
            int i = applicationInfo.uid;
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(appOpsManager);
            num.getClass();
            if (((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i), packageName)).intValue() != 0) {
                z = false;
            }
            return String.valueOf(z);
        } catch (Throwable th2) {
            ALog.e(TAG, "isNotificationEnabled", th2, new Object[0]);
            return "unknown";
        }
    }

    public static boolean isProcessAlive(Context context, String str) {
        try {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = GlobalClientInfo.getInstance(context).getActivityManager().getRunningAppProcesses();
            if (runningAppProcesses == null) {
                return false;
            }
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().processName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            ALog.e(TAG, "isProcessAlive error ", e, new Object[0]);
            return false;
        }
    }

    public static boolean isSupportHMS(Context context) {
        try {
            Method declaredMethod = HuaWeiRegister.class.getDeclaredMethod("isSupport", Context.class);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(null, context)).booleanValue();
        } catch (Throwable th) {
            ALog.e(TAG, "isSupportHMS err", th, new Object[0]);
            return false;
        }
    }

    public static boolean isTaobao(Context context) {
        if (isTB == null) {
            try {
                isTB = Boolean.valueOf("com.taobao.taobao".equals(context.getPackageName()));
                ALog.e(TAG, "isTaobao=" + isTB, new Object[0]);
            } catch (Exception e) {
                ALog.e(TAG, "isTaobao err", e, new Object[0]);
                return true;
            }
        }
        return isTB.booleanValue();
    }

    public static String getStackMsg(StackTraceElement[] stackTraceElementArr) {
        StringBuffer stringBuffer = new StringBuffer();
        if (stackTraceElementArr != null) {
            try {
                if (stackTraceElementArr.length > 0) {
                    for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                        stringBuffer.append(stackTraceElement.toString());
                        stringBuffer.append("\n");
                    }
                }
            } catch (Exception unused) {
            }
        }
        return stringBuffer.toString();
    }
}
