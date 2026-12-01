package com.taobao.monitor;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.message.orm_common.constant.ConfigModelKey;
import com.taobao.message.ripple.network.fetchofficialtab.SubscribeLevel;
import com.taobao.monitor.procedure.Header;
import com.taobao.monitor.procedure.ModelManager;
import com.taobao.monitor.procedure.PageManagerProxy;
import com.taobao.monitor.procedure.ProcedureFactoryProxy;
import com.taobao.monitor.procedure.ProcedureManagerProxy;
import com.taobao.monitor.util.ProcessUtils;
import com.taobao.orange.OConstant;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.lang.reflect.Method;
import java.util.Map;
import org.android.agoo.common.Config;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ProcedureLauncher {
    private static boolean init = false;

    private ProcedureLauncher() {
    }

    private static void OSInit() {
        String str;
        String str2 = null;
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod(MtopConnection.REQ_MODE_GET, String.class);
            str = (String) method.invoke(null, "ro.yunos.version");
            try {
                str2 = (String) method.invoke(null, "java.vm.name");
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            Header.os = isHarmonyOS() ? "harmony" : "android";
            Header.osVersion = Build.VERSION.RELEASE;
        } else {
            Header.osVersion = str;
            Header.os = str2;
        }
    }

    public static String getHarmonyOsVersion() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(MtopConnection.REQ_MODE_GET, String.class).invoke(cls, "hw_sc.build.platform.version");
        } catch (Exception unused) {
            return "unknown";
        }
    }

    public static void init(Context context, Map<String, Object> map) {
        if (init) {
            return;
        }
        init = true;
        ProcedureGlobal.instance().setContext(context);
        initHeader(context, map);
        ProcedureManagerProxy procedureManagerProxy = ProcedureManagerProxy.PROXY;
        ModelManager modelManager = ProcedureGlobal.PROCEDURE_MANAGER;
        procedureManagerProxy.setReal(modelManager);
        PageManagerProxy.PROXY.setReal(modelManager);
        ProcedureFactoryProxy.PROXY.setReal(ProcedureGlobal.PROCEDURE_FACTORY);
    }

    private static void initHeader(Context context, Map<String, Object> map) {
        Header.appId = context.getPackageName();
        Header.appKey = safeString(map.get(OConstant.LAUNCH_ONLINEAPPKEY), "12278902");
        Header.appBuild = safeString(map.get("appBuild"), "");
        Header.appVersion = safeAppVersion(map);
        Header.appPatch = safeString(map.get("appPatch"), "");
        Header.channel = safeString(map.get("channel"), "");
        Header.utdid = safeString(map.get(Config.KEY_DEVICE_TOKEN), "");
        Header.brand = Build.BRAND;
        Header.deviceModel = Build.MODEL;
        OSInit();
        Header.processName = safeProcessName(map);
        Header.session = String.valueOf(System.currentTimeMillis());
        Header.ttid = safeString(map.get(MtopJSBridge.MtopJSParam.TTID), "");
        Header.packageTag = safeString(map.get("packageTag"), "");
        Header.launcherMode = safeString(map.get("speedFlag"), SubscribeLevel.NORMAL);
        Header.userId = safeString(map.get("userId"), null);
        Header.country = safeString(map.get(ConfigModelKey.COUNTRY), "");
    }

    public static boolean isHarmonyOS() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            Method method = cls.getMethod("getOsBrand", new Class[0]);
            ClassLoader classLoader = cls.getClassLoader();
            if (classLoader == null || classLoader.getParent() != null) {
                return false;
            }
            return "harmony".equals(method.invoke(cls, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    private static String safeAppVersion(Map<String, Object> map) {
        Object obj = map.get("appVersion");
        if (obj instanceof String) {
            String str = (String) obj;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        Context context = ProcedureGlobal.instance().context();
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e) {
            e.printStackTrace();
            return "unknown";
        }
    }

    private static String safeProcessName(Map<String, Object> map) {
        Object obj = map.get("process");
        if (obj instanceof String) {
            String str = (String) obj;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return ProcessUtils.getCurrProcessName();
    }

    private static String safeString(Object obj, String str) {
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
        }
        return str;
    }
}
