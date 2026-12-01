package hg1;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    public static synchronized String a(Context context, Bitmap bitmap, String str, int i) {
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        synchronized (c.class) {
            if (context == null) {
                return "";
            }
            File file = new File(context.getCacheDir(), str);
            if (!c(bitmap, file, i)) {
                return "";
            }
            return file.getPath();
        }
    }

    public static synchronized String b(Context context, Bitmap bitmap, int i) {
        String str;
        str = "imagesearch_tmp" + System.currentTimeMillis() + ".jpg";
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        return a(context, bitmap, str, i);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0037 A[EXC_TOP_SPLITTER, PHI: r3
      0x0037: PHI (r3v4 java.io.FileOutputStream) = (r3v3 java.io.FileOutputStream), (r3v5 java.io.FileOutputStream) binds: [B:30:0x0035, B:34:0x003e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public static synchronized boolean c(Bitmap bitmap, File file, int i) {
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        synchronized (c.class) {
            boolean z = false;
            if (bitmap != null) {
                FileOutputStream fileOutputStream = null;
                try {
                    try {
                        try {
                            if (!bitmap.isRecycled()) {
                                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                                try {
                                    bitmap.compress(compressFormat, i, fileOutputStream2);
                                    fileOutputStream2.flush();
                                    try {
                                        fileOutputStream2.close();
                                    } catch (IOException unused) {
                                    }
                                    z = true;
                                } catch (FileNotFoundException e) {
                                    e = e;
                                    fileOutputStream = fileOutputStream2;
                                    e.printStackTrace();
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                } catch (IOException e2) {
                                    e = e2;
                                    fileOutputStream = fileOutputStream2;
                                    e.printStackTrace();
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    fileOutputStream = fileOutputStream2;
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (IOException unused3) {
                                        }
                                    }
                                    throw th;
                                }
                                return z;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (FileNotFoundException e3) {
                        e = e3;
                    } catch (IOException e4) {
                        e = e4;
                    }
                    e.printStackTrace();
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    return z;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            return false;
        }
    }
}
