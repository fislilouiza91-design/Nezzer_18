package ol;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    public static final ThreadLocal<MessageDigest> a = new ThreadLocal<>();
    public static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b2 : bArr) {
            char[] cArr = b;
            char c = cArr[(b2 & 240) >> 4];
            char c2 = cArr[b2 & 15];
            stringBuffer.append(c);
            stringBuffer.append(c2);
        }
        return stringBuffer.toString();
    }

    public static MessageDigest b() throws NoSuchAlgorithmException {
        ThreadLocal<MessageDigest> threadLocal = a;
        MessageDigest messageDigest = threadLocal.get();
        if (messageDigest != null) {
            return messageDigest;
        }
        MessageDigest messageDigest2 = MessageDigest.getInstance("MD5");
        threadLocal.set(messageDigest2);
        return messageDigest2;
    }

    public static String c(byte[] bArr) {
        try {
            b().update(bArr);
            return a(b().digest());
        } catch (NoSuchAlgorithmException e) {
            g.b(e);
            return null;
        }
    }
}
