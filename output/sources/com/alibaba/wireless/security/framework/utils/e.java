package com.alibaba.wireless.security.framework.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Process;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String[] f15137a = {"armeabi", "armeabi-v7a", "x86", "arm64-v8a", "x86_64"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f15138b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f15139c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f15140d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f15141e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f15142f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f15143g = false;

    private static String a() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static boolean b() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021  */
    public static boolean c(Context context) {
        boolean z12;
        if (f15138b) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                if (packageInfo != null) {
                    int i12 = packageInfo.applicationInfo.flags;
                    if ((i12 & 1) == 0 || (i12 & 128) != 0) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                } else {
                    z12 = false;
                }
            } catch (Throwable unused) {
            }
            f15139c = z12;
            f15138b = false;
        }
        return f15139c;
    }

    public static boolean d(Context context) {
        boolean z12;
        if (f15140d) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                z12 = (packageInfo == null || (packageInfo.applicationInfo.flags & 128) == 0) ? false : true;
            } catch (Throwable unused) {
            }
            f15141e = z12;
            f15140d = false;
        }
        return f15141e;
    }

    public static String a(Context context) {
        String strA = a();
        if (strA != null) {
            return strA;
        }
        try {
            int iMyPid = Process.myPid();
            if (context != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        String str = runningAppProcessInfo.processName;
                        if (str != null) {
                            return str;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    public static boolean b(Context context) {
        if (f15142f) {
            try {
                f15143g = a(context).equals(context.getPackageName());
                f15142f = false;
            } catch (Exception unused) {
            }
        }
        return f15143g;
    }

    public static String a(ClassLoader classLoader, String str) {
        if (classLoader == null || str == null || "".equals(str)) {
            return null;
        }
        String strA = a(classLoader, str, true);
        return strA == null ? a(classLoader, str, false) : strA;
    }

    private static String a(ClassLoader classLoader, String str, boolean z12) {
        if (classLoader == null) {
            return null;
        }
        try {
            Method method = z12 ? classLoader.getClass().getMethod("findLibrary", String.class) : classLoader.getClass().getDeclaredMethod("findLibrary", String.class);
            if (method == null) {
                return null;
            }
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            Object objInvoke = method.invoke(classLoader, str);
            if (objInvoke != null && (objInvoke instanceof String)) {
                return (String) objInvoke;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean a(String str, String str2, File file) throws Throwable {
        boolean zA;
        boolean z12 = false;
        z12 = false;
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(str);
                try {
                    try {
                        zA = false;
                        for (String str3 : f15137a) {
                            try {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("lib");
                                String str4 = File.separator;
                                sb2.append(str4);
                                sb2.append(str3);
                                sb2.append(str4);
                                sb2.append(str2);
                                ZipEntry entry = zipFile2.getEntry(sb2.toString());
                                if (entry != null && entry.getSize() != 0 && a.a(entry.getName())) {
                                    zA = a(zipFile2, entry, file);
                                }
                            } catch (IOException e12) {
                                e = e12;
                                z12 = zA;
                                zipFile = zipFile2;
                                FLOG.w("", e);
                                if (zipFile == null) {
                                    return z12;
                                }
                                zA = z12;
                                zipFile2 = zipFile;
                                zipFile2.close();
                                return zA;
                            }
                        }
                    } catch (IOException e13) {
                        e = e13;
                    }
                    try {
                        zipFile2.close();
                    } catch (IOException unused) {
                    }
                    return zA;
                } catch (Throwable th2) {
                    th = th2;
                    zipFile = zipFile2;
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException e14) {
                e = e14;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:87:0x00cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static boolean a(ZipFile zipFile, ZipEntry zipEntry, File file) throws Throwable {
        FileOutputStream fileOutputStream;
        File file2;
        FileOutputStream fileOutputStream2;
        InputStream inputStream;
        boolean zRenameTo = false;
        if (zipFile == null || zipEntry == null || file == null) {
            return false;
        }
        InputStream inputStream2 = null;
        fileOutputStream = null;
        fileOutputStream = null;
        inputStream2 = null;
        FileOutputStream fileOutputStream3 = null;
        FileOutputStream fileOutputStream4 = null;
        InputStream inputStream3 = null;
        try {
            file2 = new File(file.getAbsolutePath() + ".tmp." + Process.myPid());
            try {
                try {
                    if (file2.exists()) {
                        try {
                            file2.delete();
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = null;
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (Exception unused) {
                                }
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Exception unused2) {
                                }
                            }
                            file2.delete();
                            throw th;
                        }
                    }
                    InputStream inputStream4 = zipFile.getInputStream(zipEntry);
                    try {
                        FileOutputStream fileOutputStream5 = new FileOutputStream(file2);
                        try {
                            byte[] bArr = new byte[8192];
                            try {
                                try {
                                    while (true) {
                                        int i12 = inputStream4.read(bArr);
                                        if (i12 == -1) {
                                            break;
                                        }
                                        fileOutputStream5.write(bArr, 0, i12);
                                        fileOutputStream3 = fileOutputStream5;
                                        FileOutputStream fileOutputStream6 = fileOutputStream3;
                                        inputStream3 = inputStream4;
                                        fileOutputStream2 = fileOutputStream6;
                                        if (inputStream3 != null) {
                                            try {
                                                inputStream3.close();
                                            } catch (Exception unused3) {
                                            }
                                        }
                                        if (fileOutputStream2 != null) {
                                            try {
                                                fileOutputStream2.close();
                                            } catch (Exception unused4) {
                                            }
                                        }
                                        file2.delete();
                                        if (zRenameTo && file.exists() && file.length() > 0 && file.length() == zipEntry.getSize()) {
                                            return true;
                                        }
                                        return zRenameTo;
                                    }
                                    if (file.exists() && file.length() == zipEntry.getSize()) {
                                        zRenameTo = true;
                                    } else if (file2.exists() && file2.length() == zipEntry.getSize()) {
                                        file.delete();
                                        zRenameTo = file2.renameTo(file);
                                    }
                                } catch (Exception unused5) {
                                    inputStream4 = null;
                                    FileOutputStream fileOutputStream7 = fileOutputStream3;
                                    inputStream3 = inputStream4;
                                    fileOutputStream2 = fileOutputStream7;
                                    if (inputStream3 != null) {
                                        inputStream3.close();
                                    }
                                    if (fileOutputStream2 != null) {
                                        fileOutputStream2.close();
                                    }
                                }
                                fileOutputStream5.flush();
                                fileOutputStream5.close();
                            } catch (Exception unused6) {
                                inputStream4 = null;
                                fileOutputStream3 = fileOutputStream5;
                                FileOutputStream fileOutputStream8 = fileOutputStream3;
                                inputStream3 = inputStream4;
                                fileOutputStream2 = fileOutputStream8;
                                if (inputStream3 != null) {
                                    inputStream3.close();
                                }
                                if (fileOutputStream2 != null) {
                                    fileOutputStream2.close();
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                inputStream = null;
                                fileOutputStream4 = fileOutputStream5;
                                FileOutputStream fileOutputStream9 = fileOutputStream4;
                                inputStream2 = inputStream;
                                fileOutputStream = fileOutputStream9;
                                if (inputStream2 != null) {
                                    inputStream2.close();
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                file2.delete();
                                throw th;
                            }
                            inputStream4.close();
                        } catch (Exception unused7) {
                        } catch (Throwable th4) {
                            inputStream = inputStream4;
                            th = th4;
                        }
                    } catch (Exception unused8) {
                    } catch (Throwable th5) {
                        inputStream = inputStream4;
                        th = th5;
                    }
                } catch (Exception unused9) {
                }
            } catch (Throwable th6) {
                th = th6;
                inputStream = null;
            }
        } catch (Exception unused10) {
            fileOutputStream2 = null;
            file2 = null;
        } catch (Throwable th7) {
            th = th7;
            fileOutputStream = null;
            file2 = null;
        }
        file2.delete();
        if (zRenameTo) {
        }
        return zRenameTo;
    }
}
