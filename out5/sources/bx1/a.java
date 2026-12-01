package bx1;

import androidx.annotation.Nullable;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import lib.android.paypal.com.magnessdk.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public static void a(File file, String str) {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    fileOutputStream.write(str.getBytes("UTF-8"));
                    h.f(a.class, fileOutputStream);
                } catch (Exception e) {
                    e = e;
                    fileOutputStream2 = fileOutputStream;
                    lib.android.paypal.com.magnessdk.log.a.a(a.class, e);
                    h.f(a.class, fileOutputStream2);
                } catch (Throwable th) {
                    th = th;
                    h.f(a.class, fileOutputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = fileOutputStream2;
        }
    }

    public static boolean b(File file) {
        try {
            if (!file.exists()) {
                return false;
            }
            boolean z = lib.android.paypal.com.magnessdk.log.a.a;
            return file.delete();
        } catch (Exception e) {
            lib.android.paypal.com.magnessdk.log.a.a(a.class, e);
            return false;
        }
    }

    public static boolean c(String str, String[] strArr) {
        if (strArr != null && str != null) {
            boolean zIsEmpty = str.isEmpty();
            for (String str2 : strArr) {
                if ((!zIsEmpty ? new File(str2, str) : new File(str2)).exists()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String d(File file) {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
                try {
                    byte[] bArr = new byte[(int) randomAccessFile.length()];
                    randomAccessFile.readFully(bArr);
                    String str = new String(bArr, "UTF-8");
                    h.f(a.class, randomAccessFile);
                    return str;
                } catch (Exception e) {
                    e = e;
                    randomAccessFile2 = randomAccessFile;
                    lib.android.paypal.com.magnessdk.log.a.a(a.class, e);
                    h.f(a.class, randomAccessFile2);
                    return "";
                } catch (Throwable th) {
                    th = th;
                    h.f(a.class, randomAccessFile);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile = randomAccessFile2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    @Nullable
    public static String e(File file) throws Throwable {
        BufferedReader bufferedReader;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                } catch (IOException e) {
                    e = e;
                    try {
                        sb.append(-403);
                        lib.android.paypal.com.magnessdk.log.a.a(a.class, e);
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader2 = bufferedReader;
                        bufferedReader = bufferedReader2;
                        h.f(a.class, bufferedReader);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    h.f(a.class, bufferedReader);
                    throw th;
                }
            }
        } catch (IOException e2) {
            e = e2;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = bufferedReader2;
            h.f(a.class, bufferedReader);
            throw th;
        }
        h.f(a.class, bufferedReader);
        if (sb.toString().isEmpty()) {
            return null;
        }
        return sb.toString();
    }
}
