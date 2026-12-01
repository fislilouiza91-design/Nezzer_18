package ph;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f65687a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(byte[] bArr) {
        byte[] bArrDigest;
        if (bArr != null) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(bArr);
                bArrDigest = messageDigest.digest();
            } catch (NoSuchAlgorithmException e12) {
                e12.printStackTrace();
                bArrDigest = null;
            }
        } else {
            bArrDigest = null;
        }
        return bArrDigest != null ? b(bArrDigest) : "0000000000000000";
    }

    public static String b(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (int i12 = 0; i12 < bArr.length; i12++) {
            char[] cArr = f65687a;
            sb2.append(cArr[(bArr[i12] & 240) >>> 4]);
            sb2.append(cArr[bArr[i12] & 15]);
        }
        return sb2.toString();
    }
}
