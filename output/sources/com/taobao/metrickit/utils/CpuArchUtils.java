package com.taobao.metrickit.utils;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CpuArchUtils {
    public static final int BIT32 = 32;
    public static final int BIT64 = 64;
    public static final int UNKNOWN = -1;
    private static Application application = null;
    private static int currentRuntimeValue = -1;

    public static int getCpuArch() {
        if (getCurrentRuntimeCpuArchValue(application) == 64) {
            return 64;
        }
        return getCurrentCpuArchValue();
    }

    private static int getCpuArchValueFromApk(Context context) throws Throwable {
        Set<String> supportedAbis = getSupportedAbis(context.getApplicationInfo());
        if (Build.SUPPORTED_64_BIT_ABIS.length == 0) {
            return 32;
        }
        if (supportedAbis == null || supportedAbis.isEmpty()) {
            return 64;
        }
        for (String str : supportedAbis) {
            if ("arm64-v8a".endsWith(str) || "x86_64".equals(str) || "mips64".equals(str)) {
                return 64;
            }
        }
        return 32;
    }

    private static int getCpuArchValueFromNativeLibraryDir(String str) {
        if (str == null) {
            return -1;
        }
        File file = new File(str);
        if (!file.isDirectory()) {
            return -1;
        }
        String lowerCase = file.getName().toLowerCase();
        if (lowerCase.startsWith("arm64")) {
            return 64;
        }
        return lowerCase.equals("arm") ? 32 : -1;
    }

    private static int getCurrentCpuArchValue() {
        String str = Build.SUPPORTED_ABIS[0];
        if (str.toLowerCase().startsWith("arm64") || str.toLowerCase().startsWith("x86_64") || str.toLowerCase().startsWith("mips64")) {
            return 64;
        }
        return (str.toLowerCase().startsWith("armeabi") || str.toLowerCase().startsWith("armeabi-v7a") || str.toLowerCase().startsWith("x86")) ? 32 : -1;
    }

    private static int getCurrentRuntimeCpuArchValue(Context context) throws Throwable {
        int i12 = currentRuntimeValue;
        if (i12 != -1) {
            return i12;
        }
        int cpuArchValueFromNativeLibraryDir = getCpuArchValueFromNativeLibraryDir(context.getApplicationInfo().nativeLibraryDir);
        if (cpuArchValueFromNativeLibraryDir == -1) {
            cpuArchValueFromNativeLibraryDir = getCpuArchValueFromApk(context);
        }
        currentRuntimeValue = cpuArchValueFromNativeLibraryDir;
        return cpuArchValueFromNativeLibraryDir;
    }

    private static Set<String> getSupportedAbis(ApplicationInfo applicationInfo) throws Throwable {
        File parentFile;
        HashSet hashSet = new HashSet();
        hashSet.add(applicationInfo.sourceDir);
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr != null) {
            hashSet.addAll(Arrays.asList(strArr));
        }
        HashSet hashSet2 = new HashSet();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ZipFile zipFile = null;
            try {
                try {
                    ZipFile zipFile2 = new ZipFile((String) it.next());
                    try {
                        Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
                        while (enumerationEntries.hasMoreElements()) {
                            String name = enumerationEntries.nextElement().getName();
                            if (!name.contains("../") && (parentFile = new File(name).getParentFile()) != null && parentFile.getPath().startsWith("lib/")) {
                                hashSet2.add(parentFile.getName());
                            }
                        }
                        try {
                            zipFile2.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    } catch (IOException e13) {
                        e = e13;
                        zipFile = zipFile2;
                        e.printStackTrace();
                        if (zipFile != null) {
                            zipFile.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (IOException e14) {
                                e14.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException e15) {
                e = e15;
            }
        }
        return hashSet2;
    }

    public static void init(Application application2) {
        application = application2;
    }
}
