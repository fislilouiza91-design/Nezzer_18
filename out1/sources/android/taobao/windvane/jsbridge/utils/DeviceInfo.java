package android.taobao.windvane.jsbridge.utils;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.global.verifysdk.widget.CodeInputView;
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
            for (int i10 = 3; i10 < name.length(); i10++) {
                if (name.charAt(i10) < '0' || name.charAt(i10) > '9') {
                    return false;
                }
            }
            return true;
        }
    }

    private static int extractValue(byte[] bArr, int i10) {
        byte b10;
        byte b11;
        while (i10 < bArr.length && (b10 = bArr[i10]) != 10) {
            if (b10 >= 48 && b10 <= 57) {
                int i11 = i10 + 1;
                while (i11 < bArr.length && (b11 = bArr[i11]) >= 48 && b11 <= 57) {
                    i11++;
                }
                return Integer.parseInt(new String(bArr, 0, i10, i11 - i10));
            }
            i10++;
        }
        return -1;
    }

    public static int getCPUMaxFreqKHz() {
        int i10 = -1;
        for (int i11 = 0; i11 < getNumberOfCPUCores(); i11++) {
            try {
                File file = new File("/sys/devices/system/cpu/cpu" + i11 + "/cpufreq/cpuinfo_max_freq");
                if (file.exists()) {
                    byte[] bArr = new byte[128];
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        fileInputStream.read(bArr);
                        int i12 = 0;
                        while (true) {
                            byte b10 = bArr[i12];
                            if (b10 < 48 || b10 > 57 || i12 >= 128) {
                                break;
                            }
                            i12++;
                        }
                        int i13 = Integer.parseInt(new String(bArr, 0, i12));
                        if (i13 > i10) {
                            i10 = i13;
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
        if (i10 == -1) {
            FileInputStream fileInputStream2 = new FileInputStream("/proc/cpuinfo");
            try {
                int fileForValue = parseFileForValue("cpu MHz", fileInputStream2) * 1000;
                if (fileForValue > i10) {
                    i10 = fileForValue;
                }
            } finally {
                fileInputStream2.close();
            }
        }
        return i10;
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
                long j10 = Long.parseLong(strArrSplit[4]);
                arrayList.add(Long.valueOf(Long.parseLong(strArrSplit[1]) + Long.parseLong(strArrSplit[2]) + Long.parseLong(strArrSplit[3]) + Long.parseLong(strArrSplit[4]) + Long.parseLong(strArrSplit[6]) + Long.parseLong(strArrSplit[5]) + Long.parseLong(strArrSplit[7])));
                arrayList.add(Long.valueOf(j10));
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
            int i10 = fileInputStream.read(bArr);
            int i11 = 0;
            while (i11 < i10) {
                byte b10 = bArr[i11];
                if (b10 == 10 || i11 == 0) {
                    if (b10 == 10) {
                        i11++;
                    }
                    for (int i12 = i11; i12 < i10; i12++) {
                        int i13 = i12 - i11;
                        if (bArr[i12] != str.charAt(i13)) {
                            break;
                        }
                        if (i13 == str.length() - 1) {
                            return extractValue(bArr, i12);
                        }
                    }
                }
                i11++;
            }
            return -1;
        } catch (IOException | NumberFormatException unused) {
            return -1;
        }
    }

    public long getTotalMemory() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
            String strTrim = CodeInputView.EMPTY_TEXT;
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    if (line.contains("MemTotal")) {
                        strTrim = line.split(":")[1].trim();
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
