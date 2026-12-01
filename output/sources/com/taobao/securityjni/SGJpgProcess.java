package com.taobao.securityjni;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.AssetManager;
import android.os.Process;
import androidx.annotation.NonNull;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SGJpgProcess {
    private static String[] DEFAULT_FILES = {"res/drawable/yw_1222.jpg", "res/drawable/yw_1222_mwua.jpg", "res/drawable/yw_1222_sharetoken.jpg"};
    private static String FINISHED_FILE_NAME = "SGJpgProcessFinished";
    private static String JPG_DIR_PREFIX = "jpgs_";
    private static String JPG_PREFIX = "yw_1222";
    private static String ROOT_FOLDER = "SGLib";
    private static final String TAG = "SG_Compatible";
    private static Method sOpenNonAssetMethod;
    private static boolean sOpenNonAssetMethodFetched;
    private Context ctx;

    public SGJpgProcess(Context context) {
        this.ctx = context;
    }

    private boolean deleteDir(File file) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            String[] list = file.list();
            for (int i12 = 0; list != null && i12 < list.length; i12++) {
                if (!deleteDir(new File(file, list[i12]))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    private void fetchOpenNonAssetMethod() {
        if (sOpenNonAssetMethodFetched) {
            return;
        }
        try {
            Method declaredMethod = AssetManager.class.getDeclaredMethod("openNonAsset", String.class);
            sOpenNonAssetMethod = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
        sOpenNonAssetMethodFetched = true;
    }

    private static String getProcessName(Context context) {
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

    private boolean isMainProcess() {
        try {
            return getProcessName(this.ctx).equals(this.ctx.getPackageName());
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean isPathSecurityValid(String str) {
        return !Pattern.compile("\\S*(\\.\\.)+(%)*\\S*").matcher(str).find();
    }

    private boolean unzipByAssetManager(String str, String str2, String[] strArr) throws Throwable {
        int iIndexOf;
        FileOutputStream fileOutputStream;
        for (String str3 : strArr) {
            if (isPathSecurityValid(str3) && (iIndexOf = str3.indexOf(str2)) >= 0) {
                try {
                    InputStream inputStreamOpenNonAsset = openNonAsset(this.ctx.getAssets(), str3);
                    if (inputStreamOpenNonAsset == null) {
                        return false;
                    }
                    String strSubstring = str3.substring(iIndexOf);
                    BufferedOutputStream bufferedOutputStream = null;
                    try {
                        int iAvailable = inputStreamOpenNonAsset.available();
                        fileOutputStream = new FileOutputStream(new File(str, strSubstring));
                        try {
                            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream);
                            try {
                                byte[] bArr = new byte[iAvailable];
                                int i12 = 0;
                                while (i12 < iAvailable) {
                                    int i13 = inputStreamOpenNonAsset.read(bArr);
                                    if (i13 == -1) {
                                        break;
                                    }
                                    bufferedOutputStream2.write(bArr, 0, i13);
                                    i12 += i13;
                                }
                                if (i12 != iAvailable) {
                                    try {
                                        bufferedOutputStream2.flush();
                                        bufferedOutputStream2.close();
                                        fileOutputStream.close();
                                    } catch (Exception unused) {
                                    }
                                    return false;
                                }
                                try {
                                    bufferedOutputStream2.flush();
                                    bufferedOutputStream2.close();
                                    fileOutputStream.close();
                                } catch (Exception unused2) {
                                    return false;
                                }
                            } catch (Exception unused3) {
                                bufferedOutputStream = bufferedOutputStream2;
                                try {
                                    bufferedOutputStream.flush();
                                    bufferedOutputStream.close();
                                    fileOutputStream.close();
                                } catch (Exception unused4) {
                                }
                                return false;
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedOutputStream = bufferedOutputStream2;
                                try {
                                    bufferedOutputStream.flush();
                                    bufferedOutputStream.close();
                                    fileOutputStream.close();
                                    throw th;
                                } catch (Exception unused5) {
                                    return false;
                                }
                            }
                        } catch (Exception unused6) {
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception unused7) {
                        fileOutputStream = null;
                    } catch (Throwable th4) {
                        th = th4;
                        fileOutputStream = null;
                    }
                } catch (Exception unused8) {
                    if (str3.indexOf("sharetoken") == -1) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private boolean unzipByPrefix(String str, String str2, String str3, String[] strArr) throws Throwable {
        ZipEntry entry;
        int iIndexOf;
        FileOutputStream fileOutputStream;
        if (strArr != null) {
            try {
                if (strArr.length > 0) {
                    ZipFile zipFile = new ZipFile(str);
                    for (String str4 : strArr) {
                        if (isPathSecurityValid(str4) && (entry = zipFile.getEntry(str4)) != null && (iIndexOf = str4.indexOf(str3)) >= 0) {
                            InputStream inputStream = zipFile.getInputStream(entry);
                            int size = (int) entry.getSize();
                            String strSubstring = str4.substring(iIndexOf);
                            BufferedOutputStream bufferedOutputStream = null;
                            try {
                                fileOutputStream = new FileOutputStream(new File(str2, strSubstring));
                                try {
                                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream, size);
                                    try {
                                        byte[] bArr = new byte[size];
                                        int i12 = 0;
                                        while (i12 < size) {
                                            int i13 = inputStream.read(bArr);
                                            if (i13 == -1) {
                                                break;
                                            }
                                            bufferedOutputStream2.write(bArr, 0, i13);
                                            i12 += i13;
                                        }
                                        if (i12 != size) {
                                            try {
                                                bufferedOutputStream2.flush();
                                                bufferedOutputStream2.close();
                                                fileOutputStream.close();
                                            } catch (Exception unused) {
                                            }
                                            return false;
                                        }
                                        try {
                                            bufferedOutputStream2.flush();
                                            bufferedOutputStream2.close();
                                            fileOutputStream.close();
                                        } catch (Exception unused2) {
                                        }
                                    } catch (Exception unused3) {
                                        bufferedOutputStream = bufferedOutputStream2;
                                        try {
                                            bufferedOutputStream.flush();
                                            bufferedOutputStream.close();
                                            fileOutputStream.close();
                                        } catch (Exception unused4) {
                                        }
                                        return false;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bufferedOutputStream = bufferedOutputStream2;
                                        try {
                                            bufferedOutputStream.flush();
                                            bufferedOutputStream.close();
                                            fileOutputStream.close();
                                        } catch (Exception unused5) {
                                        }
                                        throw th;
                                    }
                                } catch (Exception unused6) {
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (Exception unused7) {
                                fileOutputStream = null;
                            } catch (Throwable th4) {
                                th = th4;
                                fileOutputStream = null;
                            }
                        }
                    }
                    return true;
                }
            } catch (IOException unused8) {
            }
        }
        return false;
    }

    private boolean writeEmptyFile(File file) throws Throwable {
        FileOutputStream fileOutputStream = null;
        if (file == null) {
            throw null;
        }
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file.getAbsolutePath());
            try {
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused) {
                }
                return true;
            } catch (IOException e12) {
                e = e12;
                fileOutputStream = fileOutputStream2;
                e.printStackTrace();
                try {
                    fileOutputStream.close();
                    return false;
                } catch (IOException unused2) {
                    return false;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
            }
        } catch (IOException e13) {
            e = e13;
        }
        try {
            fileOutputStream.close();
        } catch (IOException unused3) {
        }
        throw th;
    }

    public InputStream openNonAsset(@NonNull AssetManager assetManager, @NonNull String str) {
        fetchOpenNonAssetMethod();
        Method method = sOpenNonAssetMethod;
        if (method == null) {
            return null;
        }
        try {
            return (InputStream) method.invoke(assetManager, str);
        } catch (IllegalAccessException unused) {
            return null;
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12.getCause());
        }
    }

    public boolean unzipFinished() {
        return unzipFinished(DEFAULT_FILES);
    }

    public boolean unzipFinished(String[] strArr) {
        try {
            if (this.ctx != null && isMainProcess()) {
                String absolutePath = this.ctx.getDir(ROOT_FOLDER, 0).getAbsolutePath();
                String str = this.ctx.getApplicationInfo().sourceDir;
                String str2 = null;
                if (str != null) {
                    File file = new File(str);
                    if (file.exists()) {
                        str2 = absolutePath + "/app_" + (file.lastModified() / 1000);
                    }
                    File file2 = new File(str2);
                    if (!file2.exists()) {
                        file2.mkdir();
                    }
                    str2 = str2 + "/pre_unzip_jpgs";
                    File file3 = new File(str2);
                    if (!file3.exists()) {
                        file3.mkdir();
                    }
                }
                File file4 = new File(str2, FINISHED_FILE_NAME);
                if (file4.exists()) {
                    return true;
                }
                if (unzipByAssetManager(str2, JPG_PREFIX, strArr) || unzipByPrefix(str, str2, JPG_PREFIX, strArr)) {
                    return writeEmptyFile(file4);
                }
                return false;
            }
            return false;
        } catch (Exception e12) {
            e12.printStackTrace();
            return false;
        }
    }
}
