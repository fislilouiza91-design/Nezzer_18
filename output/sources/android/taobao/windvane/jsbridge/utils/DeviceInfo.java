package android.taobao.windvane.jsbridge.utils;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import com.taobao.analysis.v3.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DeviceInfo {
    private static final FileFilter CPU_FILTER = new a();
    public static final int DEVICEINFO_UNKNOWN = -1;

    public static class a implements FileFilter {
        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            String name = file.getName();
            if (!name.startsWith("cpu")) {
                return false;
            }
            for (int i12 = 3; i12 < name.length(); i12++) {
                if (name.charAt(i12) < '0' || name.charAt(i12) > '9') {
                    return false;
                }
            }
            return true;
        }
    }

    private static int extractValue(byte[] bArr, int i12) {
        byte b12;
        byte b13;
        while (i12 < bArr.length && (b12 = bArr[i12]) != 10) {
            if (b12 >= 48 && b12 <= 57) {
                int i13 = i12 + 1;
                while (i13 < bArr.length && (b13 = bArr[i13]) >= 48 && b13 <= 57) {
                    i13++;
                }
                return Integer.parseInt(new String(bArr, 0, i12, i13 - i12));
            }
            i12++;
        }
        return -1;
    }

    public static int getCPUMaxFreqKHz() {
        int i12 = -1;
        for (int i13 = 0; i13 < getNumberOfCPUCores(); i13++) {
            try {
                File file = new File("/sys/devices/system/cpu/cpu" + i13 + "/cpufreq/cpuinfo_max_freq");
                if (file.exists()) {
                    byte[] bArr = new byte[128];
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        fileInputStream.read(bArr);
                        int i14 = 0;
                        while (true) {
                            byte b12 = bArr[i14];
                            if (b12 < 48 || b12 > 57 || i14 >= 128) {
                                break;
                            }
                            i14++;
                        }
                        int i15 = Integer.parseInt(new String(bArr, 0, i14));
                        if (i15 > i12) {
                            i12 = i15;
                        }
                    } catch (NumberFormatException unused) {
                    } catch (Throwable th2) {
                        fileInputStream.close();
                        throw th2;
                    }
                    fileInputStream.close();
                }
            } catch (IOException unused2) {
                return -1;
            }
        }
        if (i12 == -1) {
            FileInputStream fileInputStream2 = new FileInputStream("/proc/cpuinfo");
            try {
                int fileForValue = parseFileForValue("cpu MHz", fileInputStream2) * 1000;
                if (fileForValue > i12) {
                    i12 = fileForValue;
                }
            } finally {
                fileInputStream2.close();
            }
        }
        return i12;
    }

    private static ArrayList<Long> getCpuTime() {
        ArrayList<Long> arrayList = new ArrayList<>();
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile("/proc/stat", "r");
            while (true) {
                String line = randomAccessFile.readLine();
                if (line == null || !line.startsWith("cpu")) {
                    break;
                }
                String[] strArrSplit = line.split("\\s+");
                long j12 = Long.parseLong(strArrSplit[4]);
                arrayList.add(Long.valueOf(Long.parseLong(strArrSplit[1]) + Long.parseLong(strArrSplit[2]) + Long.parseLong(strArrSplit[3]) + Long.parseLong(strArrSplit[4]) + Long.parseLong(strArrSplit[6]) + Long.parseLong(strArrSplit[5]) + Long.parseLong(strArrSplit[7])));
                arrayList.add(Long.valueOf(j12));
            }
            randomAccessFile.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public static long getFreeMemorySize(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    public static int getNumberOfCPUCores() {
        try {
            return new File("/sys/devices/system/cpu/").listFiles(CPU_FILTER).length;
        } catch (NullPointerException | SecurityException unused) {
            return -1;
        }
    }

    public static float getProcessCpuRate() {
        ArrayList<Long> cpuTime = getCpuTime();
        if (cpuTime != null && cpuTime.size() >= 2) {
            float fLongValue = cpuTime.get(0).longValue();
            float fLongValue2 = cpuTime.get(1).longValue();
            try {
                Thread.sleep(360L);
            } catch (Exception unused) {
            }
            ArrayList<Long> cpuTime2 = getCpuTime();
            if (cpuTime2 != null && cpuTime2.size() >= 2) {
                float fLongValue3 = cpuTime2.get(0).longValue();
                return ((fLongValue3 - cpuTime2.get(1).longValue()) - (fLongValue - fLongValue2)) / (fLongValue3 - fLongValue);
            }
        }
        return 0.0f;
    }

    @TargetApi(16)
    public static long getTotalMemory(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    private static int parseFileForValue(String str, FileInputStream fileInputStream) {
        byte[] bArr = new byte[1024];
        try {
            int i12 = fileInputStream.read(bArr);
            int i13 = 0;
            while (i13 < i12) {
                byte b12 = bArr[i13];
                if (b12 == 10 || i13 == 0) {
                    if (b12 == 10) {
                        i13++;
                    }
                    for (int i14 = i13; i14 < i12; i14++) {
                        int i15 = i14 - i13;
                        if (bArr[i14] != str.charAt(i15)) {
                            break;
                        }
                        if (i15 == str.length() - 1) {
                            return extractValue(bArr, i14);
                        }
                    }
                }
                i13++;
            }
            return -1;
        } catch (IOException | NumberFormatException unused) {
            return -1;
        }
    }

    public long getTotalMemory() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
            String strTrim = "";
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    if (line.contains("MemTotal")) {
                        strTrim = line.split(Constants.Symbol.COLON)[1].trim();
                    }
                } else {
                    bufferedReader.close();
                    return Long.parseLong(strTrim.split(" ")[0].trim());
                }
            }
        } catch (IOException unused) {
            return 0L;
        }
    }
}
