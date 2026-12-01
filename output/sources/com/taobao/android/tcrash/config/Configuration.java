package com.taobao.android.tcrash.config;

import com.alibaba.wireless.security.SecExceptionCode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Configuration extends Properties {
    public static final String adashxServerHost = "Configuration.adashxServerHost";
    public static final String disableJitCompilation = "Configuration.disableJitCompilation";
    public static final String enableANRCatch = "Configuration.enableANRCatch";
    public static final String enableAllThreadCollection = "Configuration.enableAllThreadCollection";
    public static final String enableDumpHprof = "Configuration.enableDumpHprof";
    public static final String enableEventsLogCollection = "Configuration.enableEventsLogCollection";
    public static final String enableExternalLinster = "Configuration.enableExternalLinster";
    public static final String enableFinalizeFake = "Configuration.enableFinalizeFake";
    public static final String enableLogcatCollection = "Configuration.enableLogcatCollection";
    public static final String enableMainLoopBlockCatch = "Configuration.enableMainLoopBlockCatch";
    public static final String enableNativeExceptionCatch = "Configuration.enableNativeExceptionCatch";
    public static final String enableReportContentCompress = "Configuration.enableReportContentCompress";
    public static final String enableSafeGuard = "Configuration.enableSafeGuard";
    public static final String enableSecuritySDK = "Configuration.enableSecuritySDK";
    public static final String enableUCNativeExceptionCatch = "Configuration.enableUCNativeExceptionCatch";
    public static final String enableUIProcessSafeGuard = "Configuration.enableUIProcessSafeGuard";
    public static final String enableUncaughtExceptionCatch = "Configuration.enableUncaughtExceptionCatch";
    public static final String enableUncaughtExceptionIgnore = "Configuration.enableUncaughtExceptionIgnore";
    public static final String eventsLogLineLimit = "Configuration.eventsLogLineLimit";
    public static final String fileDescriptorLimit = "Configuration.fileDescriptorLimit";
    public static final String mainLogLineLimit = "Configuration.mainLogLineLimit";

    public static class Holder {
        public static final Configuration INSTANCE = new Configuration();

        private Holder() {
        }
    }

    public static final Configuration instance() {
        return Holder.INSTANCE;
    }

    private Configuration() {
        Boolean bool = Boolean.TRUE;
        add(enableUncaughtExceptionCatch, bool);
        add(enableUncaughtExceptionIgnore, bool);
        add(enableNativeExceptionCatch, bool);
        add(enableUCNativeExceptionCatch, bool);
        add(enableANRCatch, bool);
        add(enableMainLoopBlockCatch, bool);
        add(enableAllThreadCollection, bool);
        add(enableLogcatCollection, bool);
        add(enableEventsLogCollection, bool);
        Boolean bool2 = Boolean.FALSE;
        add(enableDumpHprof, bool2);
        add(enableExternalLinster, bool);
        add(enableSafeGuard, bool);
        add(enableUIProcessSafeGuard, bool2);
        add(enableFinalizeFake, bool);
        add(disableJitCompilation, bool);
        add(fileDescriptorLimit, Integer.valueOf(SecExceptionCode.SEC_ERROR_UMID_VALID));
        add(mainLogLineLimit, 2000);
        add(eventsLogLineLimit, 200);
        add(enableReportContentCompress, bool);
        add(enableSecuritySDK, bool);
        add(adashxServerHost, "h-adashx.ut.taobao.com");
    }
}
