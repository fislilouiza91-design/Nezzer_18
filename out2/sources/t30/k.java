package t30;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.AsyncTask;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;
import com.aliexpress.android.globalhouyi.norm.IFaceAdapter;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static int a;

    public static int a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1445603056") ? ((Integer) iSurgeon.surgeon$dispatch("-1445603056", new Object[]{context, 20})).intValue() : (int) ((20 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static boolean b(Object obj, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1998716590")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1998716590", new Object[]{obj, str})).booleanValue();
        }
        return obj == str || (obj != null && obj.equals(str));
    }

    public static Map<String, String> c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2060245677")) {
            return (Map) iSurgeon.surgeon$dispatch("2060245677", new Object[]{str});
        }
        try {
            JSONObject object = JSON.parseObject(str);
            HashMap map = new HashMap();
            for (String str2 : object.keySet()) {
                map.put(str2, object.getString(str2));
            }
            return map;
        } catch (Exception e) {
            e.printStackTrace();
            j.b("Utils_getMapForJson_error", e);
            return null;
        }
    }

    public static <T> T d(WeakReference<T> weakReference) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "926237750")) {
            return (T) iSurgeon.surgeon$dispatch("926237750", new Object[]{weakReference});
        }
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public static int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-545083726")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-545083726", new Object[0])).intValue();
        }
        try {
            int i = a;
            if (i > 0) {
                return i;
            }
            Resources resources = PopLayer.m().c().getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                a = resources.getDimensionPixelSize(identifier);
            }
            return a;
        } catch (Throwable th) {
            j.b("Utils_getStatusBarHeight_error", th);
            return 0;
        }
    }

    public static String f(String str) {
        FileInputStream fileInputStream;
        Throwable th;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1836654134")) {
            return (String) iSurgeon.surgeon$dispatch("-1836654134", new Object[]{str});
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            f.b("Utils.convertStreamToString.InMainThread!!!");
        }
        if (TextUtils.isEmpty(str)) {
            return InitSecurityBridge.BLANK_STRING;
        }
        File file = new File(str);
        if (!file.exists()) {
            return InitSecurityBridge.BLANK_STRING;
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                k(fileInputStream);
                String str2 = new String(bArr);
                k(fileInputStream);
                return str2;
            } catch (Throwable th2) {
                th = th2;
                try {
                    f.h("Utils.convertStreamToString.error.", th);
                    return InitSecurityBridge.BLANK_STRING;
                } finally {
                    k(fileInputStream);
                }
            }
        } catch (Throwable th3) {
            fileInputStream = null;
            th = th3;
        }
    }

    public static void g(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1854692611")) {
            iSurgeon.surgeon$dispatch("-1854692611", new Object[]{baseConfigItem});
        } else if (PopLayer.m().d() != null) {
            PopLayer.m().d().onCheckPassed(baseConfigItem);
            b.f(baseConfigItem.uuid);
        }
    }

    public static void h(PopRequest popRequest, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "659311363")) {
            iSurgeon.surgeon$dispatch("659311363", new Object[]{popRequest, str});
            return;
        }
        if (PopLayer.m().d() != null) {
            PopLayer.m().d().onCheckFailed(popRequest, str);
            b.l(popRequest != null ? popRequest.f() : null, "invokeCheckValidConfigAdapter: " + str);
        }
    }

    public static void i(PopRequest popRequest, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1882966562")) {
            iSurgeon.surgeon$dispatch("1882966562", new Object[]{popRequest, "PriorityTooSmall", map});
        } else if (PopLayer.m().d() != null) {
            PopLayer.m().d().onCheckFailed(popRequest, "PriorityTooSmall", map);
            b.l(popRequest.f(), "invokeCheckValidConfigAdapter: PriorityTooSmall");
        }
    }

    public static void j(BaseConfigItem baseConfigItem, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "191002707")) {
            iSurgeon.surgeon$dispatch("191002707", new Object[]{baseConfigItem, str});
        } else if (PopLayer.m().d() != null) {
            PopLayer.m().d().onCheckFailed(baseConfigItem, str);
            b.l(baseConfigItem.uuid, "invokeCheckValidConfigAdapter: ".concat(str));
        }
    }

    public static void k(Closeable closeable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1671010716")) {
            iSurgeon.surgeon$dispatch("-1671010716", new Object[]{closeable});
        } else if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                j.b("Utils_ioClose_error", th);
            }
        }
    }

    public static boolean l(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1556153805")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1556153805", new Object[]{activity})).booleanValue();
        }
        if (activity == null) {
            return false;
        }
        try {
            int systemUiVisibility = activity.getWindow().getDecorView().getSystemUiVisibility();
            return ((systemUiVisibility & 1024) == 1024) || ((systemUiVisibility & 512) == 512);
        } catch (Throwable th) {
            j.b("isActivityImmersive_error", th);
            return false;
        }
    }

    public static boolean m(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-728646194")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-728646194", new Object[]{activity})).booleanValue();
        }
        return false;
    }

    public static byte[] n(Parcelable parcelable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1621711050")) {
            return (byte[]) iSurgeon.surgeon$dispatch("1621711050", new Object[]{parcelable});
        }
        if (parcelable == null) {
            return null;
        }
        try {
            Parcel parcelObtain = Parcel.obtain();
            parcelable.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            return bArrMarshall;
        } catch (Throwable th) {
            f.h("Utils.marshallParcelable.error.", th);
            return null;
        }
    }

    public static String o(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866499420")) {
            return (String) iSurgeon.surgeon$dispatch("866499420", new Object[]{application});
        }
        try {
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) application.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses == null || runningAppProcesses.size() <= 0) {
                return null;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo != null && runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return null;
        } catch (Throwable th) {
            f.h("Utils.obtainProcessName.error.", th);
            return null;
        }
    }

    public static void p(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1458290307")) {
            iSurgeon.surgeon$dispatch("-1458290307", new Object[]{runnable});
            return;
        }
        try {
            IFaceAdapter iFaceAdapterH = PopLayer.m().h();
            if (iFaceAdapterH == null || !iFaceAdapterH.runNewRunnable(runnable)) {
                AsyncTask.THREAD_POOL_EXECUTOR.execute(runnable);
            }
        } catch (Throwable th) {
            j.b("Utils_runNewRunnable_error", th);
        }
    }

    public static void q(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2094040864")) {
            iSurgeon.surgeon$dispatch("-2094040864", new Object[]{str, str2});
            return;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            f.b("Utils.saveStringToFile.InMainThread!!!");
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        BufferedWriter bufferedWriter = null;
        try {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                file.delete();
            }
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file));
            try {
                bufferedWriter2.write(str2);
                bufferedWriter2.flush();
                bufferedWriter2.close();
                k(bufferedWriter2);
                k(bufferedWriter2);
            } catch (Throwable th) {
                bufferedWriter = bufferedWriter2;
                th = th;
                try {
                    f.h("Utils.saveStringToFile.error.", th);
                } finally {
                    k(bufferedWriter);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
