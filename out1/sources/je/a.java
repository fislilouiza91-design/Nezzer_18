package je;

import android.taobao.windvane.jsbridge.api.d;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.service.utils.l;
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
    public static String f14228a;

    public static String a(String str, String str2) throws Exception {
        char[] cArr;
        int i10;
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
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                try {
                    int length = bArrDoFinal.length;
                    cArr = e61.a.a;
                    if (i11 >= length) {
                        break;
                    }
                    int i14 = i12 % 3;
                    byte b10 = bArrDoFinal[i11];
                    if (i14 == 0) {
                        i10 = b10 & 3;
                        byteArrayOutputStream2.write(cArr[(b10 >> 2) & 63]);
                    } else {
                        if (i14 == 1) {
                            i10 = b10 & 15;
                            byteArrayOutputStream2.write(cArr[(i13 << 4) | ((b10 >> 4) & 15)]);
                        } else if (i14 == 2) {
                            byteArrayOutputStream2.write(cArr[(i13 << 2) | ((b10 >> 6) & 3)]);
                            byteArrayOutputStream2.write(cArr[b10 & 63]);
                            i13 = 0;
                        }
                        i12++;
                        i11++;
                    }
                    i13 = i10;
                    i12++;
                    i11++;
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
            if (i12 % 3 == 1) {
                byteArrayOutputStream2.write(cArr[(i13 << 4) & 240]);
                byteArrayOutputStream2.write(61);
                byteArrayOutputStream2.write(61);
            } else if (i12 % 3 == 2) {
                byteArrayOutputStream2.write(cArr[(i13 << 2) & 60]);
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
            for (byte b10 : bArrDigest) {
                stringBuffer3.append(Integer.toHexString((b10 & 255) | 256).substring(1, 3));
            }
            string = stringBuffer3.toString();
        } catch (Exception e10) {
            l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
            string = null;
        }
        stringBuffer2.append("&digest=");
        stringBuffer2.append(string);
        return stringBuffer2.toString();
    }
}
