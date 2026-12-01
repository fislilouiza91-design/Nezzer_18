package xs1;

import com.taobao.monitor.impl.common.ThreadSwitcher;
import com.uc.crashsdk.export.ExitType;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public static final int[] a = {126, 147, ExitType.UNEXP_REASON_PACKAGE_STATE_CHANGE, 241, 101, 198, 215, ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_STOP};

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static String a(String str) throws Throwable {
        FileInputStream fileInputStream;
        ?? r2;
        int length;
        File file = new File(str);
        ?? r1 = 0;
        if (file.exists()) {
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[(int) file.length()];
                        fileInputStream.read(bArr);
                        f.f(fileInputStream);
                        int[] iArr = a;
                        byte[] bArrC = c(bArr, iArr);
                        r2 = iArr;
                        if (bArrC != null && (length = bArrC.length) > 0) {
                            int length2 = bArrC.length - 1;
                            if (bArrC[length2] == 10) {
                                r2 = length;
                                return new String(bArrC, 0, length2);
                            }
                            r2 = length;
                            return new String(bArrC);
                        }
                    } catch (Exception e) {
                        e = e;
                        f.h(false, e);
                        f.f(fileInputStream);
                        r2 = fileInputStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    r1 = r2;
                    f.f(r1);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                f.f(r1);
                throw th;
            }
            r2 = length;
        }
        return null;
    }

    public static void b(String str, String str2) {
        FileOutputStream fileOutputStream;
        byte[] bArr = null;
        try {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th) {
            f.h(false, th);
            fileOutputStream = null;
        }
        if (fileOutputStream == null) {
            return;
        }
        byte[] bytes = str2.getBytes();
        int[] iArr = a;
        if (bytes != null) {
            int length = bytes.length;
            try {
                bArr = new byte[length + 2];
                byte b = 0;
                for (int i = 0; i < length; i++) {
                    byte b2 = bytes[i];
                    bArr[i] = (byte) (iArr[i % 8] ^ b2);
                    b = (byte) (b ^ b2);
                }
                bArr[length] = (byte) (iArr[0] ^ b);
                bArr[length + 1] = (byte) (iArr[1] ^ b);
            } catch (Exception e) {
                f.h(false, e);
            }
        }
        if (bArr == null) {
            f.f(fileOutputStream);
            return;
        }
        try {
            fileOutputStream.write(bArr);
        } catch (Throwable th2) {
            try {
                f.h(false, th2);
            } finally {
                f.f(fileOutputStream);
            }
        }
    }

    public static byte[] c(byte[] bArr, int[] iArr) {
        if (bArr.length < 2 || iArr.length != 8) {
            return null;
        }
        int length = bArr.length;
        int i = length - 2;
        try {
            byte[] bArr2 = new byte[i];
            byte b = 0;
            for (int i2 = 0; i2 < i; i2++) {
                byte b2 = (byte) (bArr[i2] ^ iArr[i2 % 8]);
                bArr2[i2] = b2;
                b = (byte) (b ^ b2);
            }
            if (bArr[i] == ((byte) ((iArr[0] ^ b) & 255)) && bArr[length - 1] == ((byte) ((iArr[1] ^ b) & 255))) {
                return bArr2;
            }
            return null;
        } catch (Exception e) {
            f.h(false, e);
            return null;
        }
    }
}
