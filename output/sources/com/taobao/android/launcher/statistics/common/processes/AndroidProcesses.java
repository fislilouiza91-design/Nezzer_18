package com.taobao.android.launcher.statistics.common.processes;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Process;
import com.taobao.analysis.v3.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AndroidProcesses {
    private static final int AID_READPROC = 3009;
    public static final String TAG = "AndroidProcesses";
    private static boolean loggingEnabled;

    public AndroidProcesses() {
        throw new AssertionError("no instances");
    }

    public static List<AndroidAppProcess> getRunningAppProcesses() {
        ArrayList arrayList = new ArrayList();
        for (File file : new File("/proc").listFiles()) {
            if (file.isDirectory()) {
                try {
                    int i12 = Integer.parseInt(file.getName());
                    try {
                        arrayList.add(new AndroidAppProcess(i12));
                    } catch (IOException e12) {
                        log(e12, "Error reading from /proc/%d.", Integer.valueOf(i12));
                    }
                } catch (AndroidAppProcess.NotAndroidAppProcessException | NumberFormatException unused) {
                }
            }
        }
        return arrayList;
    }

    public static List<AndroidAppProcess> getRunningForegroundApps(Context context) {
        int i12;
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = new File("/proc").listFiles();
        PackageManager packageManager = context.getPackageManager();
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                try {
                    int i13 = Integer.parseInt(file.getName());
                    try {
                        AndroidAppProcess androidAppProcess = new AndroidAppProcess(i13);
                        if (androidAppProcess.foreground && (((i12 = androidAppProcess.uid) < 1000 || i12 > 9999) && !androidAppProcess.name.contains(Constants.Symbol.COLON) && packageManager.getLaunchIntentForPackage(androidAppProcess.getPackageName()) != null)) {
                            arrayList.add(androidAppProcess);
                        }
                    } catch (IOException e12) {
                        log(e12, "Error reading from /proc/%d.", Integer.valueOf(i13));
                    }
                } catch (AndroidAppProcess.NotAndroidAppProcessException | NumberFormatException unused) {
                }
            }
        }
        return arrayList;
    }

    public static List<AndroidProcess> getRunningProcesses() {
        ArrayList arrayList = new ArrayList();
        for (File file : new File("/proc").listFiles()) {
            if (file.isDirectory()) {
                try {
                    int i12 = Integer.parseInt(file.getName());
                    try {
                        arrayList.add(new AndroidProcess(i12));
                    } catch (IOException e12) {
                        log(e12, "Error reading from /proc/%d.", Integer.valueOf(i12));
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return arrayList;
    }

    public static boolean isLoggingEnabled() {
        return loggingEnabled;
    }

    public static boolean isMyProcessInTheForeground() {
        try {
            return new AndroidAppProcess(Process.myPid()).foreground;
        } catch (Exception e12) {
            log(e12, "Error finding our own process", new Object[0]);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0069 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    public static boolean isProcessInfoHidden() throws Throwable {
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/mounts"));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            bufferedReader2.close();
                            break;
                        }
                        String[] strArrSplit = line.split("\\s+");
                        if (strArrSplit.length == 6 && strArrSplit[1].equals("/proc")) {
                            boolean z12 = strArrSplit[3].contains("hidepid=1") || strArrSplit[3].contains("hidepid=2");
                            try {
                                bufferedReader2.close();
                            } catch (IOException unused) {
                            }
                            return z12;
                        }
                    } catch (IOException unused2) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (Process.getUidForName("readproc") == AID_READPROC) {
                            return true;
                        }
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                }
            } catch (IOException unused4) {
            }
        } catch (IOException unused5) {
        } catch (Throwable th3) {
            th = th3;
        }
        if (Process.getUidForName("readproc") == AID_READPROC) {
            return true;
        }
        return false;
    }

    public static void log(String str, Object... objArr) {
        if (!loggingEnabled || objArr.length == 0) {
            return;
        }
        String.format(str, objArr);
    }

    public static void setLoggingEnabled(boolean z12) {
        loggingEnabled = z12;
    }

    public static void log(Throwable th2, String str, Object... objArr) {
        if (!loggingEnabled || objArr.length == 0) {
            return;
        }
        String.format(str, objArr);
    }
}
