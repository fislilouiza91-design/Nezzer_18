package com.aliexpress.service.utils;

import android.content.Context;
import android.os.Environment;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class i {
    /* JADX WARN: Code duplicated, block: B:58:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[SYNTHETIC] */
    public static void a(File file, File file2) throws Exception {
        if (!file.exists()) {
            throw new NullPointerException("No source file!");
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        File file3 = new File(file2.getPath() + ".tmp");
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file3), 8192);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i12 = fileInputStream.read(bArr);
                        if (i12 == -1) {
                            break;
                        } else {
                            bufferedOutputStream2.write(bArr, 0, i12);
                        }
                    }
                    bufferedOutputStream2.flush();
                    if (file3.renameTo(file2)) {
                        try {
                            bufferedOutputStream2.close();
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                        fileInputStream.close();
                    } else {
                        try {
                            bufferedOutputStream2.close();
                        } catch (Exception e13) {
                            e13.printStackTrace();
                        }
                        fileInputStream.close();
                    }
                } catch (Exception e14) {
                    e = e14;
                    bufferedOutputStream = bufferedOutputStream2;
                    try {
                        e.printStackTrace();
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (Exception e15) {
                                e15.printStackTrace();
                            }
                        }
                        if (fileInputStream == null) {
                        } else {
                            fileInputStream.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (Exception e16) {
                                e16.printStackTrace();
                            }
                        }
                        if (fileInputStream != null) {
                            throw th;
                        }
                        try {
                            fileInputStream.close();
                            throw th;
                        } catch (Exception e17) {
                            e17.printStackTrace();
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedOutputStream = bufferedOutputStream2;
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                    if (fileInputStream != null) {
                        throw th;
                    }
                    fileInputStream.close();
                    throw th;
                }
            } catch (Exception e18) {
                e18.printStackTrace();
            }
        } catch (Exception e19) {
            e = e19;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    public static void b(File file) {
        if (file.isFile()) {
            file.delete();
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                file.delete();
                return;
            }
            for (File file2 : fileArrListFiles) {
                b(file2);
            }
            file.delete();
        }
    }

    public static void c(File file) {
        if (file.exists() && file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    file2.delete();
                } else {
                    c(file2);
                }
            }
            file.delete();
        }
    }

    public static long d(File file) {
        long jD = 0;
        if (file == null) {
            return 0L;
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return 0L;
        }
        for (int i12 = 0; i12 < fileArrListFiles.length; i12++) {
            jD = (fileArrListFiles[i12].isDirectory() ? d(fileArrListFiles[i12]) : fileArrListFiles[i12].length()) + jD;
        }
        return jD;
    }

    public static String e(Context context) {
        return Environment.getExternalStorageDirectory() + "/Android/data/" + context.getPackageName() + "/cache/temp";
    }
}
