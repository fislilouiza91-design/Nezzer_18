package com.taobao.message.kit.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MessageLog {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int LOG_LEVEL_DEBUG = 2;
    public static final int LOG_LEVEL_ERROR = 4;
    public static final int LOG_LEVEL_INFO = 1;
    public static final int LOG_LEVEL_VERBOSE = 0;
    public static final int LOG_LEVEL_WARNING = 3;

    private static String assembleThrowableMessage(Throwable th2, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1899374800")) {
            return (String) iSurgeon.surgeon$dispatch("1899374800", new Object[]{th2, objArr});
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(buildString(objArr));
        sb2.append('\n');
        sb2.append(th2 == null ? "" : th2.getMessage());
        return sb2.toString();
    }

    public static String buildString(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1125114355")) {
            return (String) iSurgeon.surgeon$dispatch("-1125114355", new Object[]{objArr});
        }
        StringBuilder sb2 = new StringBuilder();
        if (objArr != null) {
            for (Object obj : objArr) {
                sb2.append(obj);
            }
        }
        return sb2.toString();
    }

    public static void d(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1623736237")) {
            iSurgeon.surgeon$dispatch("1623736237", new Object[]{str, str2});
        } else {
            if (isDebug()) {
                return;
            }
            log(2, str, str2);
        }
    }

    public static void e(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1209651060")) {
            iSurgeon.surgeon$dispatch("-1209651060", new Object[]{str, str2});
        } else {
            if (isDebug()) {
                return;
            }
            log(4, str, str2);
        }
    }

    public static void i(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "341701640")) {
            iSurgeon.surgeon$dispatch("341701640", new Object[]{str, str2});
        } else {
            if (isDebug()) {
                return;
            }
            log(1, str, str2);
        }
    }

    public static boolean isDebug() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1450150888") ? ((Boolean) iSurgeon.surgeon$dispatch("-1450150888", new Object[0])).booleanValue() : Env.isDebug();
    }

    public static void log(int i12, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1327001598")) {
            iSurgeon.surgeon$dispatch("1327001598", new Object[]{Integer.valueOf(i12), str, str2});
            return;
        }
        if (str2 == null) {
            str2 = "";
        }
        try {
            if (ConfigManager.getInstance().getLogAdapter() != null) {
                ConfigManager.getInstance().getLogAdapter().log(i12, str, str2);
            }
        } catch (Exception unused) {
        }
    }

    public static void v(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2132594853")) {
            iSurgeon.surgeon$dispatch("-2132594853", new Object[]{str, str2});
        } else {
            if (isDebug()) {
                return;
            }
            log(0, str, str2);
        }
    }

    public static void w(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-671014854")) {
            iSurgeon.surgeon$dispatch("-671014854", new Object[]{str, str2});
        } else {
            if (isDebug()) {
                return;
            }
            log(3, str, str2);
        }
    }

    public static void d(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-313675346")) {
            iSurgeon.surgeon$dispatch("-313675346", new Object[]{str, objArr});
        } else {
            d(str, null, objArr);
        }
    }

    public static void e(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2045631663")) {
            iSurgeon.surgeon$dispatch("2045631663", new Object[]{str, objArr});
        } else {
            e(str, null, objArr);
        }
    }

    public static void i(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1402042189")) {
            iSurgeon.surgeon$dispatch("-1402042189", new Object[]{str, objArr});
        } else {
            i(str, null, objArr);
        }
    }

    public static void v(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-795822144")) {
            iSurgeon.surgeon$dispatch("-795822144", new Object[]{str, objArr});
        } else {
            v(str, null, objArr);
        }
    }

    public static void w(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1563484865")) {
            iSurgeon.surgeon$dispatch("1563484865", new Object[]{str, objArr});
        } else {
            w(str, null, objArr);
        }
    }

    public static void d(String str, Throwable th2, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1858443967")) {
            iSurgeon.surgeon$dispatch("1858443967", new Object[]{str, th2, objArr});
        } else if (isDebug()) {
            if (th2 == null) {
                buildString(objArr);
            } else {
                buildString(objArr);
            }
        }
    }

    public static void e(String str, Throwable th2, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "50596446")) {
            iSurgeon.surgeon$dispatch("50596446", new Object[]{str, th2, objArr});
            return;
        }
        if (!isDebug()) {
            e(str, assembleThrowableMessage(th2, objArr));
        } else if (th2 == null) {
            buildString(objArr);
        } else {
            buildString(objArr);
        }
    }

    public static void i(String str, Throwable th2, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1409140954")) {
            iSurgeon.surgeon$dispatch("1409140954", new Object[]{str, th2, objArr});
            return;
        }
        if (!isDebug()) {
            i(str, assembleThrowableMessage(th2, objArr));
        } else if (th2 == null) {
            buildString(objArr);
        } else {
            buildString(objArr);
        }
    }

    public static void v(String str, Throwable th2, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-618040339")) {
            iSurgeon.surgeon$dispatch("-618040339", new Object[]{str, th2, objArr});
        } else if (isDebug()) {
            if (th2 == null) {
                buildString(objArr);
            } else {
                buildString(objArr);
            }
        }
    }

    public static void w(String str, Throwable th2, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1869079436")) {
            iSurgeon.surgeon$dispatch("1869079436", new Object[]{str, th2, objArr});
            return;
        }
        if (!isDebug()) {
            w(str, assembleThrowableMessage(th2, objArr));
        } else if (th2 == null) {
            buildString(objArr);
        } else {
            buildString(objArr);
        }
    }
}
