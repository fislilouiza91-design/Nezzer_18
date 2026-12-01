package com.alibaba.motu.crashreporter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ReporterConfigure {
    public boolean enableUncaughtExceptionIgnore = true;
    public boolean enableExternalLinster = true;
    public boolean enableFinalizeFake = true;
    public boolean enableCatchUncaughtException = true;
    public boolean enableCatchNativeException = true;
    public boolean enableCatchANRException = true;
    public long enabeMainLooperTimeoutInterval = 5000;
    public boolean isCloseMainLooperSampling = false;
    public boolean enableANRMainThreadOnly = false;
    public boolean closeMainLooperMonitor = false;
    public boolean enableStartCount = true;
    public int sendOnLaunchDelay = 0;
    public boolean enableActivityMonitor = true;
    public boolean enableDumpSysLog = false;
    public boolean enableDumpEventsLog = false;
    public boolean enableDumpRadioLog = false;
    public boolean enableDumpAppLog = false;
    public boolean enableDumpAllThread = false;
    public boolean enableDebug = false;
    public int enabeANRTimeoutInterval = 5000;
    public boolean enableDeduplication = false;
    public boolean enableAbortCount = false;
    public boolean enableUIProcessSafeGuard = false;
    public String adashxServerHost = "h-adashx.ut.taobao.com";
    public boolean enableSecuritySDK = true;
    public int enableMaxThreadNumber = 200;
    public int enableMaxThreadStackTraceNumber = 64;
    public int enableSysLogcatMaxCount = 100;
    public int enableSysLogcatLinkMaxCount = 100;
    public boolean enableBreakPadDump = false;

    public void setEnableANRMainThreadOnly(boolean z10) {
        this.enableANRMainThreadOnly = z10;
    }

    public void setEnableCatchANRException(boolean z10) {
        this.enableCatchANRException = z10;
    }

    public void setEnableDebug(boolean z10) {
        this.enableDebug = z10;
    }

    public void setEnableDumpAllThread(boolean z10) {
        this.enableDumpAllThread = z10;
    }

    public void setEnableDumpAppLog(boolean z10) {
        this.enableDumpAppLog = z10;
    }

    public void setEnableDumpEventsLog(boolean z10) {
        this.enableDumpEventsLog = z10;
    }

    public void setEnableDumpRadioLog(boolean z10) {
        this.enableDumpRadioLog = z10;
    }

    public void setEnableDumpSysLog(boolean z10) {
        this.enableDumpSysLog = z10;
    }
}
