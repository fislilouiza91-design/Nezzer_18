package com.taobao.monitor.performance.cpu;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.taobao.monitor.performance.common.IOUtil;
import com.taobao.monitor.performance.trace.PerfTrace;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CpuUsageTracker {
    private static String[] CPU_RUNNING_TIME_PATHS = null;
    private static final String TAG = "CpuUsageTracker";
    private static final ThreadLocal<byte[]> BUFFER_REF = new ThreadLocal<>();
    private static final long SLOT = 1000 / LinuxTaskTracker.getJiffyHz();
    private static final Set<String> CPU_IDLES_PATHS = new HashSet();
    private static int CPU_CORE_NUM = -1;

    static {
        CPU_RUNNING_TIME_PATHS = new String[0];
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/cpufreq").listFiles(new a());
            CPU_RUNNING_TIME_PATHS = new String[fileArrListFiles.length];
            for (int i12 = 0; i12 < fileArrListFiles.length; i12++) {
                CPU_RUNNING_TIME_PATHS[i12] = fileArrListFiles[i12].getPath() + "/stats/time_in_state";
            }
            for (int i13 = 0; i13 < CpuInfo.getNumberOfCPUCores(); i13++) {
                for (File file : new File("/sys/devices/system/cpu/cpu" + i13 + "/cpuidle").listFiles(new b())) {
                    CPU_IDLES_PATHS.add(file.getPath() + "/time");
                }
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public static int getCpuNum() {
        int i12 = CPU_CORE_NUM;
        if (i12 > 0) {
            return i12;
        }
        try {
            int length = new File("/sys/devices/system/cpu/").listFiles(new FileFilter() { // from class: com.taobao.monitor.performance.cpu.CpuUsageTracker.1
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    String name = file.getName();
                    if (!name.startsWith("cpu")) {
                        return false;
                    }
                    for (int i13 = 3; i13 < name.length(); i13++) {
                        if (name.charAt(i13) < '0' || name.charAt(i13) > '9') {
                            return false;
                        }
                    }
                    return true;
                }
            }).length;
        } catch (Exception unused) {
            Runtime.getRuntime().availableProcessors();
        }
        return CPU_CORE_NUM;
    }

    @NonNull
    public static long[] getCpuTime() throws Throwable {
        if (Build.VERSION.SDK_INT < 27) {
            return getCpuTimeLowVersion();
        }
        long idleTimeApi27 = getIdleTimeApi27();
        long runningTimeApi27 = getRunningTimeApi27();
        return (idleTimeApi27 <= 0 || runningTimeApi27 <= 0) ? new long[]{0, 0} : new long[]{runningTimeApi27 + idleTimeApi27, idleTimeApi27};
    }

    @NonNull
    private static long[] getCpuTimeLowVersion() throws Throwable {
        PerfTrace.beginSection("CpuUsageCollector.getCpuTimeLowVersion");
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile("/proc/stat", "r");
                try {
                    byte[] localBuffers = getLocalBuffers();
                    FileParser fileParser = new FileParser(localBuffers, randomAccessFile2.read(localBuffers));
                    fileParser.reset();
                    fileParser.skipSpaces();
                    long number = fileParser.readNumber();
                    fileParser.skipSpaces();
                    long number2 = fileParser.readNumber();
                    fileParser.skipSpaces();
                    long number3 = fileParser.readNumber();
                    fileParser.skipSpaces();
                    long number4 = fileParser.readNumber();
                    fileParser.skipSpaces();
                    long number5 = fileParser.readNumber();
                    fileParser.skipSpaces();
                    long number6 = fileParser.readNumber();
                    fileParser.skipSpaces();
                    long number7 = fileParser.readNumber();
                    fileParser.skipSpaces();
                    long number8 = fileParser.readNumber();
                    fileParser.skipSpaces();
                    long number9 = number + number2 + number3 + number4 + number5 + number6 + number7 + number8 + fileParser.readNumber();
                    long j12 = SLOT;
                    long[] jArr = {number9 * j12, number4 * j12};
                    IOUtil.closeQuietly(randomAccessFile2);
                    PerfTrace.endSection();
                    return jArr;
                } catch (Exception e12) {
                    e = e12;
                    randomAccessFile = randomAccessFile2;
                    PerfLog.log(TAG, e.toString());
                    IOUtil.closeQuietly(randomAccessFile);
                    PerfTrace.endSection();
                    return new long[]{0, 0};
                } catch (Throwable th2) {
                    th = th2;
                    randomAccessFile = randomAccessFile2;
                    IOUtil.closeQuietly(randomAccessFile);
                    PerfTrace.endSection();
                    throw th;
                }
            } catch (Exception e13) {
                e = e13;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @RequiresApi(27)
    private static long getIdleTimeApi27() throws Throwable {
        PerfTrace.beginSection("CpuUsageCollector.idle");
        byte[] localBuffers = getLocalBuffers();
        Iterator<String> it = CPU_IDLES_PATHS.iterator();
        long j12 = 0;
        while (it.hasNext()) {
            RandomAccessFile randomAccessFile = null;
            try {
                try {
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(it.next(), "r");
                    try {
                        int i12 = randomAccessFile2.read(localBuffers);
                        long j13 = 0;
                        for (int i13 = 0; i13 < i12; i13++) {
                            char c12 = (char) localBuffers[i13];
                            if (c12 > '9' || c12 < '0') {
                                break;
                            }
                            j13 = (j13 * 10) + ((long) (c12 - '0'));
                        }
                        j12 += j13;
                        IOUtil.closeQuietly(randomAccessFile2);
                    } catch (Exception e12) {
                        e = e12;
                        randomAccessFile = randomAccessFile2;
                        e.printStackTrace();
                        IOUtil.closeQuietly(randomAccessFile);
                    } catch (Throwable th2) {
                        th = th2;
                        randomAccessFile = randomAccessFile2;
                        IOUtil.closeQuietly(randomAccessFile);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e13) {
                e = e13;
            }
        }
        long j14 = j12 / 1000;
        PerfTrace.endSection();
        return j14;
    }

    private static byte[] getLocalBuffers() {
        ThreadLocal<byte[]> threadLocal = BUFFER_REF;
        if (threadLocal.get() == null) {
            threadLocal.set(new byte[1024]);
        }
        return threadLocal.get();
    }

    @RequiresApi(27)
    private static long getRunningTimeApi27() throws Throwable {
        PerfTrace.beginSection("ProcessCpuTracker.readPolicy");
        byte[] localBuffers = getLocalBuffers();
        long number = 0;
        for (String str : CPU_RUNNING_TIME_PATHS) {
            RandomAccessFile randomAccessFile = null;
            try {
                try {
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(new File(str), "r");
                    try {
                        int i12 = randomAccessFile2.read(localBuffers);
                        if (i12 <= 0) {
                            PerfLog.log(TAG, "read file siz == 0: " + str);
                        } else {
                            FileParser fileParser = new FileParser(localBuffers, i12);
                            fileParser.reset();
                            fileParser.skipSpaces();
                            while (fileParser.hasNext()) {
                                PerfTrace.beginSection("CpuUsageCollector.readLine");
                                number += fileParser.readNumber();
                                fileParser.skipSpaces();
                                PerfTrace.endSection();
                            }
                        }
                        IOUtil.closeQuietly(randomAccessFile2);
                    } catch (IOException e12) {
                        e = e12;
                        randomAccessFile = randomAccessFile2;
                        e.printStackTrace();
                        IOUtil.closeQuietly(randomAccessFile);
                    } catch (IllegalArgumentException e13) {
                        e = e13;
                        randomAccessFile = randomAccessFile2;
                        e.printStackTrace();
                        IOUtil.closeQuietly(randomAccessFile);
                    } catch (SecurityException e14) {
                        e = e14;
                        randomAccessFile = randomAccessFile2;
                        e.printStackTrace();
                        IOUtil.closeQuietly(randomAccessFile);
                    } catch (Throwable th2) {
                        th = th2;
                        randomAccessFile = randomAccessFile2;
                        IOUtil.closeQuietly(randomAccessFile);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException e15) {
                e = e15;
            } catch (IllegalArgumentException e16) {
                e = e16;
            } catch (SecurityException e17) {
                e = e17;
            }
        }
        long j12 = number * 10;
        PerfTrace.endSection();
        return j12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$static$0(File file) {
        String name = file.getName();
        if (!name.startsWith("policy")) {
            return false;
        }
        for (int i12 = 6; i12 < name.length(); i12++) {
            if (!Character.isDigit(name.charAt(i12))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$static$1(File file) {
        String name = file.getName();
        if (!name.startsWith("state")) {
            return false;
        }
        for (int i12 = 5; i12 < name.length(); i12++) {
            if (!Character.isDigit(name.charAt(i12))) {
                return false;
            }
        }
        return true;
    }
}
