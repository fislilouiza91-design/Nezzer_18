package com.taobao.pexode.common;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.taobao.windvane.extra.uc.i;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SoInstallMgrSdk {
    static Context sContext;

    public static void init(Context context) {
        sContext = context;
    }

    public static boolean loadBackup(String str, int i12) {
        boolean z12;
        String strTargetSoFile = targetSoFile(str, i12);
        File file = new File(strTargetSoFile);
        if (file.exists()) {
            try {
                System.load(strTargetSoFile);
                z12 = true;
            } catch (Throwable unused) {
                file.delete();
                z12 = false;
            }
        } else {
            z12 = false;
        }
        if (z12 || NdkCore.isCpuAbiSupported("mips") || NdkCore.isCpuAbiSupported("x86")) {
            return z12;
        }
        try {
            return unzipTargetAndLoad(str, i12);
        } catch (IOException e12) {
            e12.printStackTrace();
            return z12;
        }
    }

    public static String targetSoFile(String str, int i12) {
        String path;
        Context context = sContext;
        if (context == null) {
            return "";
        }
        File filesDir = context.getFilesDir();
        if (filesDir == null) {
            path = "/data/data/" + sContext.getPackageName() + "/files";
        } else {
            path = filesDir.getPath();
        }
        return path + "/lib" + str + "_bk_" + i12 + ".so";
    }

    public static boolean unzipTargetAndLoad(String str, int i12) throws Throwable {
        FileOutputStream fileOutputStream;
        if (sContext == null) {
            return false;
        }
        String strB = i.b("lib/armeabi/lib", str, ".so");
        String strTargetSoFile = targetSoFile(str, i12);
        ApplicationInfo applicationInfo = sContext.getApplicationInfo();
        ZipFile zipFile = new ZipFile(applicationInfo != null ? applicationInfo.sourceDir : "");
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            if (zipEntryNextElement.getName().startsWith(strB)) {
                InputStream inputStream = null;
                try {
                    File file = new File(strTargetSoFile);
                    if (file.exists()) {
                        file.delete();
                    }
                    InputStream inputStream2 = zipFile.getInputStream(zipEntryNextElement);
                    try {
                        fileOutputStream = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[1024];
                            int i13 = 0;
                            while (true) {
                                int i14 = inputStream2.read(bArr);
                                if (i14 > 0) {
                                    fileOutputStream.write(bArr, 0, i14);
                                    i13 += i14;
                                } else {
                                    try {
                                        break;
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            inputStream2.close();
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused2) {
                            }
                            try {
                                zipFile.close();
                            } catch (Exception unused3) {
                            }
                            if (i13 > 0) {
                                try {
                                    System.load(strTargetSoFile);
                                    return true;
                                } catch (Throwable th2) {
                                    th2.printStackTrace();
                                }
                            }
                            return false;
                        } catch (Throwable th3) {
                            th = th3;
                            inputStream = inputStream2;
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Exception unused4) {
                                }
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Exception unused5) {
                                }
                            }
                            try {
                                zipFile.close();
                                throw th;
                            } catch (Exception unused6) {
                                throw th;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        fileOutputStream = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    fileOutputStream = null;
                }
            }
        }
        return false;
    }
}
