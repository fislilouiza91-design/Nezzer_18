package com.taobao.monitor.performance.cpu;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CpuInfo {
    private static final FileFilter CPU_FILTER = new FileFilter() { // from class: com.taobao.monitor.performance.cpu.CpuInfo.1
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            String name = file.getName();
            if (!name.startsWith("cpu")) {
                return false;
            }
            for (int i12 = 3; i12 < name.length(); i12++) {
                if (!Character.isDigit(name.charAt(i12))) {
                    return false;
                }
            }
            return true;
        }
    };
    public static final int DEVICEINFO_UNKNOWN = -1;
    private static transient Integer sNumberOfCPUCores;

    private static int extractValue(byte[] bArr, int i12) {
        byte b12;
        while (i12 < bArr.length && (b12 = bArr[i12]) != 10) {
            if (Character.isDigit(b12)) {
                int i13 = i12 + 1;
                while (i13 < bArr.length && Character.isDigit(bArr[i13])) {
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
                if (file.exists() && file.canRead()) {
                    byte[] bArr = new byte[128];
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        fileInputStream.read(bArr);
                        int i14 = 0;
                        while (Character.isDigit(bArr[i14]) && i14 < 128) {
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

    private static int getCoresFromCPUFileList() {
        return new File("/sys/devices/system/cpu/").listFiles(CPU_FILTER).length;
    }

    private static int getCoresFromFileInfo(String str) throws Throwable {
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2));
                String line = bufferedReader.readLine();
                bufferedReader.close();
                int coresFromFileString = getCoresFromFileString(line);
                try {
                    fileInputStream2.close();
                } catch (IOException unused) {
                }
                return coresFromFileString;
            } catch (IOException unused2) {
                fileInputStream = fileInputStream2;
                if (fileInputStream == null) {
                    return -1;
                }
                try {
                    fileInputStream.close();
                    return -1;
                } catch (IOException unused3) {
                    return -1;
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static int getCoresFromFileString(String str) {
        if (str == null || !str.matches("0-[\\d]+$")) {
            return -1;
        }
        return Integer.valueOf(str.substring(2)).intValue() + 1;
    }

    public static int getNumberOfCPUCores() {
        Integer num = sNumberOfCPUCores;
        if (num != null) {
            return num.intValue();
        }
        int coresFromCPUFileList = -1;
        try {
            int coresFromFileInfo = getCoresFromFileInfo("/sys/devices/system/cpu/possible");
            if (coresFromFileInfo == -1) {
                coresFromFileInfo = getCoresFromFileInfo("/sys/devices/system/cpu/present");
            }
            coresFromCPUFileList = coresFromFileInfo == -1 ? getCoresFromCPUFileList() : coresFromFileInfo;
        } catch (NullPointerException | SecurityException unused) {
        }
        sNumberOfCPUCores = Integer.valueOf(coresFromCPUFileList);
        return coresFromCPUFileList;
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
}
