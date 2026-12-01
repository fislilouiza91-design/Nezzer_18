package com.taobao.metrickit.utils;

import android.text.TextUtils;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FileUtils {
    public static String getStrFromFile(String str) {
        return getStrFromFile(new File(str));
    }

    public static boolean writeTo(String str, String str2, boolean z12) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        BufferedWriter bufferedWriter = null;
        try {
            try {
                File file = new File(str);
                if (!file.exists()) {
                    if (!file.getParentFile().exists()) {
                        file.getParentFile().mkdirs();
                    }
                    file.createNewFile();
                }
                BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(str, z12));
                try {
                    bufferedWriter2.write(str2);
                    bufferedWriter2.close();
                    try {
                        bufferedWriter2.close();
                        return true;
                    } catch (IOException e12) {
                        e12.printStackTrace();
                        return true;
                    }
                } catch (Exception e13) {
                    e = e13;
                    bufferedWriter = bufferedWriter2;
                    e.printStackTrace();
                    if (bufferedWriter != null) {
                        try {
                            bufferedWriter.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = bufferedWriter2;
                    if (bufferedWriter != null) {
                        try {
                            bufferedWriter.close();
                        } catch (IOException e15) {
                            e15.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e16) {
            e = e16;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x003a A[Catch: IOException -> 0x002c, TRY_ENTER, TRY_LEAVE, TryCatch #5 {IOException -> 0x002c, blocks: (B:15:0x0028, B:25:0x003a), top: B:39:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0024: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:12:0x0024 */
    public static String getStrFromFile(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        String str = null;
        str = null;
        str = null;
        FileInputStream fileInputStream3 = null;
        try {
            try {
                try {
                    if (!file.exists()) {
                        return null;
                    }
                    fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[fileInputStream.available()];
                        str = fileInputStream.read(bArr) != -1 ? new String(bArr, "UTF-8") : null;
                        fileInputStream.close();
                    } catch (Exception e12) {
                        e = e12;
                        e.printStackTrace();
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return str;
                    }
                    return str;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream3 = fileInputStream2;
                    if (fileInputStream3 != null) {
                        try {
                            fileInputStream3.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e14) {
                e = e14;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                if (fileInputStream3 != null) {
                    fileInputStream3.close();
                }
                throw th;
            }
            e.printStackTrace();
            if (fileInputStream != null) {
                fileInputStream.close();
            }
        } catch (IOException e15) {
            e15.printStackTrace();
        }
        return str;
    }
}
