package com.taobao.message.kit.util;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.provider.EnvParamsProvider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Env {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int DEFAULT_PAGE_SIZE = 15;
    private static volatile Application sApplication;

    public static String getAppKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-503476357")) {
            return (String) iSurgeon.surgeon$dispatch("-503476357", new Object[0]);
        }
        if (getEnvParamsProvider() == null) {
            return null;
        }
        return ConfigManager.getInstance().getEnvParamsProvider().getAppKey();
    }

    public static Application getApplication() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1112753626")) {
            return (Application) iSurgeon.surgeon$dispatch("-1112753626", new Object[0]);
        }
        if (sApplication != null) {
            return sApplication;
        }
        if (getEnvParamsProvider() == null) {
            sApplication = getApplicationByActivityThread();
        } else {
            sApplication = ConfigManager.getInstance().getEnvParamsProvider().getApplication();
        }
        return sApplication;
    }

    @SuppressLint({"PrivateApi"})
    private static Application getApplicationByActivityThread() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1642863146")) {
            return (Application) iSurgeon.surgeon$dispatch("-1642863146", new Object[0]);
        }
        try {
            Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, new Object[0]);
            if (objInvoke instanceof Application) {
                return (Application) objInvoke;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static long getBizCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "282802683")) {
            return ((Long) iSurgeon.surgeon$dispatch("282802683", new Object[0])).longValue();
        }
        if (getEnvParamsProvider() == null) {
            return 0L;
        }
        return ConfigManager.getInstance().getEnvParamsProvider().getBizCode();
    }

    private static EnvParamsProvider getEnvParamsProvider() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1651729658") ? (EnvParamsProvider) iSurgeon.surgeon$dispatch("1651729658", new Object[0]) : ConfigManager.getInstance().getEnvParamsProvider();
    }

    public static Context getLocalApplication() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1898240650")) {
            return (Context) iSurgeon.surgeon$dispatch("-1898240650", new Object[0]);
        }
        if (getEnvParamsProvider() == null) {
            return null;
        }
        return ConfigManager.getInstance().getEnvParamsProvider().getLocalContext();
    }

    public static String getMtopAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2086894412")) {
            return (String) iSurgeon.surgeon$dispatch("2086894412", new Object[0]);
        }
        if (getEnvParamsProvider() == null) {
            return null;
        }
        return ConfigManager.getInstance().getEnvParamsProvider().getMtopAccessKey();
    }

    public static String getMtopAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1804130970")) {
            return (String) iSurgeon.surgeon$dispatch("-1804130970", new Object[0]);
        }
        if (getEnvParamsProvider() == null) {
            return null;
        }
        return ConfigManager.getInstance().getEnvParamsProvider().getMtopAccessToken();
    }

    public static String getTTID() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1168254584")) {
            return (String) iSurgeon.surgeon$dispatch("1168254584", new Object[0]);
        }
        if (getEnvParamsProvider() == null) {
            return null;
        }
        return ConfigManager.getInstance().getEnvParamsProvider().getTTID();
    }

    public static int getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "999384828") ? ((Integer) iSurgeon.surgeon$dispatch("999384828", new Object[0])).intValue() : ConfigManager.getInstance().getEnvType();
    }

    public static boolean isAppBackground() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-384869000") ? ((Boolean) iSurgeon.surgeon$dispatch("-384869000", new Object[0])).booleanValue() : ConfigManager.getInstance().getEnvParamsProvider().isAppBackGround();
    }

    public static boolean isDebug() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "570149076")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("570149076", new Object[0])).booleanValue();
        }
        if (getEnvParamsProvider() != null) {
            return ConfigManager.getInstance().getEnvParamsProvider().isDebug();
        }
        Application application = getApplication();
        if (application != null) {
            try {
                if ((application.getApplicationInfo().flags & 2) != 0) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean isDebuggerConnected() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-931044833")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-931044833", new Object[0])).booleanValue();
        }
        if (getEnvParamsProvider() == null) {
            return false;
        }
        return ConfigManager.getInstance().getEnvParamsProvider().isDebuggerConnected();
    }

    public static boolean isSeller() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-819466036")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-819466036", new Object[0])).booleanValue();
        }
        if (getEnvParamsProvider() == null) {
            return false;
        }
        return ConfigManager.getInstance().getEnvParamsProvider().isSeller();
    }

    public static int pageSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "455032180")) {
            return ((Integer) iSurgeon.surgeon$dispatch("455032180", new Object[0])).intValue();
        }
        if (ConfigManager.getInstance().getEnvParamsProvider() == null) {
            return 15;
        }
        return ConfigManager.getInstance().getEnvParamsProvider().pageSize();
    }
}
