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
    public static final HashMap a = new HashMap();

    public static SecretKey a(String str) {
        SecretKey secretKeyGenerateKey = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashMap map = a;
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
                    keyGenerator.init(org.android.spdy.c.a(d.a(str).setBlockModes(CodePackage.GCM), new String[]{"NoPadding"}).setKeySize(256).build());
                    secretKeyGenerateKey = keyGenerator.generateKey();
                }
            } catch (IOException e) {
                e.getMessage();
            } catch (InvalidAlgorithmParameterException e2) {
                e2.getMessage();
            } catch (KeyStoreException e3) {
                e3.getMessage();
            } catch (NoSuchAlgorithmException e4) {
                e4.getMessage();
            } catch (NoSuchProviderException e5) {
                e5.getMessage();
            } catch (UnrecoverableKeyException e6) {
                e6.getMessage();
            } catch (CertificateException e7) {
                e7.getMessage();
            } catch (Exception e8) {
                e8.getMessage();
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
        } catch (UnsupportedEncodingException e) {
            e.getMessage();
            return "";
        }
    }

    public static byte[] c(String str, byte[] bArr) {
        int i;
        byte[] bArr2 = new byte[0];
        if (TextUtils.isEmpty(str) || (i = Build.VERSION.SDK_INT) < 23 || bArr.length <= 12) {
            return bArr2;
        }
        SecretKey secretKeyA = a(str);
        byte[] bArr3 = new byte[0];
        if (secretKeyA != null && i >= 23 && bArr.length > 12) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
            try {
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(2, secretKeyA, new GCMParameterSpec(128, bArrCopyOf));
                return cipher.doFinal(bArr, 12, bArr.length - 12);
            } catch (InvalidAlgorithmParameterException e) {
                e.getMessage();
            } catch (InvalidKeyException e2) {
                e2.getMessage();
            } catch (NoSuchAlgorithmException e3) {
                e3.getMessage();
            } catch (BadPaddingException e4) {
                e4.getMessage();
            } catch (IllegalBlockSizeException e5) {
                e5.getMessage();
            } catch (NoSuchPaddingException e6) {
                e6.getMessage();
            } catch (Exception e7) {
                e7.getMessage();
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
        } catch (UnsupportedEncodingException e) {
            e.getMessage();
            return "";
        }
    }

    public static byte[] e(String str, byte[] bArr) {
        int i;
        byte[] bArrCopyOf = new byte[0];
        if (!TextUtils.isEmpty(str) && bArr != null && (i = Build.VERSION.SDK_INT) >= 23) {
            SecretKey secretKeyA = a(str);
            bArrCopyOf = new byte[0];
            if (secretKeyA != null) {
                if (i >= 23) {
                    try {
                        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                        cipher.init(1, secretKeyA);
                        byte[] bArrDoFinal = cipher.doFinal(bArr);
                        byte[] iv = cipher.getIV();
                        if (iv != null && iv.length == 12) {
                            bArrCopyOf = Arrays.copyOf(iv, iv.length + bArrDoFinal.length);
                            System.arraycopy(bArrDoFinal, 0, bArrCopyOf, iv.length, bArrDoFinal.length);
                            return bArrCopyOf;
                        }
                    } catch (InvalidKeyException e) {
                        e.getMessage();
                    } catch (NoSuchAlgorithmException e2) {
                        e2.getMessage();
                    } catch (BadPaddingException e3) {
                        e3.getMessage();
                    } catch (IllegalBlockSizeException e4) {
                        e4.getMessage();
                    } catch (NoSuchPaddingException e5) {
                        e5.getMessage();
                    } catch (Exception e6) {
                        e6.getMessage();
                    }
                }
            }
            return bArrCopyOf;
        }
        return bArrCopyOf;
    }
}
