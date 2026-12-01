package zl1;

import android.os.Build;
import android.text.TextUtils;
import com.google.android.gms.stats.CodePackage;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.HashMap;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f75500a = new HashMap();

    public static SecretKey a(String str) {
        SecretKey secretKeyGenerateKey = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashMap map = f75500a;
        if (map.get(str) == null) {
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                Key key = keyStore.getKey(str, null);
                if (key instanceof SecretKey) {
                    secretKeyGenerateKey = (SecretKey) key;
                } else {
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                    e.a();
                    keyGenerator.init(d.a(str).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").setKeySize(256).build());
                    secretKeyGenerateKey = keyGenerator.generateKey();
                }
            } catch (IOException e12) {
                e12.getMessage();
            } catch (InvalidAlgorithmParameterException e13) {
                e13.getMessage();
            } catch (KeyStoreException e14) {
                e14.getMessage();
            } catch (NoSuchAlgorithmException e15) {
                e15.getMessage();
            } catch (NoSuchProviderException e16) {
                e16.getMessage();
            } catch (UnrecoverableKeyException e17) {
                e17.getMessage();
            } catch (CertificateException e18) {
                e18.getMessage();
            } catch (Exception e19) {
                e19.getMessage();
            }
            map.put(str, secretKeyGenerateKey);
        }
        return (SecretKey) map.get(str);
    }

    public static String b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        try {
            return new String(c(str, am1.d.d(str2)), "UTF-8");
        } catch (UnsupportedEncodingException e12) {
            e12.getMessage();
            return "";
        }
    }

    public static byte[] c(String str, byte[] bArr) {
        int i12;
        byte[] bArr2 = new byte[0];
        if (TextUtils.isEmpty(str) || (i12 = Build.VERSION.SDK_INT) < 23 || bArr.length <= 12) {
            return bArr2;
        }
        SecretKey secretKeyA = a(str);
        byte[] bArr3 = new byte[0];
        if (secretKeyA != null && i12 >= 23 && bArr.length > 12) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
            try {
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(2, secretKeyA, new GCMParameterSpec(128, bArrCopyOf));
                return cipher.doFinal(bArr, 12, bArr.length - 12);
            } catch (InvalidAlgorithmParameterException e12) {
                e12.getMessage();
            } catch (InvalidKeyException e13) {
                e13.getMessage();
            } catch (NoSuchAlgorithmException e14) {
                e14.getMessage();
            } catch (BadPaddingException e15) {
                e15.getMessage();
            } catch (IllegalBlockSizeException e16) {
                e16.getMessage();
            } catch (NoSuchPaddingException e17) {
                e17.getMessage();
            } catch (Exception e18) {
                e18.getMessage();
            }
        }
        return bArr3;
    }

    public static String d(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        try {
            return am1.d.b(e(str, str2.getBytes("UTF-8")));
        } catch (UnsupportedEncodingException e12) {
            e12.getMessage();
            return "";
        }
    }

    public static byte[] e(String str, byte[] bArr) {
        int i12;
        byte[] bArrCopyOf = new byte[0];
        if (!TextUtils.isEmpty(str) && bArr != null && (i12 = Build.VERSION.SDK_INT) >= 23) {
            SecretKey secretKeyA = a(str);
            bArrCopyOf = new byte[0];
            if (secretKeyA != null) {
                if (i12 >= 23) {
                    try {
                        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                        cipher.init(1, secretKeyA);
                        byte[] bArrDoFinal = cipher.doFinal(bArr);
                        byte[] iv2 = cipher.getIV();
                        if (iv2 != null && iv2.length == 12) {
                            bArrCopyOf = Arrays.copyOf(iv2, iv2.length + bArrDoFinal.length);
                            System.arraycopy(bArrDoFinal, 0, bArrCopyOf, iv2.length, bArrDoFinal.length);
                            return bArrCopyOf;
                        }
                    } catch (InvalidKeyException e12) {
                        e12.getMessage();
                    } catch (NoSuchAlgorithmException e13) {
                        e13.getMessage();
                    } catch (BadPaddingException e14) {
                        e14.getMessage();
                    } catch (IllegalBlockSizeException e15) {
                        e15.getMessage();
                    } catch (NoSuchPaddingException e16) {
                        e16.getMessage();
                    } catch (Exception e17) {
                        e17.getMessage();
                    }
                }
            }
            return bArrCopyOf;
        }
        return bArrCopyOf;
    }
}
