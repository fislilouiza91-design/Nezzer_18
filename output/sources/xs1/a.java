package xs1;

import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f73347a = {SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR, 147, 115, 241, 101, 198, 215, 134};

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
        ?? r6;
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
                        int[] iArr = f73347a;
                        byte[] bArrC = c(bArr, iArr);
                        r6 = iArr;
                        if (bArrC != null && (length = bArrC.length) > 0) {
                            int length2 = bArrC.length - 1;
                            if (bArrC[length2] == 10) {
                                r6 = length;
                                return new String(bArrC, 0, length2);
                            }
                            r6 = length;
                            return new String(bArrC);
                        }
                    } catch (Exception e12) {
                        e = e12;
                        f.h(false, e);
                        f.f(fileInputStream);
                        r6 = fileInputStream;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r1 = r6;
                    f.f(r1);
                    throw th;
                }
            } catch (Exception e13) {
                e = e13;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                f.f(r1);
                throw th;
            }
            r6 = length;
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
        } catch (Throwable th2) {
            f.h(false, th2);
            fileOutputStream = null;
        }
        if (fileOutputStream == null) {
            return;
        }
        byte[] bytes = str2.getBytes();
        int[] iArr = f73347a;
        if (bytes != null) {
            int length = bytes.length;
            try {
                bArr = new byte[length + 2];
                byte b12 = 0;
                for (int i12 = 0; i12 < length; i12++) {
                    byte b13 = bytes[i12];
                    bArr[i12] = (byte) (iArr[i12 % 8] ^ b13);
                    b12 = (byte) (b12 ^ b13);
                }
                bArr[length] = (byte) (iArr[0] ^ b12);
                bArr[length + 1] = (byte) (iArr[1] ^ b12);
            } catch (Exception e12) {
                f.h(false, e12);
            }
        }
        if (bArr == null) {
            f.f(fileOutputStream);
            return;
        }
        try {
            fileOutputStream.write(bArr);
        } catch (Throwable th3) {
            try {
                f.h(false, th3);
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
        int i12 = length - 2;
        try {
            byte[] bArr2 = new byte[i12];
            byte b12 = 0;
            for (int i13 = 0; i13 < i12; i13++) {
                byte b13 = (byte) (bArr[i13] ^ iArr[i13 % 8]);
                bArr2[i13] = b13;
                b12 = (byte) (b12 ^ b13);
            }
            if (bArr[i12] == ((byte) ((iArr[0] ^ b12) & CommonSearchBar.STROKE_ALPHA_OPAQUE)) && bArr[length - 1] == ((byte) ((iArr[1] ^ b12) & CommonSearchBar.STROKE_ALPHA_OPAQUE))) {
                return bArr2;
            }
            return null;
        } catch (Exception e12) {
            f.h(false, e12);
            return null;
        }
    }
}
