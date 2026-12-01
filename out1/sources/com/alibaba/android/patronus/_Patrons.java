package com.alibaba.android.patronus;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class _Patrons {
    private static final int ANDROID_VERSION_NOT_SUPPORT = 2001;
    private static final int ERROR_READ_VSS_FAILED = 1001;
    private static final long GB = 1073741824;
    private static final int HEAP_SIZE_IS_NOT_BIG_ENOUGH = 2002;
    private static final long KB = 1024;
    private static final int LOWER_LIMIT_IS_TOO_SMALL = 2003;
    private static final int MAX_CHECK_OF_STRICT_MODE = 5;
    private static final long MB = 1048576;
    private static boolean NATIVE_LIB_LOADED = false;
    private static final long S = 1000;
    public static final String TAG = "Patrons";
    private static final float VSS_MAX_IN_V7A = 4.2949673E9f;
    private static long currentRegionSpaces = 0;
    private static final String numRegEx = "[^0-9]";
    private static final Pattern numPattern = Pattern.compile(numRegEx);
    private static Patrons.PatronsConfig config = new Patrons.PatronsConfig();
    private static Timer autoCheckVssTimer = null;
    private static final AtomicInteger strictCount = new AtomicInteger(0);

    public static class AutoCheckerTask extends TimerTask {
        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (_Patrons.strictCount.get() != 0 && _Patrons.strictCount.addAndGet(1) > 5) {
                _Patrons.strictCount.set(0);
                _Patrons._start(_Patrons.config.periodOfCheck);
            }
            float vssSize = _Patrons.readVssSize() / _Patrons.VSS_MAX_IN_V7A;
            if (_Patrons.currentRegionSpaces - ((long) _Patrons.config.shrinkStep) < _Patrons.config.lowerLimit) {
                long unused = _Patrons.currentRegionSpaces;
                _Patrons.stop();
                return;
            }
            if (vssSize > _Patrons.config.periodOfShrink) {
                if (!_Patrons.shrinkRegionSpace((int) _Patrons.currentRegionSpaces -= (long) _Patrons.config.shrinkStep)) {
                    _Patrons.stop();
                    return;
                }
                _Patrons.readVssSize();
                int i10 = _Patrons.config.shrinkStep;
                _Patrons.strictCount.set(1);
                _Patrons._start(_Patrons.config.periodOfCheck / 2);
                return;
            }
            if (_Patrons.getCurrentRegionSpaceSize() / 1048576 < _Patrons.config.lowerLimit) {
                _Patrons.getCurrentRegionSpaceSize();
                int i11 = _Patrons.config.lowerLimit;
                _Patrons.stop();
            } else if (_Patrons.config.debuggable) {
                _Patrons.strictCount.get();
                _Patrons.getCurrentRegionSpaceSize();
            }
        }
    }

    static {
        NATIVE_LIB_LOADED = false;
        if (isSupport()) {
            System.loadLibrary("patrons");
            NATIVE_LIB_LOADED = true;
        }
    }

    private _Patrons() {
    }

    public static synchronized int __init() {
        try {
            if (!isSupport()) {
                return ANDROID_VERSION_NOT_SUPPORT;
            }
            Patrons.PatronsConfig patronsConfig = config;
            int i__init = __init(true, patronsConfig.debuggable, patronsConfig.fixHuaweiBinderAbort);
            if (i__init != 0) {
                return i__init;
            }
            long currentRegionSpaceSize = getCurrentRegionSpaceSize() / 1048576;
            currentRegionSpaces = currentRegionSpaceSize;
            if (currentRegionSpaceSize > 0 && currentRegionSpaceSize <= 1024) {
                Patrons.PatronsConfig patronsConfig2 = config;
                if (currentRegionSpaceSize < patronsConfig2.lowerLimit) {
                    return LOWER_LIMIT_IS_TOO_SMALL;
                }
                if (patronsConfig2.auto) {
                    if (readVssSize() < 0) {
                        return ERROR_READ_VSS_FAILED;
                    }
                    toForeground();
                }
                readVssSize();
                return 0;
            }
            return HEAP_SIZE_IS_NOT_BIG_ENOUGH;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static native int __init(boolean z10, boolean z11, boolean z12);

    /* JADX INFO: Access modifiers changed from: private */
    public static void _start(int i10) {
        if (config.auto) {
            Timer timer = autoCheckVssTimer;
            if (timer != null) {
                timer.cancel();
                autoCheckVssTimer = null;
            }
            Timer timer2 = new Timer();
            autoCheckVssTimer = timer2;
            long j10 = ((long) i10) * 1000;
            timer2.schedule(new AutoCheckerTask(), j10, j10);
        }
    }

    private static void asyncWriteInitResultToFile(final Context context, final int i10) {
        new Thread(new Runnable() { // from class: com.alibaba.android.patronus._Patrons.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String str = context.getDir("patrons", 0).getAbsolutePath() + File.separator;
                    _Patrons.stringToFile(String.valueOf(i10), str + "code.txt");
                    if (i10 != 0) {
                        _Patrons.stringToFile(_Patrons.dumpNativeLogs(false), str + "msg.txt");
                    }
                } catch (Exception unused) {
                }
            }
        }).start();
    }

    public static native String dumpLogs(boolean z10);

    public static String dumpNativeLogs(boolean z10) {
        return NATIVE_LIB_LOADED ? dumpLogs(z10) : "can not dump logs without native libs";
    }

    public static native long getCurrentRegionSpaceSize();

    public static void inBackground() {
        Timer timer;
        if (!config.auto || (timer = autoCheckVssTimer) == null) {
            return;
        }
        timer.cancel();
        autoCheckVssTimer = null;
    }

    public static synchronized int init(Context context, Patrons.PatronsConfig patronsConfig) {
        int i__init;
        if (patronsConfig != null) {
            try {
                config = patronsConfig;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        config.toString();
        i__init = __init();
        if (config.recordInitResult && context != null) {
            asyncWriteInitResultToFile(context, i__init);
        }
        return i__init;
    }

    private static boolean isSupport() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 >= 26 && i10 <= 31 && !Process.is64Bit();
    }

    public static long readVssSize() {
        String lowerCase;
        long j10 = -1;
        try {
            FileInputStream fileInputStream = new FileInputStream("/proc/" + Process.myPid() + "/status");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
            do {
                String line = bufferedReader.readLine();
                if (line != null) {
                    lowerCase = line.toLowerCase();
                }
                fileInputStream.close();
                bufferedReader.close();
                return j10;
            } while (!lowerCase.contains("vmsize"));
            j10 = ((long) Integer.parseInt(numPattern.matcher(lowerCase).replaceAll(CodeInputView.EMPTY_TEXT).trim())) * 1024;
            fileInputStream.close();
            bufferedReader.close();
        } catch (Exception unused) {
        }
        return j10;
    }

    public static native boolean shrinkRegionSpace(int i10);

    /* JADX INFO: Access modifiers changed from: private */
    public static void stop() {
        inBackground();
        config.auto = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void stringToFile(String str, String str2) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
            try {
                fileOutputStream.write((str + "\n\n").getBytes());
                fileOutputStream.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void toForeground() {
        strictCount.set(0);
        _start(config.periodOfCheck);
    }
}
