package yl1;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a {
    public static byte[] a(char[] cArr, boolean z12, byte[] bArr, int i12) {
        try {
            return (z12 ? SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256") : SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1")).generateSecret(new PBEKeySpec(cArr, bArr, 10000, i12)).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e12) {
            e12.getMessage();
            return new byte[0];
        }
    }
}
