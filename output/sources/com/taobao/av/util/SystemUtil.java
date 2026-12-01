package com.taobao.av.util;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SystemUtil {
    private static final String[] BLACK_LIST_OF_FOCUS_MODE_CHANGE = {"GT-I9500"};
    public static HashSet<String> CAMERA_FACING_OPPOSITE_MODELS = new HashSet<>(Arrays.asList("MI 2S"));
    public static Application sApplication;
    private static String sModel;

    private static long getAvailMemory(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.availMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }

    public static String getBuildModel() {
        String str = sModel;
        if (str != null) {
            return str;
        }
        String str2 = Build.MODEL;
        sModel = str2;
        return str2;
    }

    public static int getCameraFacingBack() {
        return !CAMERA_FACING_OPPOSITE_MODELS.contains(getBuildModel()) ? 0 : 1;
    }

    public static int getCameraFacingFront() {
        return !CAMERA_FACING_OPPOSITE_MODELS.contains(getBuildModel()) ? 1 : 0;
    }

    private static String getCpuName() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
            String[] strArrSplit = bufferedReader.readLine().split(":\\s+", 2);
            for (int i12 = 0; i12 < strArrSplit.length; i12++) {
            }
            bufferedReader.close();
            return strArrSplit[1];
        } catch (FileNotFoundException e12) {
            e12.printStackTrace();
            return null;
        } catch (IOException e13) {
            e13.printStackTrace();
            return null;
        }
    }

    private static int getCpuNum() {
        return Runtime.getRuntime().availableProcessors();
    }

    private static String getCurCpuFreq() {
        String strTrim = "N/A";
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq"));
            strTrim = bufferedReader.readLine().trim();
            bufferedReader.close();
            return strTrim;
        } catch (FileNotFoundException e12) {
            e12.printStackTrace();
            return strTrim;
        } catch (IOException e13) {
            e13.printStackTrace();
            return strTrim;
        }
    }

    private static long getMaxCpuFreq() {
        String str;
        try {
            InputStream inputStream = new ProcessBuilder("/system/bin/cat", "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq").start().getInputStream();
            byte[] bArr = new byte[24];
            str = "";
            while (inputStream.read(bArr) != -1) {
                str = str + new String(bArr);
            }
            inputStream.close();
        } catch (IOException e12) {
            e12.printStackTrace();
            str = "N/A";
        }
        try {
            return Integer.valueOf(str.trim()).intValue() / 1024;
        } catch (Exception unused) {
            return 0L;
        }
    }

    private static String getMinCpuFreq() {
        String str;
        try {
            InputStream inputStream = new ProcessBuilder("/system/bin/cat", "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq").start().getInputStream();
            byte[] bArr = new byte[24];
            str = "";
            while (inputStream.read(bArr) != -1) {
                str = str + new String(bArr);
            }
            inputStream.close();
        } catch (IOException e12) {
            e12.printStackTrace();
            str = "N/A";
        }
        return str.trim();
    }

    private static int getNumCores() {
        try {
            return new File("/sys/devices/system/cpu/").listFiles(new FileFilter() { // from class: com.taobao.av.util.SystemUtil.1CpuFilter
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    return Pattern.matches("cpu[0-9]", file.getName());
                }
            }).length;
        } catch (Exception e12) {
            e12.printStackTrace();
            return 1;
        }
    }

    @TargetApi(16)
    public static long getTotalMemory(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }

    private static long getTotalMemoryOld() {
        long jIntValue = 0;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
            for (String str : bufferedReader.readLine().split(" ")) {
                if (str != null && !str.equals("")) {
                    try {
                        jIntValue = Integer.valueOf(str).intValue() / 1024;
                        break;
                    } catch (Exception unused) {
                        continue;
                    }
                }
            }
            bufferedReader.close();
        } catch (IOException unused2) {
        }
        return jIntValue;
    }

    public static boolean isApkDebugable() {
        Application application = sApplication;
        if (application == null) {
            return false;
        }
        try {
            return (application.getApplicationInfo().flags & 2) != 0;
        } catch (Exception e12) {
            e12.printStackTrace();
            return false;
        }
    }

    public static boolean isArmV7CpuType() {
        String str = Build.CPU_ABI;
        return !TextUtils.isEmpty(str) && str.contains("armeabi-v7a");
    }

    public static boolean isLowPhone(Context context) {
        return getNumCores() < 2 || getTotalMemory(context) < 800;
    }

    public static boolean isMobileInFocusModeBlackList() {
        for (String str : BLACK_LIST_OF_FOCUS_MODE_CHANGE) {
            String str2 = Build.MODEL;
            if (TextUtils.isEmpty(str2)) {
                return false;
            }
            if (str2.contains(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isSpecialMobileType() {
        String str = Build.MODEL;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals("ZTE U930") || str.contains("GT-S7568") || str.contains("HUAWEI C8816");
    }
}
