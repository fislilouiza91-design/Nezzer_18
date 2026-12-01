package bn;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    public static byte[] a(int i12) {
        return new byte[]{(byte) ((i12 >> 24) % 256), (byte) ((i12 >> 16) % 256), (byte) ((i12 >> 8) % 256), (byte) (i12 % 256)};
    }

    public static String b(String str) {
        int i12 = dn.b.f51405a;
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str == null ? null : str.getBytes(an.a.f656a));
            char[] cArr = b.f5987a;
            char[] cArr2 = new char[bArrDigest.length << 1];
            int i13 = 0;
            for (byte b12 : bArrDigest) {
                int i14 = i13 + 1;
                cArr2[i13] = cArr[(b12 & 240) >>> 4];
                i13 += 2;
                cArr2[i14] = cArr[b12 & 15];
            }
            return new String(cArr2);
        } catch (NoSuchAlgorithmException e12) {
            throw new IllegalArgumentException(e12);
        }
    }
}
