package android.taobao.windvane.jsbridge.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.taobao.windvane.cache.a;
import android.taobao.windvane.cache.c;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.z;
import c1.d;
import c1.n;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVUtils {
    public static final String LOCAL_CAPTURE_IMAGE = "//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=";
    public static final String URL_DATA_CHAR = "?";
    public static final String URL_SEPARATOR = "//";

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0022: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:35), block:B:8:0x0022 */
    public static String bitmapToBase64(Bitmap bitmap) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        String strEncodeToString;
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        try {
            if (bitmap != null) {
                try {
                    byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream2);
                        byteArrayOutputStream2.flush();
                        byteArrayOutputStream2.close();
                        strEncodeToString = Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 0);
                        byteArrayOutputStream3 = byteArrayOutputStream2;
                    } catch (IOException e12) {
                        e = e12;
                        e.printStackTrace();
                        if (byteArrayOutputStream2 == null) {
                            return null;
                        }
                        try {
                            byteArrayOutputStream2.flush();
                            byteArrayOutputStream2.close();
                            return null;
                        } catch (Exception unused) {
                            return null;
                        }
                    }
                } catch (IOException e13) {
                    e = e13;
                    byteArrayOutputStream2 = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (byteArrayOutputStream3 != null) {
                        try {
                            byteArrayOutputStream3.flush();
                            byteArrayOutputStream3.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            } else {
                strEncodeToString = null;
            }
            if (byteArrayOutputStream3 != null) {
                try {
                    byteArrayOutputStream3.flush();
                    byteArrayOutputStream3.close();
                } catch (Exception unused3) {
                }
            }
            return strEncodeToString;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream3 = byteArrayOutputStream;
        }
    }

    public static String getHost(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf(URL_DATA_CHAR);
        if (iIndexOf != -1) {
            str = str.substring(0, iIndexOf);
        }
        if (str.startsWith(URL_SEPARATOR)) {
            str = "http:".concat(str);
        } else if (!str.contains("://")) {
            str = "http://".concat(str);
        }
        Uri uri = Uri.parse(str);
        if (uri == null) {
            return null;
        }
        return uri.getHost();
    }

    public static String getVirtualPath(Long l12) {
        return "//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=" + l12;
    }

    public static boolean isNotificationEnabled(Context context) {
        return new z(context).a();
    }

    public static long saveBitmapToCache(Bitmap bitmap) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        c cVar = new c();
        cVar.f727c = d.b("//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=" + jCurrentTimeMillis);
        cVar.f728d = "image/jpeg";
        cVar.f725a = System.currentTimeMillis() + 2592000000L;
        a.b().e(cVar, new byte[]{0});
        File file = new File(a.b().a(true), cVar.f727c);
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream2);
                fileOutputStream2.close();
                return jCurrentTimeMillis;
            } catch (Exception unused) {
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream == null) {
                    return 0L;
                }
                fileOutputStream.close();
                return 0L;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long saveBitmapToCache(File file) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        File file2 = new File(a.b().a(true), d.b("//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=" + jCurrentTimeMillis));
        if (file != null && file.exists() && m0.c.a(file, file2, null)) {
            return jCurrentTimeMillis;
        }
        file.getAbsolutePath();
        n.h();
        return 0L;
    }
}
