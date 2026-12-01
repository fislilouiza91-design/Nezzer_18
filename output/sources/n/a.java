package n;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.UnsupportedEncodingException;
import java.util.Random;
import ph.c;
import ph.i;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f62588a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, Draft_75.CR, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    public static byte[] a(String str) throws UnsupportedEncodingException {
        byte[] bArr;
        int i12;
        byte b12;
        int i13;
        byte b13;
        int i14;
        byte b14;
        int i15;
        byte b15;
        StringBuffer stringBuffer = new StringBuffer();
        byte[] bytes = str.getBytes("US-ASCII");
        int length = bytes.length;
        int i16 = 0;
        while (i16 < length) {
            while (true) {
                bArr = f62588a;
                i12 = i16 + 1;
                b12 = bArr[bytes[i16]];
                if (i12 >= length || b12 != -1) {
                    break;
                }
                i16 = i12;
            }
            if (b12 == -1) {
                break;
            }
            while (true) {
                i13 = i12 + 1;
                b13 = bArr[bytes[i12]];
                if (i13 >= length || b13 != -1) {
                    break;
                }
                i12 = i13;
            }
            if (b13 == -1) {
                break;
            }
            stringBuffer.append((char) ((b12 << 2) | ((b13 & 48) >>> 4)));
            while (true) {
                i14 = i13 + 1;
                byte b16 = bytes[i13];
                if (b16 == 61) {
                    return stringBuffer.toString().getBytes("iso8859-1");
                }
                b14 = bArr[b16];
                if (i14 >= length || b14 != -1) {
                    break;
                }
                i13 = i14;
            }
            if (b14 == -1) {
                break;
            }
            stringBuffer.append((char) (((b13 & 15) << 4) | ((b14 & 60) >>> 2)));
            while (true) {
                i15 = i14 + 1;
                byte b17 = bytes[i14];
                if (b17 == 61) {
                    return stringBuffer.toString().getBytes("iso8859-1");
                }
                b15 = bArr[b17];
                if (i15 >= length || b15 != -1) {
                    break;
                }
                i14 = i15;
            }
            if (b15 == -1) {
                break;
            }
            stringBuffer.append((char) (b15 | ((b14 & 3) << 6)));
            i16 = i15;
        }
        return stringBuffer.toString().getBytes("iso8859-1");
    }

    public static String b() {
        String str;
        Random random = i.f65691a;
        synchronized (i.class) {
            str = i.f65692b;
        }
        return m.e(str) ? d() : str;
    }

    public static String c() {
        String str;
        Random random = i.f65691a;
        synchronized (i.class) {
            str = i.f65693c;
        }
        return m.e(str) ? d() : str;
    }

    public static final String d() {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNanoTime = (int) System.nanoTime();
        int iNextInt = new Random().nextInt();
        int iNextInt2 = new Random().nextInt();
        byte[] bArrA = bn.a.a(iCurrentTimeMillis);
        byte[] bArrA2 = bn.a.a(iNanoTime);
        byte[] bArrA3 = bn.a.a(iNextInt);
        byte[] bArrA4 = bn.a.a(iNextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bArrA, 0, bArr, 0, 4);
        System.arraycopy(bArrA2, 0, bArr, 4, 4);
        System.arraycopy(bArrA3, 0, bArr, 8, 4);
        System.arraycopy(bArrA4, 0, bArr, 12, 4);
        return c.c(bArr);
    }
}
