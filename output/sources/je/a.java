package je;

import android.taobao.windvane.jsbridge.api.d;
import android.text.TextUtils;
import com.aliexpress.service.utils.l;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.ByteArrayOutputStream;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.SignatureException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f57010a;

    public static String a(String str, String str2) throws Exception {
        char[] cArr;
        int i12;
        ByteArrayOutputStream byteArrayOutputStream = null;
        if (str2 == null) {
            l.e("AESTool", "encrypt key is null", new Object[0]);
            return null;
        }
        if (str2.length() != 16) {
            l.e("AESTool", "encrypt Key lenth is not 16byt", new Object[0]);
            return null;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes("UTF-8"), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, new IvParameterSpec("0129130405060718".getBytes()));
        byte[] bArrDoFinal = cipher.doFinal(str.getBytes());
        if (bArrDoFinal == null || bArrDoFinal.length == 0) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream((int) (((double) bArrDoFinal.length) * 1.37d));
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            while (true) {
                try {
                    int length = bArrDoFinal.length;
                    cArr = e61.a.f51940a;
                    if (i13 >= length) {
                        break;
                    }
                    int i16 = i14 % 3;
                    byte b12 = bArrDoFinal[i13];
                    if (i16 == 0) {
                        i12 = b12 & 3;
                        byteArrayOutputStream2.write(cArr[(b12 >> 2) & 63]);
                    } else {
                        if (i16 == 1) {
                            i12 = b12 & 15;
                            byteArrayOutputStream2.write(cArr[(i15 << 4) | ((b12 >> 4) & 15)]);
                        } else if (i16 == 2) {
                            byteArrayOutputStream2.write(cArr[(i15 << 2) | ((b12 >> 6) & 3)]);
                            byteArrayOutputStream2.write(cArr[b12 & 63]);
                            i15 = 0;
                        }
                        i14++;
                        i13++;
                    }
                    i15 = i12;
                    i14++;
                    i13++;
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
            if (i14 % 3 == 1) {
                byteArrayOutputStream2.write(cArr[(i15 << 4) & 240]);
                byteArrayOutputStream2.write(61);
                byteArrayOutputStream2.write(61);
            } else if (i14 % 3 == 2) {
                byteArrayOutputStream2.write(cArr[(i15 << 2) & 60]);
                byteArrayOutputStream2.write(61);
            }
            String string = byteArrayOutputStream2.toString();
            try {
                byteArrayOutputStream2.close();
                return string;
            } catch (Throwable th4) {
                th4.printStackTrace();
                return string;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public static String b(String str, String str2, String str3) throws Exception {
        String string;
        StringBuffer stringBuffer = new StringBuffer("ALIR00003202");
        StringBuffer stringBuffer2 = new StringBuffer();
        if (!TextUtils.isEmpty("https://m.aliexpress.com/helpcenter/index.htm")) {
            stringBuffer2.append("https://m.aliexpress.com/helpcenter/index.htm");
        }
        if (TextUtils.isEmpty("ALIR00003202")) {
            throw new Exception("instanceCode is null.");
        }
        stringBuffer2.append("?instanceCode=ALIR00003202");
        if (!TextUtils.isEmpty("SCEN00007921")) {
            stringBuffer.append("SCEN00007921");
            stringBuffer2.append("&scenceCode=SCEN00007921");
        }
        if (!TextUtils.isEmpty(str)) {
            stringBuffer.append(str);
            String strEncode = URLEncoder.encode(a(str, str2), "UTF-8");
            stringBuffer2.append("&contextParams=");
            stringBuffer2.append(strEncode);
        }
        String string2 = stringBuffer.toString();
        if (TextUtils.isEmpty(str3)) {
            throw new SignatureException("privateKey is null!");
        }
        if (string2 != null) {
            str3 = d.b(string2, str3);
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str3.getBytes("UTF-8"));
            StringBuffer stringBuffer3 = new StringBuffer();
            for (byte b12 : bArrDigest) {
                stringBuffer3.append(Integer.toHexString((b12 & Draft_75.END_OF_FRAME) | 256).substring(1, 3));
            }
            string = stringBuffer3.toString();
        } catch (Exception e12) {
            l.d("", e12, new Object[0]);
            string = null;
        }
        stringBuffer2.append("&digest=");
        stringBuffer2.append(string);
        return stringBuffer2.toString();
    }
}
