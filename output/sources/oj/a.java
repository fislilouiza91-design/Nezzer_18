package oj;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static String a(InputStream inputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = null;
        if (inputStream == null) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i12 = inputStream.read(bArr, 0, 4096);
                    if (i12 == -1) {
                        break;
                    }
                    byteArrayOutputStream2.write(bArr, 0, i12);
                }
                String str = new String(byteArrayOutputStream2.toByteArray(), "UTF-8");
                Closeable closeable = new Closeable[]{byteArrayOutputStream2}[0];
                if (closeable != null) {
                    try {
                        closeable.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                }
                return str;
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = byteArrayOutputStream2;
                Closeable closeable2 = new Closeable[]{byteArrayOutputStream}[0];
                if (closeable2 != null) {
                    try {
                        closeable2.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
