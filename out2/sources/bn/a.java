package bn;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    public static byte[] a(int i) {
        return new byte[]{(byte) ((i >> 24) % 256), (byte) ((i >> 16) % 256), (byte) ((i >> 8) % 256), (byte) (i % 256)};
    }

    public static String b(String str) {
        int i = dn.b.a;
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str == null ? null : str.getBytes(an.a.a));
            char[] cArr = b.a;
            char[] cArr2 = new char[bArrDigest.length << 1];
            int i2 = 0;
            for (byte b : bArrDigest) {
                int i3 = i2 + 1;
                cArr2[i2] = cArr[(b & 240) >>> 4];
                i2 += 2;
                cArr2[i3] = cArr[b & 15];
            }
            return new String(cArr2);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
