package aq0;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    public static String a(String str, byte[] bArr) {
        String str2;
        String str3;
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16) {
            if (TextUtils.isEmpty(str)) {
                str2 = "";
            } else {
                try {
                    str2 = str.substring(6, 12) + str.substring(16, 26) + str.substring(32, 48);
                } catch (Exception e12) {
                    e12.getMessage();
                    str2 = "";
                }
            }
            if (TextUtils.isEmpty(str)) {
                str3 = "";
            } else {
                try {
                    str3 = str.substring(0, 6) + str.substring(12, 16) + str.substring(26, 32) + str.substring(48);
                } catch (Exception e13) {
                    e13.getMessage();
                    str3 = "";
                }
            }
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                byte[] bArrD = am1.d.d(str2);
                if (TextUtils.isEmpty(str3) || bArr.length < 16 || bArrD.length < 16) {
                    return "";
                }
                try {
                    return new String(b(am1.d.d(str3), bArr, bArrD), "UTF-8");
                } catch (UnsupportedEncodingException e14) {
                    e14.getMessage();
                    return "";
                }
            }
        }
        return "";
    }

    public static byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr.length == 0) {
            return new byte[0];
        }
        if (bArr2 == null) {
            return new byte[0];
        }
        if (bArr2.length < 16) {
            return new byte[0];
        }
        if (bArr3 == null) {
            return new byte[0];
        }
        if (bArr3.length < 16) {
            return new byte[0];
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
            return cipher.doFinal(bArr);
        } catch (InvalidAlgorithmParameterException e12) {
            e12.getMessage();
            return new byte[0];
        } catch (InvalidKeyException e13) {
            e13.getMessage();
            return new byte[0];
        } catch (NoSuchAlgorithmException e14) {
            e14.getMessage();
            return new byte[0];
        } catch (BadPaddingException e15) {
            e15.getMessage();
            return new byte[0];
        } catch (IllegalBlockSizeException e16) {
            e16.getMessage();
            return new byte[0];
        } catch (NoSuchPaddingException e17) {
            e17.getMessage();
            return new byte[0];
        }
    }

    public static String c(String str, byte[] bArr) {
        byte[] bArrD;
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length < 16) {
            return "";
        }
        byte[] bArrA = am1.c.a(16);
        if (TextUtils.isEmpty(str)) {
            bArrD = new byte[0];
        } else if (bArr.length < 16) {
            bArrD = new byte[0];
        } else if (bArrA.length < 16) {
            bArrD = new byte[0];
        } else {
            try {
                bArrD = d(str.getBytes("UTF-8"), bArr, bArrA);
            } catch (UnsupportedEncodingException e12) {
                e12.getMessage();
                bArrD = new byte[0];
            }
        }
        if (bArrD == null || bArrD.length == 0) {
            return "";
        }
        String strB = am1.d.b(bArrA);
        String strB2 = am1.d.b(bArrD);
        if (TextUtils.isEmpty(strB) || TextUtils.isEmpty(strB2)) {
            return "";
        }
        try {
            return strB2.substring(0, 6) + strB.substring(0, 6) + strB2.substring(6, 10) + strB.substring(6, 16) + strB2.substring(10, 16) + strB.substring(16) + strB2.substring(16);
        } catch (Exception e13) {
            e13.getMessage();
            return "";
        }
    }

    public static byte[] d(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            return new byte[0];
        }
        if (bArr.length == 0) {
            return new byte[0];
        }
        if (bArr2 == null) {
            return new byte[0];
        }
        if (bArr2.length < 16) {
            return new byte[0];
        }
        if (bArr3.length < 16) {
            return new byte[0];
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArr3));
            return cipher.doFinal(bArr);
        } catch (InvalidAlgorithmParameterException e12) {
            e12.getMessage();
            return new byte[0];
        } catch (InvalidKeyException e13) {
            e13.getMessage();
            return new byte[0];
        } catch (NoSuchAlgorithmException e14) {
            e14.getMessage();
            return new byte[0];
        } catch (BadPaddingException e15) {
            e15.getMessage();
            return new byte[0];
        } catch (IllegalBlockSizeException e16) {
            e16.getMessage();
            return new byte[0];
        } catch (NoSuchPaddingException e17) {
            e17.getMessage();
            return new byte[0];
        }
    }

    public static String e(Context context) {
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = context.getAssets().open("country_zone_map");
            String strA = oj.a.a(inputStreamOpen);
            if (inputStreamOpen == null) {
                return strA;
            }
            try {
                return strA;
            } catch (IOException unused) {
                return strA;
            }
        } catch (Exception unused2) {
            return "";
        } finally {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (IOException unused3) {
                }
            }
        }
    }
}
